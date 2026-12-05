package com.example

import android.content.Intent
import android.media.AudioManager
import android.media.ToneGenerator
import android.os.Bundle
import android.os.CountDownTimer
import android.view.HapticFeedbackConstants
import android.view.LayoutInflater
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.data.PracticeMode
import com.example.data.PracticeSession
import com.example.data.Question
import com.example.questions.QuestionRepository
import com.example.ui.CircularAccuracyView
import com.example.utils.ProgressManager
import com.example.utils.ScoreCalculator

class PracticeActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_SESSION_ID = "extra_session_id"
        const val EXTRA_PRACTICE_MODE = "extra_practice_mode"
        const val EXTRA_EXAM_ID = "extra_exam_id"
        const val EXTRA_SUBJECT_ID = "extra_subject_id"
        const val EXTRA_RANDOM_COUNT = "extra_random_count"
    }

    private lateinit var progressManager: ProgressManager

    private lateinit var tvSessionName: TextView
    private lateinit var tvModeBadge: TextView
    private lateinit var tvTimer: TextView
    private lateinit var circularAccuracy: CircularAccuracyView
    private lateinit var tvProgressCount: TextView
    private lateinit var tvLiveScore: TextView
    private lateinit var btnRestartTop: TextView
    private lateinit var progressBar: ProgressBar
    private lateinit var scrollContent: ScrollView

    private lateinit var tvSubjectTag: TextView
    private lateinit var tvDifficultyTag: TextView
    private lateinit var tvQuestionText: TextView
    private lateinit var containerOptions: LinearLayout

    private lateinit var cardFeedback: LinearLayout
    private lateinit var ivFeedbackIcon: ImageView
    private lateinit var tvFeedbackTitle: TextView
    private lateinit var tvFeedbackCorrectLine: TextView
    private lateinit var tvFeedbackExplanation: TextView

    private lateinit var btnPrev: Button
    private lateinit var btnSubmit: Button
    private lateinit var btnNext: Button

    private var practiceMode: PracticeMode = PracticeMode.SMART_PRACTICE
    private var baseSession: PracticeSession? = null
    private var activeQuestions: List<Question> = emptyList()
    private var currentIndex: Int = 0

    // Map of questionId -> selected option index
    private val selectedAnswers = mutableMapOf<Int, Int>()
    // Set of questionIds whose answer has been locked (for Smart, Random, Revision modes)
    private val lockedQuestions = mutableSetOf<Int>()

    private var sessionStartEpochMs: Long = 0L
    private var countDownTimer: CountDownTimer? = null
    private var remainingSeconds: Long = 0L
    private var toneGenerator: ToneGenerator? = null

    private data class OptionHolder(
        val root: View,
        val tvLetter: TextView,
        val tvText: TextView,
        val ivStatus: ImageView
    )
    private val optionHolders = mutableListOf<OptionHolder>()

    override fun onCreate(savedInstanceState: Bundle?) {
        ProgressManager.applySavedTheme(this)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_practice)

        progressManager = ProgressManager(this)
        bindViews()
        precreateOptionViews()
        loadSessionAndQuestions()
        setupControls()
        startSessionClock()
        renderCurrentQuestion()
    }

    override fun onDestroy() {
        countDownTimer?.cancel()
        runCatching { toneGenerator?.release() }
        toneGenerator = null
        super.onDestroy()
    }

    private fun bindViews() {
        val btnBack: ImageButton = findViewById(R.id.btnPracticeBack)
        tvSessionName = findViewById(R.id.tvPracticeSessionName)
        tvModeBadge = findViewById(R.id.tvPracticeModeBadge)
        tvTimer = findViewById(R.id.tvPracticeTimer)
        circularAccuracy = findViewById(R.id.circularPracticeAccuracy)
        tvProgressCount = findViewById(R.id.tvQuestionProgressCount)
        tvLiveScore = findViewById(R.id.tvLiveScoreCounter)
        btnRestartTop = findViewById(R.id.btnRestartPracticeTop)
        progressBar = findViewById(R.id.progressBarSession)
        scrollContent = findViewById(R.id.scrollPracticeContent)

        tvSubjectTag = findViewById(R.id.tvQuestionSubjectTag)
        tvDifficultyTag = findViewById(R.id.tvQuestionDifficultyTag)
        tvQuestionText = findViewById(R.id.tvQuestionText)
        containerOptions = findViewById(R.id.containerAnswerOptions)

        cardFeedback = findViewById(R.id.cardAnswerFeedback)
        ivFeedbackIcon = findViewById(R.id.ivFeedbackHeaderIcon)
        tvFeedbackTitle = findViewById(R.id.tvFeedbackHeaderTitle)
        tvFeedbackCorrectLine = findViewById(R.id.tvFeedbackCorrectAnswerLine)
        tvFeedbackExplanation = findViewById(R.id.tvFeedbackExplanation)

        btnPrev = findViewById(R.id.btnPrevQuestion)
        btnSubmit = findViewById(R.id.btnSubmitPractice)
        btnNext = findViewById(R.id.btnNextQuestion)

        btnBack.setOnClickListener {
            confirmExitOrFinish()
        }
    }

    private fun precreateOptionViews() {
        containerOptions.removeAllViews()
        optionHolders.clear()
        val inflater = LayoutInflater.from(this)
        for (i in 0 until 4) {
            val optionView = inflater.inflate(R.layout.item_question, containerOptions, false)
            val tvLetter: TextView = optionView.findViewById(R.id.tvOptionLetter)
            val tvText: TextView = optionView.findViewById(R.id.tvOptionText)
            val ivStatus: ImageView = optionView.findViewById(R.id.ivOptionStatus)
            tvLetter.text = ('A' + i).toString()
            optionHolders.add(OptionHolder(optionView, tvLetter, tvText, ivStatus))
            containerOptions.addView(optionView)
        }
    }

    private fun loadSessionAndQuestions() {
        val sessionId = intent.getStringExtra(EXTRA_SESSION_ID)
        val modeStr = intent.getStringExtra(EXTRA_PRACTICE_MODE) ?: PracticeMode.SMART_PRACTICE.name
        val explicitExamId = intent.getStringExtra(EXTRA_EXAM_ID)
        val effectiveExamId = if (!explicitExamId.isNullOrEmpty()) {
            explicitExamId
        } else {
            progressManager.getEnrolledExamId()
        }
        val subjectId = intent.getStringExtra(EXTRA_SUBJECT_ID)
        val randomCount = intent.getIntExtra(EXTRA_RANDOM_COUNT, 10).coerceAtLeast(3)

        practiceMode = runCatching { PracticeMode.valueOf(modeStr) }
            .getOrDefault(PracticeMode.SMART_PRACTICE)

        baseSession = if (sessionId != null) {
            QuestionRepository.getSessionById(sessionId)
        } else {
            null
        } ?: if (!effectiveExamId.isNullOrEmpty()) {
            QuestionRepository.getSessionsForExam(effectiveExamId).firstOrNull()
        } else {
            null
        } ?: QuestionRepository.getAllSessions().first()

        val session = baseSession!!

        activeQuestions = when (practiceMode) {
            PracticeMode.SMART_PRACTICE, PracticeMode.MOCK_TEST -> {
                session.questions
            }
            PracticeMode.RANDOM_PRACTICE -> {
                QuestionRepository.sampleRandomQuestions(
                    examId = effectiveExamId,
                    subjectId = subjectId,
                    count = randomCount
                ).ifEmpty { session.questions.take(randomCount) }
            }
            PracticeMode.REVISION_PRACTICE -> {
                val wrongIds = progressManager.getWrongQuestionIds()
                val allWrong = QuestionRepository.getQuestionsByIds(wrongIds)
                val filteredWrong = if (!effectiveExamId.isNullOrEmpty()) {
                    val examSpecific = allWrong.filter {
                        QuestionRepository.isQuestionInExam(it.id, effectiveExamId)
                    }
                    examSpecific.ifEmpty { allWrong }
                } else {
                    allWrong
                }
                if (filteredWrong.isNotEmpty()) {
                    filteredWrong
                } else {
                    Toast.makeText(
                        this,
                        "No wrong-answer history yet! Loaded high-priority revision questions.",
                        Toast.LENGTH_SHORT
                    ).show()
                    session.questions
                }
            }
        }

        tvSessionName.text = when (practiceMode) {
            PracticeMode.RANDOM_PRACTICE -> "Random Practice (${activeQuestions.size} MCQs)"
            PracticeMode.REVISION_PRACTICE -> "Revision Practice (${activeQuestions.size} MCQs)"
            else -> session.title
        }
        tvModeBadge.text = practiceMode.displayName
    }

    private fun setupControls() {
        btnPrev.setOnClickListener {
            if (currentIndex > 0) {
                currentIndex--
                renderCurrentQuestion()
            }
        }

        btnNext.setOnClickListener {
            val q = activeQuestions.getOrNull(currentIndex) ?: return@setOnClickListener
            val isImmediateMode = practiceMode != PracticeMode.MOCK_TEST

            if (isImmediateMode && !lockedQuestions.contains(q.id)) {
                Toast.makeText(this, "Please select an answer option first.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (currentIndex < activeQuestions.size - 1) {
                currentIndex++
                renderCurrentQuestion()
            } else {
                submitAndOpenResults()
            }
        }

        btnSubmit.setOnClickListener {
            submitAndOpenResults()
        }

        btnRestartTop.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Restart Practice Session?")
                .setMessage("This will clear your current selections and restart from Question 1.")
                .setPositiveButton("Restart") { _, _ ->
                    restartSession()
                }
                .setNegativeButton("Cancel", null)
                .show()
        }
    }

    private fun startSessionClock() {
        countDownTimer?.cancel()
        sessionStartEpochMs = System.currentTimeMillis()

        if (practiceMode == PracticeMode.MOCK_TEST) {
            val durationMins = baseSession?.durationMinutes ?: 10
            val totalMillis = durationMins * 60 * 1000L
            tvTimer.visibility = View.VISIBLE

            countDownTimer = object : CountDownTimer(totalMillis, 1000L) {
                override fun onTick(millisUntilFinished: Long) {
                    remainingSeconds = millisUntilFinished / 1000L
                    val m = remainingSeconds / 60
                    val s = remainingSeconds % 60
                    tvTimer.text = String.format("⏱ %02d:%02d", m, s)
                }

                override fun onFinish() {
                    tvTimer.text = "⏱ 00:00"
                    Toast.makeText(
                        this@PracticeActivity,
                        "Time is up! Submitting Mock Test...",
                        Toast.LENGTH_SHORT
                    ).show()
                    submitAndOpenResults()
                }
            }.start()
        } else {
            tvTimer.visibility = View.GONE
        }
    }

    private fun restartSession() {
        selectedAnswers.clear()
        lockedQuestions.clear()
        currentIndex = 0
        if (practiceMode == PracticeMode.RANDOM_PRACTICE) {
            activeQuestions = activeQuestions.shuffled()
        }
        startSessionClock()
        renderCurrentQuestion()
    }

    private fun renderCurrentQuestion() {
        if (activeQuestions.isEmpty()) return
        val question = activeQuestions[currentIndex]
        val total = activeQuestions.size

        // Top progress counter & bar
        tvProgressCount.text = "Question ${currentIndex + 1} of $total"
        val progressPercent = (((currentIndex + 1).toFloat() / total.toFloat()) * 100).toInt()
        progressBar.progress = progressPercent

        updateLiveScoreAndAccuracyRing()

        val session = baseSession
        tvSubjectTag.text = if (session != null) {
            "${session.subjectName} • ${session.chapterName}"
        } else {
            "Offline Exam Practice"
        }
        tvDifficultyTag.text = question.difficulty
        tvQuestionText.text = question.text

        val pickedIndex = selectedAnswers[question.id] ?: -1
        val isImmediateMode = practiceMode != PracticeMode.MOCK_TEST
        val showFeedback = isImmediateMode && lockedQuestions.contains(question.id)

        val colorCorrect = ContextCompat.getColor(this, R.color.correct_green)
        val colorIncorrect = ContextCompat.getColor(this, R.color.incorrect_red)
        val colorSecondary = ContextCompat.getColor(this, R.color.text_secondary)
        val colorAccent = ContextCompat.getColor(this, R.color.accent_blue)

        // Update pre-allocated option cards without re-inflating XML
        for (idx in optionHolders.indices) {
            val holder = optionHolders[idx]
            val optionText = question.options.getOrNull(idx)
            if (optionText == null) {
                holder.root.visibility = View.GONE
                continue
            }
            holder.root.visibility = View.VISIBLE
            holder.tvLetter.text = ('A' + idx).toString()
            holder.tvText.text = optionText

            if (showFeedback) {
                when {
                    idx == question.answerIndex -> {
                        holder.root.setBackgroundResource(R.drawable.bg_option_correct)
                        holder.tvLetter.setTextColor(colorCorrect)
                        holder.ivStatus.visibility = View.VISIBLE
                        holder.ivStatus.setImageResource(R.drawable.ic_check)
                    }
                    idx == pickedIndex && pickedIndex != question.answerIndex -> {
                        holder.root.setBackgroundResource(R.drawable.bg_option_incorrect)
                        holder.tvLetter.setTextColor(colorIncorrect)
                        holder.ivStatus.visibility = View.VISIBLE
                        holder.ivStatus.setImageResource(R.drawable.ic_cross)
                    }
                    else -> {
                        holder.root.setBackgroundResource(R.drawable.bg_option_default)
                        holder.tvLetter.setTextColor(colorSecondary)
                        holder.ivStatus.visibility = View.GONE
                    }
                }
            } else {
                holder.ivStatus.visibility = View.GONE
                if (idx == pickedIndex) {
                    holder.root.setBackgroundResource(R.drawable.bg_option_selected)
                    holder.tvLetter.setTextColor(colorAccent)
                } else {
                    holder.root.setBackgroundResource(R.drawable.bg_option_default)
                    holder.tvLetter.setTextColor(colorAccent)
                }
            }

            holder.root.setOnClickListener {
                onOptionClicked(question, idx)
            }
        }

        // Answer Feedback Banner (for Smart, Random & Revision modes)
        if (showFeedback) {
            cardFeedback.visibility = View.VISIBLE
            val isCorrect = pickedIndex == question.answerIndex
            val correctLetter = ('A' + question.answerIndex).toString()
            val correctOptionText = question.options.getOrElse(question.answerIndex) { "" }

            if (isCorrect) {
                ivFeedbackIcon.setImageResource(R.drawable.ic_check)
                tvFeedbackTitle.text = "Correct Answer! Great job."
                tvFeedbackTitle.setTextColor(colorCorrect)
            } else {
                ivFeedbackIcon.setImageResource(R.drawable.ic_cross)
                tvFeedbackTitle.text = "Incorrect Answer"
                tvFeedbackTitle.setTextColor(colorIncorrect)
            }

            tvFeedbackCorrectLine.text = "Correct Answer: ($correctLetter) $correctOptionText"

            if (question.explanation.isNotBlank()) {
                tvFeedbackExplanation.visibility = View.VISIBLE
                tvFeedbackExplanation.text = "Explanation: ${question.explanation}"
            } else {
                tvFeedbackExplanation.visibility = View.GONE
            }
        } else {
            cardFeedback.visibility = View.GONE
        }

        // Navigation buttons state
        btnPrev.isEnabled = currentIndex > 0
        btnPrev.alpha = if (currentIndex > 0) 1.0f else 0.45f

        val isLastQuestion = currentIndex == total - 1
        btnNext.text = if (isLastQuestion) "Finish & Submit" else getString(R.string.btn_next)

        if (isImmediateMode) {
            val answered = lockedQuestions.contains(question.id)
            btnNext.alpha = if (answered) 1.0f else 0.6f
        } else {
            btnNext.alpha = 1.0f
        }

        scrollContent.post { scrollContent.smoothScrollTo(0, 0) }
    }

    private fun onOptionClicked(question: Question, optionIndex: Int) {
        val isImmediateMode = practiceMode != PracticeMode.MOCK_TEST

        // Rule: User must not be able to change the answer repeatedly after feedback is displayed
        if (isImmediateMode && lockedQuestions.contains(question.id)) {
            return
        }

        selectedAnswers[question.id] = optionIndex

        if (progressManager.isHapticEnabled()) {
            window.decorView.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)
        }

        if (isImmediateMode) {
            lockedQuestions.add(question.id)
            val isCorrect = optionIndex == question.answerIndex
            if (!isCorrect) {
                progressManager.recordSingleWrongAnswer(question.id)
            }
            if (progressManager.isSoundEnabled()) {
                playFeedbackTone(isCorrect)
            }
        }

        renderCurrentQuestion()
    }

    private fun playFeedbackTone(isCorrect: Boolean) {
        runCatching {
            val gen = toneGenerator ?: ToneGenerator(AudioManager.STREAM_MUSIC, 45).also {
                toneGenerator = it
            }
            val tone = if (isCorrect) ToneGenerator.TONE_PROP_ACK else ToneGenerator.TONE_PROP_NACK
            gen.startTone(tone, 110)
        }
    }

    private fun updateLiveScoreAndAccuracyRing() {
        if (practiceMode == PracticeMode.MOCK_TEST) {
            val answeredCount = selectedAnswers.size
            val total = activeQuestions.size
            tvLiveScore.text = "Answered: $answeredCount / $total"
            val completionPct = if (total > 0) ((answeredCount * 100) / total) else 0
            circularAccuracy.setAccentProgress(completionPct)
        } else {
            var correct = 0
            var incorrect = 0
            for (q in activeQuestions) {
                if (lockedQuestions.contains(q.id)) {
                    val picked = selectedAnswers[q.id]
                    if (picked == q.answerIndex) correct++ else incorrect++
                }
            }
            tvLiveScore.text = "✓ $correct   ✗ $incorrect"
            val attempted = correct + incorrect
            val accuracy = if (attempted > 0) ((correct * 100) / attempted) else 0
            circularAccuracy.setProgress(accuracy)
        }
    }

    private fun submitAndOpenResults() {
        countDownTimer?.cancel()
        val elapsedSeconds = ((System.currentTimeMillis() - sessionStartEpochMs) / 1000L).coerceAtLeast(1L)
        val result = ScoreCalculator.evaluateSession(activeQuestions, selectedAnswers, elapsedSeconds)

        val wrongIds = mutableListOf<Int>()
        val correctedIds = mutableListOf<Int>()
        for (q in activeQuestions) {
            val picked = selectedAnswers[q.id]
            if (picked != null && picked >= 0) {
                if (picked == q.answerIndex) {
                    correctedIds.add(q.id)
                } else {
                    wrongIds.add(q.id)
                }
            }
        }

        val session = baseSession
        if (session != null) {
            progressManager.recordSessionCompletion(
                sessionId = session.id,
                sessionTitle = tvSessionName.text.toString(),
                modeName = practiceMode.name,
                subjectId = session.subjectId,
                chapterId = session.chapterId,
                result = result,
                wrongQuestionIds = wrongIds,
                correctedQuestionIds = correctedIds
            )
        }

        val qIdsArray = activeQuestions.map { it.id }.toIntArray()
        val pickedArray = activeQuestions.map { selectedAnswers[it.id] ?: -1 }.toIntArray()

        val resultIntent = Intent(this, ResultActivity::class.java).apply {
            putExtra(ResultActivity.EXTRA_SESSION_ID, session?.id ?: "mp_gas_set1")
            putExtra(ResultActivity.EXTRA_SESSION_TITLE, tvSessionName.text.toString())
            putExtra(ResultActivity.EXTRA_EXAM_NAME, session?.examName ?: "Offline Exam")
            putExtra(ResultActivity.EXTRA_PRACTICE_MODE, practiceMode.name)
            putExtra(ResultActivity.EXTRA_TOTAL_QUESTIONS, result.totalQuestions)
            putExtra(ResultActivity.EXTRA_CORRECT_COUNT, result.correctCount)
            putExtra(ResultActivity.EXTRA_INCORRECT_COUNT, result.incorrectCount)
            putExtra(ResultActivity.EXTRA_UNANSWERED_COUNT, result.unansweredCount)
            putExtra(ResultActivity.EXTRA_ACCURACY_PERCENT, result.accuracyPercent)
            putExtra(ResultActivity.EXTRA_TOTAL_SCORE, result.totalScore)
            putExtra(ResultActivity.EXTRA_TIME_SECONDS, result.timeTakenSeconds)
            putExtra(ResultActivity.EXTRA_QUESTION_IDS, qIdsArray)
            putExtra(ResultActivity.EXTRA_PICKED_ANSWERS, pickedArray)
        }
        startActivity(resultIntent)
        finish()
    }

    private fun confirmExitOrFinish() {
        if (selectedAnswers.isEmpty()) {
            finish()
            return
        }
        AlertDialog.Builder(this)
            .setTitle("Leave Practice Session?")
            .setMessage("You can submit your current progress now or exit to the previous screen.")
            .setPositiveButton("Submit Now") { _, _ ->
                submitAndOpenResults()
            }
            .setNeutralButton("Exit Without Saving") { _, _ ->
                finish()
            }
            .setNegativeButton("Continue Practice", null)
            .show()
    }
}
