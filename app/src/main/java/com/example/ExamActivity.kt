package com.example

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.adapter.DrilldownItem
import com.example.adapter.SessionAdapter
import com.example.adapter.SubjectAdapter
import com.example.data.Chapter
import com.example.data.ExamCategory
import com.example.data.PracticeMode
import com.example.data.PracticeSession
import com.example.data.Subject
import com.example.questions.QuestionRepository
import com.example.utils.ExamLogoLoader
import com.example.utils.ProgressManager

class ExamActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_EXAM_ID = "extra_exam_id"
        const val EXTRA_SUBJECT_ID = "extra_subject_id"
        const val EXTRA_INITIAL_MODE = "extra_initial_mode"
    }

    private enum class Level {
        SUBJECTS,
        CHAPTERS,
        SESSIONS
    }

    private lateinit var progressManager: ProgressManager
    private lateinit var ivHeaderLogo: ImageView
    private lateinit var tvTitle: TextView
    private lateinit var tvBreadcrumb: TextView
    private lateinit var btnHeaderEnroll: TextView
    private lateinit var layoutModeBar: LinearLayout
    private lateinit var layoutRandomCountBar: LinearLayout
    private lateinit var rvList: RecyclerView

    private lateinit var pillSmart: TextView
    private lateinit var pillMock: TextView
    private lateinit var pillRandom: TextView
    private lateinit var pillRevision: TextView

    private lateinit var pillCount5: TextView
    private lateinit var pillCount10: TextView
    private lateinit var pillCount15: TextView
    private lateinit var pillCount20: TextView

    private var currentExam: ExamCategory? = null
    private var currentSubject: Subject? = null
    private var currentChapter: Chapter? = null
    private var currentLevel: Level = Level.SUBJECTS
    private var selectedMode: PracticeMode = PracticeMode.SMART_PRACTICE
    private var selectedRandomCount: Int = 10

    override fun onCreate(savedInstanceState: Bundle?) {
        ProgressManager.applySavedTheme(this)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_exam)

        progressManager = ProgressManager(this)

        val btnBack: ImageButton = findViewById(R.id.btnExamBack)
        ivHeaderLogo = findViewById(R.id.ivExamHeaderLogo)
        tvTitle = findViewById(R.id.tvDrilldownTitle)
        tvBreadcrumb = findViewById(R.id.tvDrilldownBreadcrumb)
        btnHeaderEnroll = findViewById(R.id.btnExamHeaderEnroll)
        layoutModeBar = findViewById(R.id.layoutModeSelectorBar)
        layoutRandomCountBar = findViewById(R.id.layoutExamRandomCountBar)
        rvList = findViewById(R.id.rvDrilldownList)
        rvList.layoutManager = LinearLayoutManager(this)
        rvList.itemAnimator = null

        pillSmart = findViewById(R.id.pillModeSmart)
        pillMock = findViewById(R.id.pillModeMock)
        pillRandom = findViewById(R.id.pillModeRandom)
        pillRevision = findViewById(R.id.pillModeRevision)

        pillCount5 = findViewById(R.id.pillExamCount5)
        pillCount10 = findViewById(R.id.pillExamCount10)
        pillCount15 = findViewById(R.id.pillExamCount15)
        pillCount20 = findViewById(R.id.pillExamCount20)

        val examId = intent.getStringExtra(EXTRA_EXAM_ID)
            ?: progressManager.getEnrolledExamId()
            ?: "madhyamik"
        val subjectId = intent.getStringExtra(EXTRA_SUBJECT_ID)
        val initialModeStr = intent.getStringExtra(EXTRA_INITIAL_MODE)
        if (initialModeStr != null) {
            selectedMode = runCatching { PracticeMode.valueOf(initialModeStr) }
                .getOrDefault(PracticeMode.SMART_PRACTICE)
        }

        currentExam = QuestionRepository.getExamById(examId) ?: QuestionRepository.examCategories.first()

        val exam = currentExam!!
        ExamLogoLoader.loadExamLogoWithFallbacks(
            imageView = ivHeaderLogo,
            examId = exam.id,
            logoUrls = exam.logoUrls,
            fallbackDrawableRes = R.drawable.ic_book
        )

        updateEnrollHeaderButton()
        btnHeaderEnroll.setOnClickListener {
            val ex = currentExam ?: return@setOnClickListener
            val isAlreadyEnrolled = progressManager.getEnrolledExamId() == ex.id
            if (isAlreadyEnrolled) {
                progressManager.setEnrolledExamId(null)
                Toast.makeText(
                    this,
                    "Unenrolled from ${ex.name}. Now showing all exams.",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                progressManager.setEnrolledExamId(ex.id)
                Toast.makeText(
                    this,
                    "Enrolled in ${ex.name}! Set as your active exam.",
                    Toast.LENGTH_SHORT
                ).show()
            }
            updateEnrollHeaderButton()
        }

        if (subjectId != null) {
            currentSubject = currentExam?.subjects?.find { it.id == subjectId }
        }

        setupModePills()
        setupRandomCountPills()

        btnBack.setOnClickListener {
            navigateUpLevel()
        }

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                navigateUpLevel()
            }
        })

        if (currentSubject != null) {
            showChapters(currentSubject!!)
        } else {
            showSubjects(currentExam!!)
        }
    }

    override fun onResume() {
        super.onResume()
        updateEnrollHeaderButton()
        if (currentLevel == Level.SESSIONS && currentChapter != null) {
            showSessions(currentChapter!!)
        }
    }

    private fun updateEnrollHeaderButton() {
        val ex = currentExam ?: return
        val isEnrolled = progressManager.getEnrolledExamId() == ex.id
        if (isEnrolled) {
            btnHeaderEnroll.text = "✓ Enrolled"
            btnHeaderEnroll.setBackgroundResource(R.drawable.bg_badge_green)
            btnHeaderEnroll.setTextColor(ContextCompat.getColor(this, R.color.correct_green))
        } else {
            btnHeaderEnroll.text = "Enroll"
            btnHeaderEnroll.setBackgroundResource(R.drawable.bg_badge_blue)
            btnHeaderEnroll.setTextColor(ContextCompat.getColor(this, R.color.accent_blue))
        }
    }

    private fun setupModePills() {
        val updatePillUI = {
            val map = mapOf(
                PracticeMode.SMART_PRACTICE to pillSmart,
                PracticeMode.MOCK_TEST to pillMock,
                PracticeMode.RANDOM_PRACTICE to pillRandom,
                PracticeMode.REVISION_PRACTICE to pillRevision
            )
            for ((mode, pill) in map) {
                if (mode == selectedMode) {
                    pill.setBackgroundResource(R.drawable.bg_pill_selected)
                    pill.setTextColor(ContextCompat.getColor(this, R.color.white))
                } else {
                    pill.setBackgroundResource(R.drawable.bg_pill_unselected)
                    pill.setTextColor(ContextCompat.getColor(this, R.color.text_primary))
                }
            }
            layoutRandomCountBar.visibility =
                if (selectedMode == PracticeMode.RANDOM_PRACTICE) View.VISIBLE else View.GONE
        }

        pillSmart.setOnClickListener {
            selectedMode = PracticeMode.SMART_PRACTICE
            updatePillUI()
        }
        pillMock.setOnClickListener {
            selectedMode = PracticeMode.MOCK_TEST
            updatePillUI()
        }
        pillRandom.setOnClickListener {
            selectedMode = PracticeMode.RANDOM_PRACTICE
            updatePillUI()
        }
        pillRevision.setOnClickListener {
            selectedMode = PracticeMode.REVISION_PRACTICE
            updatePillUI()
        }
        updatePillUI()
    }

    private fun setupRandomCountPills() {
        val countMap = listOf(
            5 to pillCount5,
            10 to pillCount10,
            15 to pillCount15,
            20 to pillCount20
        )
        fun updateCountUI() {
            for ((count, pill) in countMap) {
                if (count == selectedRandomCount) {
                    pill.setBackgroundResource(R.drawable.bg_pill_selected)
                    pill.setTextColor(ContextCompat.getColor(this, R.color.white))
                } else {
                    pill.setBackgroundResource(R.drawable.bg_pill_unselected)
                    pill.setTextColor(ContextCompat.getColor(this, R.color.text_primary))
                }
            }
        }
        for ((count, pill) in countMap) {
            pill.setOnClickListener {
                selectedRandomCount = count
                updateCountUI()
            }
        }
        updateCountUI()
    }

    private fun showSubjects(exam: ExamCategory) {
        currentLevel = Level.SUBJECTS
        currentSubject = null
        currentChapter = null
        layoutModeBar.visibility = View.GONE

        tvTitle.text = exam.name
        tvBreadcrumb.text = "${exam.name} → Select Subject (${exam.subjects.size})"

        val items = exam.subjects.map { subject ->
            val stat = progressManager.getSubjectStat(subject.id, subject.name)
            val statLabel = if (stat.attempted > 0) {
                "${subject.chapters.size} Chapters • ${subject.totalQuestions} MCQs • Acc: ${stat.accuracyPercent}%"
            } else {
                "${subject.chapters.size} Chapters • ${subject.totalSessions} Sets • ${subject.totalQuestions} MCQs"
            }
            DrilldownItem(
                id = subject.id,
                title = subject.name,
                subtitle = subject.subtitle,
                statsText = statLabel
            )
        }

        rvList.adapter = SubjectAdapter(items) { clicked ->
            val sub = exam.subjects.find { it.id == clicked.id } ?: return@SubjectAdapter
            showChapters(sub)
        }
    }

    private fun showChapters(subject: Subject) {
        currentLevel = Level.CHAPTERS
        currentSubject = subject
        currentChapter = null
        layoutModeBar.visibility = View.GONE

        tvTitle.text = subject.name
        tvBreadcrumb.text = "${currentExam?.name} → ${subject.name} → Select Chapter (${subject.chapters.size})"

        val items = subject.chapters.map { chapter ->
            val totalQ = chapter.sessions.sumOf { it.questions.size }
            val stat = progressManager.getChapterStat(chapter.id, chapter.name)
            val statLabel = if (stat.attempted > 0) {
                "${chapter.sessions.size} Practice Sets • $totalQ MCQs • Accuracy: ${stat.accuracyPercent}%"
            } else {
                "${chapter.sessions.size} Practice Sets • $totalQ Questions"
            }
            DrilldownItem(
                id = chapter.id,
                title = chapter.name,
                subtitle = chapter.description,
                statsText = statLabel
            )
        }

        rvList.adapter = SubjectAdapter(items) { clicked ->
            val chap = subject.chapters.find { it.id == clicked.id } ?: return@SubjectAdapter
            showSessions(chap)
        }
    }

    private fun showSessions(chapter: Chapter) {
        currentLevel = Level.SESSIONS
        currentChapter = chapter
        layoutModeBar.visibility = View.VISIBLE

        tvTitle.text = chapter.name
        tvBreadcrumb.text = "${currentExam?.name} → ${currentSubject?.name} → Sessions"

        rvList.adapter = SessionAdapter(chapter.sessions, progressManager) { session ->
            val count = if (selectedMode == PracticeMode.RANDOM_PRACTICE) selectedRandomCount else 0
            launchPracticeSession(session, selectedMode, count)
        }
    }

    private fun launchPracticeSession(
        session: PracticeSession,
        mode: PracticeMode,
        randomCount: Int
    ) {
        val intent = Intent(this, PracticeActivity::class.java).apply {
            putExtra(PracticeActivity.EXTRA_SESSION_ID, session.id)
            putExtra(PracticeActivity.EXTRA_PRACTICE_MODE, mode.name)
            putExtra(PracticeActivity.EXTRA_EXAM_ID, session.examId)
            putExtra(PracticeActivity.EXTRA_SUBJECT_ID, session.subjectId)
            putExtra(PracticeActivity.EXTRA_RANDOM_COUNT, randomCount)
        }
        startActivity(intent)
    }

    private fun navigateUpLevel() {
        when (currentLevel) {
            Level.SESSIONS -> {
                val sub = currentSubject
                if (sub != null) {
                    showChapters(sub)
                } else {
                    finish()
                }
            }
            Level.CHAPTERS -> {
                val exam = currentExam
                if (exam != null) {
                    showSubjects(exam)
                } else {
                    finish()
                }
            }
            Level.SUBJECTS -> {
                finish()
            }
        }
    }
}
