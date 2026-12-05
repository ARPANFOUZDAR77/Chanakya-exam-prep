package com.example

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.questions.QuestionRepository
import com.example.ui.CircularAccuracyView
import com.example.utils.ProgressManager
import com.example.utils.ScoreCalculator
import com.example.utils.SessionResult
import com.example.utils.ShareUtils

class ResultActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_SESSION_ID = "extra_session_id"
        const val EXTRA_SESSION_TITLE = "extra_session_title"
        const val EXTRA_EXAM_NAME = "extra_exam_name"
        const val EXTRA_PRACTICE_MODE = "extra_practice_mode"
        const val EXTRA_TOTAL_QUESTIONS = "extra_total_questions"
        const val EXTRA_CORRECT_COUNT = "extra_correct_count"
        const val EXTRA_INCORRECT_COUNT = "extra_incorrect_count"
        const val EXTRA_UNANSWERED_COUNT = "extra_unanswered_count"
        const val EXTRA_ACCURACY_PERCENT = "extra_accuracy_percent"
        const val EXTRA_TOTAL_SCORE = "extra_total_score"
        const val EXTRA_TIME_SECONDS = "extra_time_seconds"
        const val EXTRA_QUESTION_IDS = "extra_question_ids"
        const val EXTRA_PICKED_ANSWERS = "extra_picked_answers"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        ProgressManager.applySavedTheme(this)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val sessionId = intent.getStringExtra(EXTRA_SESSION_ID) ?: "mp_gas_set1"
        val sessionTitle = intent.getStringExtra(EXTRA_SESSION_TITLE) ?: "Practice Session"
        val examName = intent.getStringExtra(EXTRA_EXAM_NAME) ?: "Madhyamik"
        val practiceMode = intent.getStringExtra(EXTRA_PRACTICE_MODE) ?: "SMART_PRACTICE"

        val totalQ = intent.getIntExtra(EXTRA_TOTAL_QUESTIONS, 0)
        val correct = intent.getIntExtra(EXTRA_CORRECT_COUNT, 0)
        val incorrect = intent.getIntExtra(EXTRA_INCORRECT_COUNT, 0)
        val unanswered = intent.getIntExtra(EXTRA_UNANSWERED_COUNT, 0)
        val accuracy = intent.getIntExtra(EXTRA_ACCURACY_PERCENT, 0)
        val totalScore = intent.getIntExtra(EXTRA_TOTAL_SCORE, 0)
        val timeSeconds = intent.getLongExtra(EXTRA_TIME_SECONDS, 0L)

        val questionIds = intent.getIntArrayExtra(EXTRA_QUESTION_IDS) ?: IntArray(0)
        val pickedAnswers = intent.getIntArrayExtra(EXTRA_PICKED_ANSWERS) ?: IntArray(0)

        val perfMessage = ScoreCalculator.getPerformanceMessage(accuracy)
        val sessionResult = SessionResult(
            totalQuestions = totalQ,
            correctCount = correct,
            incorrectCount = incorrect,
            unansweredCount = unanswered,
            accuracyPercent = accuracy,
            totalScore = totalScore,
            timeTakenSeconds = timeSeconds,
            performanceMessage = perfMessage
        )

        val btnBack: ImageButton = findViewById(R.id.btnResultBack)
        val btnShareTop: ImageButton = findViewById(R.id.btnResultShareTop)
        val tvTitle: TextView = findViewById(R.id.tvResultSessionTitle)
        val circularAccuracy: CircularAccuracyView = findViewById(R.id.circularResultAccuracy)
        val tvPerfMessage: TextView = findViewById(R.id.tvResultPerformanceMessage)
        val tvScoreTime: TextView = findViewById(R.id.tvResultScoreAndTime)

        val tvTotal: TextView = findViewById(R.id.tvResultTotalCount)
        val tvCorrect: TextView = findViewById(R.id.tvResultCorrectCount)
        val tvIncorrect: TextView = findViewById(R.id.tvResultIncorrectCount)
        val tvUnanswered: TextView = findViewById(R.id.tvResultUnansweredCount)

        val btnRetry: Button = findViewById(R.id.btnResultRetry)
        val btnReview: Button = findViewById(R.id.btnResultReview)
        val btnShare: Button = findViewById(R.id.btnResultShare)
        val btnHome: Button = findViewById(R.id.btnResultHome)

        val sectionReview: LinearLayout = findViewById(R.id.sectionAnswerReview)
        val containerReviewItems: LinearLayout = findViewById(R.id.containerReviewItems)

        tvTitle.text = "$examName • $sessionTitle"
        circularAccuracy.setProgress(accuracy)
        tvPerfMessage.text = perfMessage
        tvPerfMessage.setTextColor(
            ContextCompat.getColor(
                this,
                when {
                    accuracy >= 70 -> R.color.correct_green
                    accuracy >= 45 -> R.color.warning_orange
                    else -> R.color.incorrect_red
                }
            )
        )

        tvScoreTime.text =
            "Total Score: $totalScore pts  •  Time Taken: ${ScoreCalculator.formatDuration(timeSeconds)}"

        tvTotal.text = totalQ.toString()
        tvCorrect.text = correct.toString()
        tvIncorrect.text = incorrect.toString()
        tvUnanswered.text = unanswered.toString()

        var reviewPopulated = false

        btnReview.setOnClickListener {
            if (sectionReview.visibility == View.VISIBLE) {
                sectionReview.visibility = View.GONE
                btnReview.text = getString(R.string.btn_review)
            } else {
                if (!reviewPopulated) {
                    populateAnswerReview(containerReviewItems, questionIds, pickedAnswers)
                    reviewPopulated = true
                }
                sectionReview.visibility = View.VISIBLE
                btnReview.text = "Hide Review"
            }
        }

        btnRetry.setOnClickListener {
            val retryIntent = Intent(this, PracticeActivity::class.java).apply {
                putExtra(PracticeActivity.EXTRA_SESSION_ID, sessionId)
                putExtra(PracticeActivity.EXTRA_PRACTICE_MODE, practiceMode)
            }
            startActivity(retryIntent)
            finish()
        }

        val shareAction = {
            ShareUtils.sharePracticeResult(
                context = this,
                sessionTitle = sessionTitle,
                examName = examName,
                result = sessionResult
            )
        }
        btnShare.setOnClickListener { shareAction() }
        btnShareTop.setOnClickListener { shareAction() }

        val goHomeAction = {
            val homeIntent = Intent(this, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            }
            startActivity(homeIntent)
            finish()
        }
        btnHome.setOnClickListener { goHomeAction() }
        btnBack.setOnClickListener { goHomeAction() }
    }

    private fun populateAnswerReview(
        container: LinearLayout,
        questionIds: IntArray,
        pickedAnswers: IntArray
    ) {
        container.removeAllViews()
        val dp = resources.displayMetrics.density

        questionIds.forEachIndexed { idx, qId ->
            val question = QuestionRepository.getQuestionById(qId) ?: return@forEachIndexed
            val picked = pickedAnswers.getOrElse(idx) { -1 }
            val isCorrect = picked == question.answerIndex
            val isSkipped = picked < 0

            val card = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setBackgroundResource(R.drawable.bg_card_primary)
                val pad = (14 * dp).toInt()
                setPadding(pad, pad, pad, pad)
                val params = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                )
                params.bottomMargin = (10 * dp).toInt()
                layoutParams = params
            }

            val qText = TextView(this).apply {
                text = question.text
                setTextColor(ContextCompat.getColor(this@ResultActivity, R.color.text_primary))
                textSize = 15f
                setTypeface(typeface, android.graphics.Typeface.BOLD)
            }
            card.addView(qText)

            val userAnswerText = if (isSkipped) {
                "Your Answer: Unanswered (Skipped)"
            } else {
                val letter = ('A' + picked).toString()
                val opt = question.options.getOrElse(picked) { "" }
                "Your Answer: ($letter) $opt"
            }

            val tvUserAns = TextView(this).apply {
                text = userAnswerText
                setTextColor(
                    ContextCompat.getColor(
                        this@ResultActivity,
                        when {
                            isSkipped -> R.color.warning_orange
                            isCorrect -> R.color.correct_green
                            else -> R.color.incorrect_red
                        }
                    )
                )
                textSize = 13f
                setPadding(0, (8 * dp).toInt(), 0, 0)
            }
            card.addView(tvUserAns)

            val correctLetter = ('A' + question.answerIndex).toString()
            val correctOpt = question.options.getOrElse(question.answerIndex) { "" }
            val tvCorrectAns = TextView(this).apply {
                text = "Correct Answer: ($correctLetter) $correctOpt"
                setTextColor(ContextCompat.getColor(this@ResultActivity, R.color.correct_green))
                textSize = 13f
                setTypeface(typeface, android.graphics.Typeface.BOLD)
                setPadding(0, (4 * dp).toInt(), 0, 0)
            }
            card.addView(tvCorrectAns)

            if (question.explanation.isNotBlank()) {
                val tvExp = TextView(this).apply {
                    text = "Explanation: ${question.explanation}"
                    setTextColor(ContextCompat.getColor(this@ResultActivity, R.color.text_secondary))
                    textSize = 12f
                    setPadding(0, (6 * dp).toInt(), 0, 0)
                }
                card.addView(tvExp)
            }

            container.addView(card)
        }
    }
}
