package com.example

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.adapter.ExamAdapter
import com.example.adapter.SessionAdapter
import com.example.data.ExamCategory
import com.example.data.PracticeMode
import com.example.data.PracticeSession
import com.example.questions.QuestionRepository
import com.example.ui.CircularAccuracyView
import com.example.utils.ExamLogoLoader
import com.example.utils.ProgressManager
import com.example.utils.SecurityVault

class MainActivity : AppCompatActivity() {

    private enum class BottomTab {
        HOME,
        EXAMS,
        PRACTICE,
        PERFORMANCE
    }

    private lateinit var progressManager: ProgressManager

    // Tab containers
    private lateinit var tabHome: ScrollView
    private lateinit var tabExams: LinearLayout
    private lateinit var tabPractice: ScrollView
    private lateinit var tabPerformance: ScrollView

    // Bottom Navigation Views
    private lateinit var navHome: LinearLayout
    private lateinit var navExams: LinearLayout
    private lateinit var navPractice: LinearLayout
    private lateinit var navPerformance: LinearLayout
    private lateinit var ivNavHome: ImageView
    private lateinit var ivNavExams: ImageView
    private lateinit var ivNavPractice: ImageView
    private lateinit var ivNavPerformance: ImageView
    private lateinit var tvNavHome: TextView
    private lateinit var tvNavExams: TextView
    private lateinit var tvNavPractice: TextView
    private lateinit var tvNavPerformance: TextView

    // Home Views
    private lateinit var tvHeroStatusTitle: TextView
    private lateinit var tvHeroStatusSubtitle: TextView
    private lateinit var circularHomeAccuracy: CircularAccuracyView
    private lateinit var cardEnrolledExamBanner: LinearLayout
    private lateinit var ivEnrolledExamLogo: ImageView
    private lateinit var tvEnrolledExamName: TextView
    private lateinit var tvEnrolledExamSub: TextView
    private lateinit var btnChangeEnrollment: TextView
    private lateinit var tvQuickContinueSub: TextView
    private lateinit var tvExamCategoriesHeader: TextView
    private lateinit var rvHomeExams: RecyclerView
    private lateinit var rvHomeLatestSessions: RecyclerView

    // Course Chips
    private lateinit var chipAll: TextView
    private lateinit var chipExamPrep: TextView
    private lateinit var chipMadhyamik: TextView
    private lateinit var chipHS: TextView
    private lateinit var chipSkills: TextView

    // Exams Tab Views
    private lateinit var rvAllExamsTab: RecyclerView

    // Practice Tab Studio Views
    private lateinit var cardModeSmart: LinearLayout
    private lateinit var cardModeMock: LinearLayout
    private lateinit var cardModeRandom: LinearLayout
    private lateinit var cardModeRevision: LinearLayout
    private lateinit var tvBadgeModeSmart: TextView
    private lateinit var tvBadgeModeMock: TextView
    private lateinit var tvBadgeModeRandom: TextView
    private lateinit var tvBadgeModeRevision: TextView
    private lateinit var tvRevisionWrongCount: TextView

    private lateinit var tvPracticeStudioModeLabel: TextView
    private lateinit var tvPracticeStudioSummary: TextView
    private lateinit var btnPracticeStudioLaunchNow: Button
    private lateinit var containerPracticeExamPills: LinearLayout
    private lateinit var containerPracticeSubjectPills: LinearLayout
    private lateinit var pillDiffAll: TextView
    private lateinit var pillDiffEasy: TextView
    private lateinit var pillDiffMedium: TextView
    private lateinit var pillDiffHard: TextView
    private lateinit var layoutRandomCountSelector: LinearLayout
    private lateinit var pillCount5: TextView
    private lateinit var pillCount10: TextView
    private lateinit var pillCount15: TextView
    private lateinit var pillCount20: TextView
    private lateinit var tvPracticeSessionsListHeader: TextView
    private lateinit var rvAllPracticeSessions: RecyclerView

    // Performance Tab Views
    private lateinit var circularPerfOverall: CircularAccuracyView
    private lateinit var tvPerfSessionsCount: TextView
    private lateinit var tvPerfBestScore: TextView
    private lateinit var tvPerfLastSession: TextView
    private lateinit var tvPerfTotalQuestions: TextView
    private lateinit var tvPerfCorrectCount: TextView
    private lateinit var tvPerfIncorrectCount: TextView
    private lateinit var tvPerfMistakeTitle: TextView
    private lateinit var containerSubjectBreakdown: LinearLayout

    private lateinit var homeExamAdapter: ExamAdapter
    private lateinit var allExamsAdapter: ExamAdapter
    private lateinit var homeSessionAdapter: SessionAdapter
    private lateinit var allPracticeSessionAdapter: SessionAdapter

    private var currentTab: BottomTab = BottomTab.HOME
    private var activeCourseTagFilter: String = "ALL"

    // Practice Tab Studio Active State (Zero popup dialogs)
    private var studioSelectedMode: PracticeMode = PracticeMode.SMART_PRACTICE
    private var studioSelectedExamId: String = "ALL"
    private var studioSelectedSubjectId: String = "ALL"
    private var studioSelectedDifficulty: String = "ALL"
    private var studioRandomCount: Int = 10
    private var studioFilteredSessions: List<PracticeSession> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        ProgressManager.applySavedTheme(this)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        progressManager = ProgressManager(this)
        SecurityVault.verifyPackageIntegrity(this)

        // Default Practice Studio Exam filter to user's enrolled exam if enrolled
        studioSelectedExamId = progressManager.getEnrolledExamId() ?: "ALL"

        bindViews()
        setupTopCoursesFilter()
        setupQuickActions()
        setupRecyclerViews()
        setupPracticeTabModes()
        setupBottomNavigation()

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (currentTab != BottomTab.HOME) {
                    switchTab(BottomTab.HOME)
                } else {
                    isEnabled = false
                    onBackPressedDispatcher.onBackPressed()
                }
            }
        })

        refreshDashboardAndStats()
    }

    override fun onResume() {
        super.onResume()
        refreshDashboardAndStats()
    }

    private fun bindViews() {
        val btnSettings: ImageButton = findViewById(R.id.btnOpenSettings)
        btnSettings.setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }

        tabHome = findViewById(R.id.tabHomeContainer)
        tabExams = findViewById(R.id.tabExamsContainer)
        tabPractice = findViewById(R.id.tabPracticeContainer)
        tabPerformance = findViewById(R.id.tabPerformanceContainer)

        navHome = findViewById(R.id.navTabHome)
        navExams = findViewById(R.id.navTabExams)
        navPractice = findViewById(R.id.navTabPractice)
        navPerformance = findViewById(R.id.navTabPerformance)

        ivNavHome = findViewById(R.id.ivNavHome)
        ivNavExams = findViewById(R.id.ivNavExams)
        ivNavPractice = findViewById(R.id.ivNavPractice)
        ivNavPerformance = findViewById(R.id.ivNavPerformance)

        tvNavHome = findViewById(R.id.tvNavHome)
        tvNavExams = findViewById(R.id.tvNavExams)
        tvNavPractice = findViewById(R.id.tvNavPractice)
        tvNavPerformance = findViewById(R.id.tvNavPerformance)

        tvHeroStatusTitle = findViewById(R.id.tvHeroStatusTitle)
        tvHeroStatusSubtitle = findViewById(R.id.tvHeroStatusSubtitle)
        circularHomeAccuracy = findViewById(R.id.circularHomeAccuracy)
        cardEnrolledExamBanner = findViewById(R.id.cardEnrolledExamBanner)
        ivEnrolledExamLogo = findViewById(R.id.ivEnrolledExamLogo)
        tvEnrolledExamName = findViewById(R.id.tvEnrolledExamName)
        tvEnrolledExamSub = findViewById(R.id.tvEnrolledExamSub)
        btnChangeEnrollment = findViewById(R.id.btnChangeEnrollment)
        tvQuickContinueSub = findViewById(R.id.tvQuickContinueSub)
        tvExamCategoriesHeader = findViewById(R.id.tvExamCategoriesHeader)
        rvHomeExams = findViewById(R.id.rvHomeExams)
        rvHomeLatestSessions = findViewById(R.id.rvHomeLatestSessions)

        chipAll = findViewById(R.id.chipCourseAll)
        chipExamPrep = findViewById(R.id.chipCourseExamPrep)
        chipMadhyamik = findViewById(R.id.chipCourseMadhyamik)
        chipHS = findViewById(R.id.chipCourseHS)
        chipSkills = findViewById(R.id.chipCourseSkills)

        rvAllExamsTab = findViewById(R.id.rvAllExamsTab)

        cardModeSmart = findViewById(R.id.cardModeSmart)
        cardModeMock = findViewById(R.id.cardModeMock)
        cardModeRandom = findViewById(R.id.cardModeRandom)
        cardModeRevision = findViewById(R.id.cardModeRevision)
        tvBadgeModeSmart = findViewById(R.id.tvBadgeModeSmart)
        tvBadgeModeMock = findViewById(R.id.tvBadgeModeMock)
        tvBadgeModeRandom = findViewById(R.id.tvBadgeModeRandom)
        tvBadgeModeRevision = findViewById(R.id.tvBadgeModeRevision)
        tvRevisionWrongCount = findViewById(R.id.tvRevisionWrongCount)

        tvPracticeStudioModeLabel = findViewById(R.id.tvPracticeStudioModeLabel)
        tvPracticeStudioSummary = findViewById(R.id.tvPracticeStudioSummary)
        btnPracticeStudioLaunchNow = findViewById(R.id.btnPracticeStudioLaunchNow)
        containerPracticeExamPills = findViewById(R.id.containerPracticeExamPills)
        containerPracticeSubjectPills = findViewById(R.id.containerPracticeSubjectPills)
        pillDiffAll = findViewById(R.id.pillDiffAll)
        pillDiffEasy = findViewById(R.id.pillDiffEasy)
        pillDiffMedium = findViewById(R.id.pillDiffMedium)
        pillDiffHard = findViewById(R.id.pillDiffHard)
        layoutRandomCountSelector = findViewById(R.id.layoutRandomCountSelector)
        pillCount5 = findViewById(R.id.pillCount5)
        pillCount10 = findViewById(R.id.pillCount10)
        pillCount15 = findViewById(R.id.pillCount15)
        pillCount20 = findViewById(R.id.pillCount20)
        tvPracticeSessionsListHeader = findViewById(R.id.tvPracticeSessionsListHeader)
        rvAllPracticeSessions = findViewById(R.id.rvAllPracticeSessions)

        circularPerfOverall = findViewById(R.id.circularPerfOverall)
        tvPerfSessionsCount = findViewById(R.id.tvPerfSessionsCount)
        tvPerfBestScore = findViewById(R.id.tvPerfBestScore)
        tvPerfLastSession = findViewById(R.id.tvPerfLastSession)
        tvPerfTotalQuestions = findViewById(R.id.tvPerfTotalQuestions)
        tvPerfCorrectCount = findViewById(R.id.tvPerfCorrectCount)
        tvPerfIncorrectCount = findViewById(R.id.tvPerfIncorrectCount)
        tvPerfMistakeTitle = findViewById(R.id.tvPerfMistakeTitle)
        containerSubjectBreakdown = findViewById(R.id.containerSubjectBreakdown)

        val tvViewAllExams: TextView = findViewById(R.id.tvViewAllExams)
        tvViewAllExams.setOnClickListener {
            switchTab(BottomTab.EXAMS)
        }

        btnChangeEnrollment.setOnClickListener {
            showEnrollmentSelectorDialog()
        }
        cardEnrolledExamBanner.setOnClickListener {
            val enrolledId = progressManager.getEnrolledExamId()
            val enrolledExam = if (enrolledId != null) QuestionRepository.getExamById(enrolledId) else null
            if (enrolledExam != null) {
                openExamDrilldown(enrolledExam)
            } else {
                showEnrollmentSelectorDialog()
            }
        }
    }

    private fun showEnrollmentSelectorDialog() {
        val allExams = QuestionRepository.examCategories
        val currentEnrolledId = progressManager.getEnrolledExamId()

        val options = mutableListOf<String>()
        options.add(
            if (currentEnrolledId == null) "✓ Show All Exams (No Single Exam Locked)"
            else "Show All Exams (Clear Enrollment Filter)"
        )
        allExams.forEach { exam ->
            val prefix = if (exam.id == currentEnrolledId) "✓ " else ""
            options.add("${prefix}${exam.name} (${exam.totalSubjects} Subjects • ${exam.totalQuestions} MCQs)")
        }

        AlertDialog.Builder(this)
            .setTitle("Select Exam Enrollment")
            .setItems(options.toTypedArray()) { _, which ->
                if (which == 0) {
                    progressManager.setEnrolledExamId(null)
                    studioSelectedExamId = "ALL"
                    studioSelectedSubjectId = "ALL"
                    Toast.makeText(
                        this,
                        "Enrollment cleared. Showing all exam categories.",
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    val chosen = allExams[which - 1]
                    progressManager.setEnrolledExamId(chosen.id)
                    studioSelectedExamId = chosen.id
                    studioSelectedSubjectId = "ALL"
                    Toast.makeText(
                        this,
                        "Enrolled in ${chosen.name}! App is now tailored to ${chosen.name}.",
                        Toast.LENGTH_SHORT
                    ).show()
                }
                refreshDashboardAndStats()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun toggleExamEnrollment(exam: ExamCategory) {
        val currentId = progressManager.getEnrolledExamId()
        if (currentId == exam.id) {
            AlertDialog.Builder(this)
                .setTitle("Enrolled in ${exam.name}")
                .setMessage("You are currently enrolled in ${exam.name}. Would you like to change or clear your enrollment?")
                .setPositiveButton("Change Exam") { _, _ ->
                    showEnrollmentSelectorDialog()
                }
                .setNeutralButton("Show All Exams") { _, _ ->
                    progressManager.setEnrolledExamId(null)
                    studioSelectedExamId = "ALL"
                    studioSelectedSubjectId = "ALL"
                    refreshDashboardAndStats()
                }
                .setNegativeButton("Keep ${exam.name}", null)
                .show()
        } else {
            progressManager.setEnrolledExamId(exam.id)
            studioSelectedExamId = exam.id
            studioSelectedSubjectId = "ALL"
            Toast.makeText(
                this,
                "Enrolled in ${exam.name}! All sessions & practice now focus on ${exam.name}.",
                Toast.LENGTH_SHORT
            ).show()
            refreshDashboardAndStats()
        }
    }

    private fun setupTopCoursesFilter() {
        val chips = listOf(
            chipAll to "ALL",
            chipExamPrep to "Exam Preparation",
            chipMadhyamik to "Madhyamik",
            chipHS to "HS 11–12",
            chipSkills to "Skills"
        )

        fun selectCourseFilter(selectedChip: TextView, tag: String) {
            activeCourseTagFilter = tag
            for ((chip, _) in chips) {
                if (chip == selectedChip) {
                    chip.setBackgroundResource(R.drawable.bg_pill_selected)
                    chip.setTextColor(ContextCompat.getColor(this, R.color.white))
                } else {
                    chip.setBackgroundResource(R.drawable.bg_pill_unselected)
                    chip.setTextColor(ContextCompat.getColor(this, R.color.text_primary))
                }
            }
            applyExamFilter()
        }

        for ((chip, tag) in chips) {
            chip.setOnClickListener {
                selectCourseFilter(chip, tag)
            }
        }
    }

    private fun applyExamFilter() {
        val enrolledId = progressManager.getEnrolledExamId()
        val allExams = QuestionRepository.examCategories

        val filtered = when {
            activeCourseTagFilter != "ALL" -> {
                tvExamCategoriesHeader.text = "Exam Categories • $activeCourseTagFilter"
                allExams.filter { it.courseTag == activeCourseTagFilter }
            }
            enrolledId != null -> {
                val enrolledExam = QuestionRepository.getExamById(enrolledId)
                tvExamCategoriesHeader.text = "My Enrolled Exam (${enrolledExam?.name ?: ""})"
                val primary = allExams.filter { it.id == enrolledId }
                val others = allExams.filter { it.id != enrolledId }
                primary + others
            }
            else -> {
                tvExamCategoriesHeader.text = getString(R.string.section_exam_categories)
                allExams
            }
        }

        homeExamAdapter.updateList(filtered, enrolledId)
        allExamsAdapter.updateList(allExams, enrolledId)
    }

    private fun setupQuickActions() {
        val cardExplore: View = findViewById(R.id.cardQuickExplore)
        val cardPractice: View = findViewById(R.id.cardQuickPractice)
        val cardPerformance: View = findViewById(R.id.cardQuickPerformance)
        val cardContinue: View = findViewById(R.id.cardQuickContinue)

        cardExplore.setOnClickListener {
            val enrolledId = progressManager.getEnrolledExamId()
            val enrolledExam = if (enrolledId != null) QuestionRepository.getExamById(enrolledId) else null
            if (enrolledExam != null) {
                openExamDrilldown(enrolledExam)
            } else {
                switchTab(BottomTab.EXAMS)
            }
        }
        cardPractice.setOnClickListener {
            switchTab(BottomTab.PRACTICE)
        }
        cardPerformance.setOnClickListener {
            switchTab(BottomTab.PERFORMANCE)
        }
        cardContinue.setOnClickListener {
            val enrolledId = progressManager.getEnrolledExamId()
            val lastId = progressManager.getLastSessionId()
            val lastMode = progressManager.getLastSessionMode()

            val activeSessions = getActiveSessionsForEnrollment(enrolledId)
            val session = if (lastId != null) {
                activeSessions.find { it.id == lastId } ?: QuestionRepository.getSessionById(lastId)
            } else {
                null
            } ?: activeSessions.firstOrNull() ?: QuestionRepository.getAllSessions().first()

            val mode = runCatching { PracticeMode.valueOf(lastMode) }
                .getOrDefault(PracticeMode.SMART_PRACTICE)
            startPracticeSession(session, mode)
        }
    }

    private fun getActiveSessionsForEnrollment(enrolledId: String?): List<PracticeSession> {
        return if (!enrolledId.isNullOrBlank()) {
            QuestionRepository.getSessionsForExam(enrolledId)
                .ifEmpty { QuestionRepository.getAllSessions() }
        } else {
            QuestionRepository.getAllSessions()
        }
    }

    private fun setupRecyclerViews() {
        val enrolledId = progressManager.getEnrolledExamId()

        homeExamAdapter = ExamAdapter(
            exams = QuestionRepository.examCategories,
            enrolledExamId = enrolledId,
            onExamClick = { exam -> openExamDrilldown(exam) },
            onEnrollClick = { exam -> toggleExamEnrollment(exam) }
        )
        rvHomeExams.layoutManager = GridLayoutManager(this, 2)
        rvHomeExams.setHasFixedSize(false)
        rvHomeExams.itemAnimator = null
        rvHomeExams.adapter = homeExamAdapter

        allExamsAdapter = ExamAdapter(
            exams = QuestionRepository.examCategories,
            enrolledExamId = enrolledId,
            onExamClick = { exam -> openExamDrilldown(exam) },
            onEnrollClick = { exam -> toggleExamEnrollment(exam) }
        )
        rvAllExamsTab.layoutManager = GridLayoutManager(this, 2)
        rvAllExamsTab.setHasFixedSize(true)
        rvAllExamsTab.itemAnimator = null
        rvAllExamsTab.adapter = allExamsAdapter

        val initialSessions = getActiveSessionsForEnrollment(enrolledId)
        homeSessionAdapter = SessionAdapter(initialSessions.take(16), progressManager) { session ->
            startPracticeSession(session, PracticeMode.SMART_PRACTICE)
        }
        rvHomeLatestSessions.layoutManager = LinearLayoutManager(this)
        rvHomeLatestSessions.itemAnimator = null
        rvHomeLatestSessions.adapter = homeSessionAdapter

        // Clicking any session in Practice Studio launches it in the currently active Practice Mode!
        allPracticeSessionAdapter = SessionAdapter(initialSessions.take(36), progressManager) { session ->
            launchStudioSession(session)
        }
        rvAllPracticeSessions.layoutManager = LinearLayoutManager(this)
        rvAllPracticeSessions.itemAnimator = null
        rvAllPracticeSessions.adapter = allPracticeSessionAdapter
    }

    /**
     * Modern In-App Practice Studio (Replaces all old popup AlertDialogs on Practice modes):
     * - Selecting any of the 4 Mode cards highlights that mode in-app and updates the Studio Configurator.
     * - Interactive Exam Pills, Subject Pills, Difficulty Pills, and Random Question Count Pills filter
     *   the sessions live in the UI.
     * - Clicking "Start Now ▶" or any filtered session card below launches immediately with the chosen mode.
     */
    private fun setupPracticeTabModes() {
        val cardPerfRetryMistakes: View = findViewById(R.id.cardPerfRetryMistakes)

        cardModeSmart.setOnClickListener {
            selectStudioMode(PracticeMode.SMART_PRACTICE)
        }
        cardModeMock.setOnClickListener {
            selectStudioMode(PracticeMode.MOCK_TEST)
        }
        cardModeRandom.setOnClickListener {
            selectStudioMode(PracticeMode.RANDOM_PRACTICE)
        }
        cardModeRevision.setOnClickListener {
            selectStudioMode(PracticeMode.REVISION_PRACTICE)
        }

        // Difficulty Pills
        val diffPills = listOf(
            pillDiffAll to "ALL",
            pillDiffEasy to "Easy",
            pillDiffMedium to "Medium",
            pillDiffHard to "Hard"
        )
        for ((pill, diffValue) in diffPills) {
            pill.setOnClickListener {
                studioSelectedDifficulty = diffValue
                updateDifficultyPillsUI()
                refreshPracticeStudioUI()
            }
        }

        // Random Question Count Pills
        val countPills = listOf(
            pillCount5 to 5,
            pillCount10 to 10,
            pillCount15 to 15,
            pillCount20 to 20
        )
        for ((pill, countValue) in countPills) {
            pill.setOnClickListener {
                studioRandomCount = countValue
                updateRandomCountPillsUI()
                refreshPracticeStudioUI()
            }
        }

        // Start Now button launches the active mode with current exam/subject/difficulty/count filters
        btnPracticeStudioLaunchNow.setOnClickListener {
            val targetSession = studioFilteredSessions.firstOrNull()
                ?: getActiveSessionsForEnrollment(progressManager.getEnrolledExamId()).first()
            launchStudioSession(targetSession)
        }

        cardPerfRetryMistakes.setOnClickListener {
            val enrolledId = progressManager.getEnrolledExamId()
            val firstSession = getActiveSessionsForEnrollment(enrolledId).first()
            val intent = Intent(this, PracticeActivity::class.java).apply {
                putExtra(PracticeActivity.EXTRA_SESSION_ID, firstSession.id)
                putExtra(PracticeActivity.EXTRA_EXAM_ID, enrolledId ?: "")
                putExtra(PracticeActivity.EXTRA_PRACTICE_MODE, PracticeMode.REVISION_PRACTICE.name)
            }
            startActivity(intent)
        }

        buildPracticeExamPills()
        buildPracticeSubjectPills()
        updateDifficultyPillsUI()
        updateRandomCountPillsUI()
        selectStudioMode(PracticeMode.SMART_PRACTICE)
    }

    private fun selectStudioMode(mode: PracticeMode) {
        studioSelectedMode = mode

        val modeCards = listOf(
            Triple(cardModeSmart, tvBadgeModeSmart, PracticeMode.SMART_PRACTICE),
            Triple(cardModeMock, tvBadgeModeMock, PracticeMode.MOCK_TEST),
            Triple(cardModeRandom, tvBadgeModeRandom, PracticeMode.RANDOM_PRACTICE),
            Triple(cardModeRevision, tvBadgeModeRevision, PracticeMode.REVISION_PRACTICE)
        )

        for ((card, badge, cardMode) in modeCards) {
            val isActive = cardMode == mode
            if (isActive) {
                card.setBackgroundResource(R.drawable.bg_option_selected)
                badge.text = "✓ Active"
                badge.setBackgroundResource(R.drawable.bg_btn_blue)
                badge.setTextColor(ContextCompat.getColor(this, R.color.white))
            } else {
                card.setBackgroundResource(R.drawable.bg_card_primary)
                badge.text = "Select"
                badge.setBackgroundResource(R.drawable.bg_card_secondary)
                badge.setTextColor(ContextCompat.getColor(this, R.color.text_primary))
            }
        }

        layoutRandomCountSelector.visibility =
            if (mode == PracticeMode.RANDOM_PRACTICE) View.VISIBLE else View.GONE

        refreshPracticeStudioUI()
    }

    private fun buildPracticeExamPills() {
        containerPracticeExamPills.removeAllViews()
        val dp = resources.displayMetrics.density
        val exams = QuestionRepository.examCategories

        val allOptions = mutableListOf("ALL" to "All Exams")
        for (ex in exams) {
            allOptions.add(ex.id to ex.name)
        }

        for ((examId, examLabel) in allOptions) {
            val isSelected = studioSelectedExamId == examId
            val pill = TextView(this).apply {
                text = examLabel
                textSize = 12f
                setTypeface(typeface, android.graphics.Typeface.BOLD)
                setPadding(
                    (14 * dp).toInt(),
                    (8 * dp).toInt(),
                    (14 * dp).toInt(),
                    (8 * dp).toInt()
                )
                setBackgroundResource(if (isSelected) R.drawable.bg_pill_selected else R.drawable.bg_pill_unselected)
                setTextColor(
                    ContextCompat.getColor(
                        this@MainActivity,
                        if (isSelected) R.color.white else R.color.text_primary
                    )
                )
                val params = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                )
                params.marginEnd = (8 * dp).toInt()
                layoutParams = params
                setOnClickListener {
                    studioSelectedExamId = examId
                    studioSelectedSubjectId = "ALL"
                    buildPracticeExamPills()
                    buildPracticeSubjectPills()
                    refreshPracticeStudioUI()
                }
            }
            containerPracticeExamPills.addView(pill)
        }
    }

    private fun buildPracticeSubjectPills() {
        containerPracticeSubjectPills.removeAllViews()
        val dp = resources.displayMetrics.density

        val subjects = if (studioSelectedExamId != "ALL") {
            QuestionRepository.getExamById(studioSelectedExamId)?.subjects ?: emptyList()
        } else {
            QuestionRepository.examCategories.flatMap { it.subjects }
        }

        val options = mutableListOf("ALL" to "All Subjects (${subjects.size})")
        for (sub in subjects) {
            val shortName = sub.name.substringBefore("—").substringBefore("(").trim()
            options.add(sub.id to shortName)
        }

        for ((subId, subLabel) in options) {
            val isSelected = studioSelectedSubjectId == subId
            val pill = TextView(this).apply {
                text = subLabel
                textSize = 12f
                setTypeface(typeface, android.graphics.Typeface.BOLD)
                setPadding(
                    (14 * dp).toInt(),
                    (7 * dp).toInt(),
                    (14 * dp).toInt(),
                    (7 * dp).toInt()
                )
                setBackgroundResource(if (isSelected) R.drawable.bg_pill_selected else R.drawable.bg_pill_unselected)
                setTextColor(
                    ContextCompat.getColor(
                        this@MainActivity,
                        if (isSelected) R.color.white else R.color.text_primary
                    )
                )
                val params = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                )
                params.marginEnd = (8 * dp).toInt()
                layoutParams = params
                setOnClickListener {
                    studioSelectedSubjectId = subId
                    buildPracticeSubjectPills()
                    refreshPracticeStudioUI()
                }
            }
            containerPracticeSubjectPills.addView(pill)
        }
    }

    private fun updateDifficultyPillsUI() {
        val diffPills = listOf(
            pillDiffAll to "ALL",
            pillDiffEasy to "Easy",
            pillDiffMedium to "Medium",
            pillDiffHard to "Hard"
        )
        for ((pill, diffVal) in diffPills) {
            val isSelected = studioSelectedDifficulty == diffVal
            pill.setBackgroundResource(if (isSelected) R.drawable.bg_pill_selected else R.drawable.bg_pill_unselected)
            pill.setTextColor(
                ContextCompat.getColor(
                    this,
                    if (isSelected) R.color.white else R.color.text_primary
                )
            )
        }
    }

    private fun updateRandomCountPillsUI() {
        val countPills = listOf(
            pillCount5 to 5,
            pillCount10 to 10,
            pillCount15 to 15,
            pillCount20 to 20
        )
        for ((pill, countVal) in countPills) {
            val isSelected = studioRandomCount == countVal
            pill.setBackgroundResource(if (isSelected) R.drawable.bg_pill_selected else R.drawable.bg_pill_unselected)
            pill.setTextColor(
                ContextCompat.getColor(
                    this,
                    if (isSelected) R.color.white else R.color.text_primary
                )
            )
        }
    }

    private fun refreshPracticeStudioUI() {
        val allSessions = QuestionRepository.getAllSessions()

        val filtered = allSessions.filter { session ->
            val examMatch = studioSelectedExamId == "ALL" || session.examId == studioSelectedExamId
            val subjectMatch = studioSelectedSubjectId == "ALL" || session.subjectId == studioSelectedSubjectId
            val diffMatch = studioSelectedDifficulty == "ALL" ||
                session.difficulty.equals(studioSelectedDifficulty, ignoreCase = true)
            examMatch && subjectMatch && diffMatch
        }.ifEmpty {
            // Fallback to exam-level sessions if difficulty filter had 0 direct hits
            allSessions.filter { session ->
                (studioSelectedExamId == "ALL" || session.examId == studioSelectedExamId) &&
                    (studioSelectedSubjectId == "ALL" || session.subjectId == studioSelectedSubjectId)
            }.ifEmpty { allSessions }
        }

        studioFilteredSessions = filtered

        val examLabel = if (studioSelectedExamId == "ALL") {
            "All Exams"
        } else {
            QuestionRepository.getExamById(studioSelectedExamId)?.name ?: "Exam"
        }

        val subjectLabel = if (studioSelectedSubjectId == "ALL") {
            "All Subjects"
        } else {
            QuestionRepository.getSubjectById(studioSelectedSubjectId)?.name
                ?.substringBefore("—")?.substringBefore("(")?.trim() ?: "Subject"
        }

        val totalMatchingQuestions = filtered.sumOf { it.questions.size }

        tvPracticeStudioModeLabel.text = "ACTIVE MODE: ${studioSelectedMode.displayName.uppercase()}"

        tvPracticeStudioSummary.text = when (studioSelectedMode) {
            PracticeMode.SMART_PRACTICE ->
                "$examLabel • $subjectLabel • ${filtered.size} Sets ($totalMatchingQuestions MCQs)"
            PracticeMode.MOCK_TEST ->
                "Timed Exam Mode • $examLabel • $subjectLabel (${filtered.size} Sets • $totalMatchingQuestions MCQs)"
            PracticeMode.RANDOM_PRACTICE ->
                "$studioRandomCount Shuffled MCQs from $totalMatchingQuestions Pool • $examLabel"
            PracticeMode.REVISION_PRACTICE -> {
                val wrongCount = progressManager.getWrongQuestionIds().size
                "Revision Queue ($wrongCount Saved Mistakes) • $examLabel"
            }
        }

        btnPracticeStudioLaunchNow.text = when (studioSelectedMode) {
            PracticeMode.SMART_PRACTICE -> "Start Smart ▶"
            PracticeMode.MOCK_TEST -> "Start Mock ▶"
            PracticeMode.RANDOM_PRACTICE -> "Start $studioRandomCount Qs ▶"
            PracticeMode.REVISION_PRACTICE -> "Start Revision ▶"
        }

        tvPracticeSessionsListHeader.text =
            "Select Session to Launch in ${studioSelectedMode.displayName} (${filtered.size} Sets • $totalMatchingQuestions MCQs)"

        // Render top 36 matching sets in the nested ScrollView list for instant zero-lag scrolling
        allPracticeSessionAdapter.updateList(filtered.take(36))
    }

    private fun launchStudioSession(session: PracticeSession) {
        val targetExamId = if (studioSelectedExamId != "ALL") studioSelectedExamId else session.examId
        val targetSubjectId = if (studioSelectedSubjectId != "ALL") studioSelectedSubjectId else session.subjectId

        val intent = Intent(this, PracticeActivity::class.java).apply {
            putExtra(PracticeActivity.EXTRA_SESSION_ID, session.id)
            putExtra(PracticeActivity.EXTRA_PRACTICE_MODE, studioSelectedMode.name)
            putExtra(PracticeActivity.EXTRA_EXAM_ID, targetExamId)
            putExtra(PracticeActivity.EXTRA_SUBJECT_ID, targetSubjectId)
            putExtra(PracticeActivity.EXTRA_RANDOM_COUNT, studioRandomCount)
        }
        startActivity(intent)
    }

    private fun setupBottomNavigation() {
        navHome.setOnClickListener { switchTab(BottomTab.HOME) }
        navExams.setOnClickListener { switchTab(BottomTab.EXAMS) }
        navPractice.setOnClickListener { switchTab(BottomTab.PRACTICE) }
        navPerformance.setOnClickListener { switchTab(BottomTab.PERFORMANCE) }
    }

    private fun switchTab(tab: BottomTab) {
        currentTab = tab
        tabHome.visibility = if (tab == BottomTab.HOME) View.VISIBLE else View.GONE
        tabExams.visibility = if (tab == BottomTab.EXAMS) View.VISIBLE else View.GONE
        tabPractice.visibility = if (tab == BottomTab.PRACTICE) View.VISIBLE else View.GONE
        tabPerformance.visibility = if (tab == BottomTab.PERFORMANCE) View.VISIBLE else View.GONE

        val activeColor = ContextCompat.getColor(this, R.color.accent_blue)
        val inactiveColor = ContextCompat.getColor(this, R.color.text_secondary)

        fun styleNav(iv: ImageView, tv: TextView, active: Boolean) {
            iv.setColorFilter(if (active) activeColor else inactiveColor)
            tv.setTextColor(if (active) activeColor else inactiveColor)
            tv.setTypeface(null, if (active) android.graphics.Typeface.BOLD else android.graphics.Typeface.NORMAL)
        }

        styleNav(ivNavHome, tvNavHome, tab == BottomTab.HOME)
        styleNav(ivNavExams, tvNavExams, tab == BottomTab.EXAMS)
        styleNav(ivNavPractice, tvNavPractice, tab == BottomTab.PRACTICE)
        styleNav(ivNavPerformance, tvNavPerformance, tab == BottomTab.PERFORMANCE)

        refreshDashboardAndStats()
    }

    private fun openExamDrilldown(exam: ExamCategory) {
        val intent = Intent(this, ExamActivity::class.java).apply {
            putExtra(ExamActivity.EXTRA_EXAM_ID, exam.id)
        }
        startActivity(intent)
    }

    private fun startPracticeSession(session: PracticeSession, mode: PracticeMode) {
        val intent = Intent(this, PracticeActivity::class.java).apply {
            putExtra(PracticeActivity.EXTRA_SESSION_ID, session.id)
            putExtra(PracticeActivity.EXTRA_PRACTICE_MODE, mode.name)
            putExtra(PracticeActivity.EXTRA_EXAM_ID, session.examId)
            putExtra(PracticeActivity.EXTRA_SUBJECT_ID, session.subjectId)
        }
        startActivity(intent)
    }

    private fun refreshDashboardAndStats() {
        val enrolledId = progressManager.getEnrolledExamId()
        val enrolledExam = if (enrolledId != null) QuestionRepository.getExamById(enrolledId) else null

        val sessionsAttempted = progressManager.getTotalSessionsAttempted()
        val questionsAttempted = progressManager.getTotalQuestionsAttempted()
        val correctCount = progressManager.getTotalCorrectAnswers()
        val incorrectCount = progressManager.getTotalIncorrectAnswers()
        val overallAcc = progressManager.getOverallAccuracy()
        val bestAcc = progressManager.getBestAccuracy()
        val bestScore = progressManager.getBestScore()
        val lastSessionTitle = progressManager.getLastSessionTitle()
        val wrongIdsCount = progressManager.getWrongQuestionIds().size

        // Update Enrolled Exam Banner
        if (enrolledExam != null) {
            tvEnrolledExamName.text = "${enrolledExam.name} (${enrolledExam.badge})"
            tvEnrolledExamSub.text =
                "Focused Mode: Showing all ${enrolledExam.totalSubjects} subjects & ${enrolledExam.totalQuestions} questions for ${enrolledExam.name}"
            btnChangeEnrollment.text = "Change Exam"
            ExamLogoLoader.loadExamLogoWithFallbacks(
                imageView = ivEnrolledExamLogo,
                examId = enrolledExam.id,
                logoUrls = enrolledExam.logoUrls,
                fallbackDrawableRes = R.drawable.ic_book
            )
        } else {
            tvEnrolledExamName.text = "No Single Exam Locked (All Exams)"
            tvEnrolledExamSub.text = "Tap 'Enroll' to set your target exam and filter all practice sets"
            btnChangeEnrollment.text = "Enroll Now"
            ivEnrolledExamLogo.setImageResource(R.drawable.ic_book)
        }

        // Update Home Hero Card
        circularHomeAccuracy.setProgress(overallAcc)
        tvHeroStatusTitle.text = if (enrolledExam != null) {
            "${enrolledExam.name} Prep • Accuracy: $overallAcc%"
        } else if (sessionsAttempted > 0) {
            "Overall Accuracy: $overallAcc% • Keep Going!"
        } else {
            "Ready for Today's Practice?"
        }
        tvHeroStatusSubtitle.text =
            "$sessionsAttempted Sessions Attempted • $questionsAttempted Questions Solved"

        val activeSessions = getActiveSessionsForEnrollment(enrolledId)
        tvQuickContinueSub.text = lastSessionTitle ?: activeSessions.firstOrNull()?.title ?: "Start Set 01"

        applyExamFilter()

        // Reorder Latest Sessions filtered by enrollment if enrolled (capped at 16 for instant Home ScrollView layout)
        val lastId = progressManager.getLastSessionId()
        val sortedSessions = if (lastId != null) {
            val recent = activeSessions.filter { it.id == lastId }
            val others = activeSessions.filter { it.id != lastId }
            recent + others
        } else {
            activeSessions
        }
        homeSessionAdapter.updateList(sortedSessions.take(16))

        // Update Practice Tab Revision subtitle & Practice Studio filters
        tvRevisionWrongCount.text = if (wrongIdsCount > 0) {
            "$wrongIdsCount previously wrong questions saved for immediate revision"
        } else {
            "Prioritizes questions previously answered incorrectly"
        }
        buildPracticeExamPills()
        buildPracticeSubjectPills()
        refreshPracticeStudioUI()

        // Only rebuild Performance Tab views when Performance Tab is visible to avoid unnecessary UI work
        if (currentTab == BottomTab.PERFORMANCE) {
            circularPerfOverall.setProgress(overallAcc)
            tvPerfSessionsCount.text = "Sessions Attempted: $sessionsAttempted"
            tvPerfBestScore.text = "Best Score: $bestScore pts • Best Accuracy: $bestAcc%"
            tvPerfLastSession.text = "Last Session: ${lastSessionTitle ?: "None attempted yet"}"
            tvPerfTotalQuestions.text = questionsAttempted.toString()
            tvPerfCorrectCount.text = correctCount.toString()
            tvPerfIncorrectCount.text = incorrectCount.toString()
            tvPerfMistakeTitle.text = "Wrong-Answer History: $wrongIdsCount Questions"

            populateSubjectBreakdown(enrolledExam)
        }
    }

    private fun populateSubjectBreakdown(enrolledExam: ExamCategory?) {
        containerSubjectBreakdown.removeAllViews()
        val dp = resources.displayMetrics.density

        val targetExams = if (enrolledExam != null) {
            listOf(enrolledExam)
        } else {
            QuestionRepository.examCategories
        }

        val allSubjects = targetExams.flatMap { exam ->
            exam.subjects.map { exam.name to it }
        }

        for ((examName, subject) in allSubjects) {
            val stat = progressManager.getSubjectStat(subject.id, subject.name)

            val card = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setBackgroundResource(R.drawable.bg_card_primary)
                val pad = (14 * dp).toInt()
                setPadding(pad, pad, pad, pad)
                val params = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                )
                params.bottomMargin = (8 * dp).toInt()
                layoutParams = params
                isClickable = true
                isFocusable = true
                setOnClickListener {
                    val intent = Intent(this@MainActivity, ExamActivity::class.java).apply {
                        putExtra(ExamActivity.EXTRA_EXAM_ID, subject.examId)
                        putExtra(ExamActivity.EXTRA_SUBJECT_ID, subject.id)
                    }
                    startActivity(intent)
                }
            }

            val tvHeader = TextView(this).apply {
                text = "$examName • ${subject.name}"
                setTextColor(ContextCompat.getColor(this@MainActivity, R.color.text_primary))
                textSize = 14f
                setTypeface(typeface, android.graphics.Typeface.BOLD)
            }
            card.addView(tvHeader)

            val tvSubStats = TextView(this).apply {
                text = if (stat.attempted > 0) {
                    "Attempted: ${stat.attempted} Qs  •  Correct: ${stat.correct}  •  Accuracy: ${stat.accuracyPercent}%"
                } else {
                    "${subject.chapters.size} Chapters • ${subject.totalQuestions} available MCQs"
                }
                setTextColor(
                    ContextCompat.getColor(
                        this@MainActivity,
                        if (stat.attempted > 0) R.color.correct_green else R.color.text_secondary
                    )
                )
                textSize = 12f
                setPadding(0, (4 * dp).toInt(), 0, 0)
            }
            card.addView(tvSubStats)

            containerSubjectBreakdown.addView(card)
        }
    }
}
