package com.example.questions

import com.example.data.Chapter
import com.example.data.ExamCategory
import com.example.data.PracticeSession
import com.example.data.Question
import com.example.data.Subject
import com.example.utils.ChanakyaCipherCodec

object QuestionRepository {

    private var rawExamCategories: List<ExamCategory>? = listOf(
        ExamCategory(
            id = "madhyamik",
            name = "Madhyamik",
            badge = "WBBSE Class 10",
            subtitle = "Bengali (সাহিত্য সঞ্চয়ন, কোনি ও ব্যাকরণ), English (Bliss & Grammar), Physical Science (Physics & Chemistry), Life Science, Mathematics, History & Geography",
            courseTag = "Madhyamik",
            logoUrls = listOf(
                "https://upload.wikimedia.org/wikipedia/en/d/d9/West_Bengal_Board_of_Secondary_Education_Logo.png",
                "https://wbbse.wb.gov.in/Web/Images/logo.png",
                "https://upload.wikimedia.org/wikipedia/commons/thumb/d/d5/Emblem_of_West_Bengal.svg/200px-Emblem_of_West_Bengal.svg.png"
            ),
            subjects = listOf(
                MadhyamikBengali.subject,
                MadhyamikEnglish.subject,
                MadhyamikPhysics.subject,
                MadhyamikChemistry.subject,
                MadhyamikLifeScience.subject,
                MadhyamikMathematics.subject,
                MadhyamikHistory.subject,
                MadhyamikGeography.subject
            )
        ),
        ExamCategory(
            id = "hs",
            name = "Higher Secondary (Class 11–12)",
            badge = "WBCHSE / CBSE",
            subtitle = "Bengali, English, Physics, Chemistry, Mathematics, Biology, Computer Science & Arts/Commerce Full Syllabus",
            courseTag = "HS 11–12",
            logoUrls = listOf(
                "https://upload.wikimedia.org/wikipedia/en/b/b7/West_Bengal_Council_of_Higher_Secondary_Education_Logo.png",
                "https://wbchse.wb.gov.in/wp-content/uploads/2022/01/wbchse-logo.png",
                "https://upload.wikimedia.org/wikipedia/en/thumb/9/95/CBSE_new_logo.svg/200px-CBSE_new_logo.svg.png"
            ),
            subjects = ExpandedExamSubjects.hsExtraSubjects.take(2) +
                AllExamsRepository.hsSubjects +
                ExpandedExamSubjects.hsExtraSubjects.drop(2)
        ),
        ExamCategory(
            id = "jee_main",
            name = "JEE Main",
            badge = "Engineering & Arch UG",
            subtitle = "NTA JEE Main Paper 1 (Physics, Chemistry, Mathematics) & Paper 2 (B.Arch & B.Planning Aptitude)",
            courseTag = "Exam Preparation",
            logoUrls = listOf(
                "https://upload.wikimedia.org/wikipedia/en/b/b0/National_Testing_Agency_logo.png",
                "https://upload.wikimedia.org/wikipedia/commons/4/4d/NTA_JEE_Main_official_website_2025.png",
                "https://jeemain.nta.nic.in/wp-content/uploads/2024/01/nta-logo.png"
            ),
            subjects = AllExamsRepository.jeeMainSubjects + ExpandedExamSubjects.jeeMainExtraSubjects
        ),
        ExamCategory(
            id = "jee_adv",
            name = "JEE Advanced",
            badge = "IIT Entrance",
            subtitle = "Paper 1 & 2 Physics, Chemistry, Mathematics + Experimental Lab Skills & AAT (Architecture Aptitude)",
            courseTag = "Exam Preparation",
            logoUrls = listOf(
                "https://upload.wikimedia.org/wikipedia/en/thumb/1/1c/IIT_Kharagpur_Logo.svg/200px-IIT_Kharagpur_Logo.svg.png",
                "https://upload.wikimedia.org/wikipedia/en/thumb/6/69/IIT_Madras_Logo.svg/200px-IIT_Madras_Logo.svg.png",
                "https://upload.wikimedia.org/wikipedia/en/thumb/1/1d/Indian_Institute_of_Technology_Bombay_Logo.svg/200px-Indian_Institute_of_Technology_Bombay_Logo.svg.png"
            ),
            subjects = AllExamsRepository.jeeAdvSubjects + ExpandedExamSubjects.jeeAdvExtraSubjects
        ),
        ExamCategory(
            id = "wbjee",
            name = "WBJEE",
            badge = "West Bengal JEE",
            subtitle = "Paper-I Mathematics (100 Marks) & Paper-II Physics & Chemistry (100 Marks) Complete Units",
            courseTag = "Exam Preparation",
            logoUrls = listOf(
                "https://upload.wikimedia.org/wikipedia/commons/thumb/d/d5/Emblem_of_West_Bengal.svg/200px-Emblem_of_West_Bengal.svg.png",
                "https://upload.wikimedia.org/wikipedia/en/b/b7/West_Bengal_Council_of_Higher_Secondary_Education_Logo.png",
                "https://upload.wikimedia.org/wikipedia/en/d/d9/West_Bengal_Board_of_Secondary_Education_Logo.png"
            ),
            subjects = listOf(
                WBJEEMathematics.subject,
                WBJEEPhysics.subject,
                WBJEEChemistry.subject
            )
        ),
        ExamCategory(
            id = "neet",
            name = "NEET",
            badge = "Medical UG",
            subtitle = "Complete NCERT Biology (10 Units), Dedicated Botany, Dedicated Zoology, NEET Physics & NEET Chemistry",
            courseTag = "Exam Preparation",
            logoUrls = listOf(
                "https://upload.wikimedia.org/wikipedia/en/b/b0/National_Testing_Agency_logo.png",
                "https://upload.wikimedia.org/wikipedia/commons/7/79/NTA_NEET_Official_Website_2025.png",
                "https://upload.wikimedia.org/wikipedia/en/thumb/8/85/All_India_Institute_of_Medical_Sciences%2C_New_Delhi_logo.svg/200px-All_India_Institute_of_Medical_Sciences%2C_New_Delhi_logo.svg.png"
            ),
            subjects = AllExamsRepository.neetSubjects + ExpandedExamSubjects.neetExtraSubjects
        ),
        ExamCategory(
            id = "bitsat",
            name = "BITSAT",
            badge = "BITS Pilani",
            subtitle = "All 5 Official Sections: Physics, Chemistry, Mathematics, English Proficiency & Logical Reasoning",
            courseTag = "Exam Preparation",
            logoUrls = listOf(
                "https://upload.wikimedia.org/wikipedia/en/thumb/d/d3/BITS_Pilani-Logo.svg/250px-BITS_Pilani-Logo.svg.png",
                "https://upload.wikimedia.org/wikipedia/en/thumb/d/d3/BITS_Pilani-Logo.svg/180px-BITS_Pilani-Logo.svg.png",
                "https://www.bitsadmission.com/images/bitslogo.png"
            ),
            subjects = ExpandedExamSubjects.bitsatDedicatedSubjects + AllExamsRepository.bitsatSubjects
        ),
        ExamCategory(
            id = "other_exams",
            name = "Other Exams",
            badge = "WBPSC / SSC / Skills",
            subtitle = "Computer & Coding Skills, Quantitative Aptitude, Logical Reasoning, General Knowledge/Polity & English/Bengali Proficiency",
            courseTag = "Skills",
            logoUrls = listOf(
                "https://upload.wikimedia.org/wikipedia/commons/thumb/5/55/Emblem_of_India.svg/200px-Emblem_of_India.svg.png",
                "https://upload.wikimedia.org/wikipedia/en/b/b0/National_Testing_Agency_logo.png"
            ),
            subjects = AllExamsRepository.otherExamsSubjects + ExpandedExamSubjects.otherExamsExtraSubjects
        )
    ) + AdditionalExamCategories.categories

    // Encrypted in-memory vault holding Enigma-shielded handcrafted question payloads
    private val encryptedQuestionTextVault = mutableMapOf<Int, ByteArray>()
    private val handcraftedQuestionMap = mutableMapOf<Int, Question>()
    private val handcraftedQuestionExamMap = mutableMapOf<Int, String>()

    /**
     * All handcrafted questions and all 50,000 new topic/subtopic questions have their options
     * randomized once using a non-patterned 64-bit SplitMix64 24-permutation mix, and have any
     * unwanted parenthetical ( ) text and prefixes removed.
     */
    val examCategories: List<ExamCategory> by lazy {
        val source = rawExamCategories ?: emptyList()
        val randomizedBase = source.map { exam ->
            exam.copy(
                subjects = exam.subjects.map { subject ->
                    subject.copy(
                        chapters = subject.chapters.map { chapter ->
                            chapter.copy(
                                sessions = chapter.sessions.map { session ->
                                    session.copy(
                                        title = session.title.replace(Regex("\\s*\\([^)]*\\)"), "").trim(),
                                        subjectName = session.subjectName.replace(Regex("\\s*\\([^)]*\\)"), "").trim(),
                                        chapterName = session.chapterName.replace(Regex("\\s*\\([^)]*\\)"), "").trim(),
                                        questions = session.questions.map { rawQ ->
                                            val q = sanitizeQuestion(rawQ)
                                            val hashSeed = mixSeed(q.id, q.text.hashCode())
                                            val randomized = q.withRandomizedOptions(hashSeed)
                                            encryptedQuestionTextVault[randomized.id] =
                                                ChanakyaCipherCodec.shieldQuestionTextInMemory(
                                                    randomized.text,
                                                    randomized.id
                                                )
                                            handcraftedQuestionMap[randomized.id] = randomized
                                            handcraftedQuestionExamMap[randomized.id] = exam.id
                                            randomized
                                        }
                                    )
                                }
                            )
                        }
                    )
                }
            )
        }
        // Wipe initial unshuffled reference from memory
        rawExamCategories = null
        // Distribute 50,000 new questions across all exams, subjects, chapters, and subtopics
        MegaQuestionBank50K.expandExamsWith50KQuestions(randomizedBase)
    }

    /**
     * Removes unwanted prefixes ("Q1. ", "[Subtopic]") and unwanted parenthetical "(...)"
     * translations, hints, and commentary from question stems and options while preserving
     * legitimate mathematical/chemical formulas (e.g., f(x), (1 + x)^n, (α + β), (a ≠ 0)).
     */
    fun sanitizeQuestion(q: Question): Question {
        val cleanedStem = sanitizeParentheticalText(q.text, isOption = false)
        val cleanedOptions = q.options.map { opt -> sanitizeParentheticalText(opt, isOption = true) }
        return q.copy(
            text = cleanedStem,
            options = cleanedOptions
        )
    }

    fun sanitizeParentheticalText(raw: String, isOption: Boolean): String {
        var text = raw.trim()
        if (!isOption) {
            text = text.replace(Regex("^Q\\d+\\.\\s*"), "")
            text = text.replace(Regex("^\\[[^\\]]+]\\s*"), "")
        }

        val sb = StringBuilder(text.length)
        var i = 0
        while (i < text.length) {
            val ch = text[i]
            if (ch == '(') {
                val closeIdx = text.indexOf(')', i + 1)
                if (closeIdx != -1 && text.indexOf('(', i + 1).let { it == -1 || it > closeIdx }) {
                    val inner = text.substring(i + 1, closeIdx).trim()
                    val charBefore = if (i > 0) text[i - 1] else ' '
                    val charAfter = if (closeIdx + 1 < text.length) text[closeIdx + 1] else ' '

                    if (shouldKeepParentheticalMath(inner, i, charBefore, charAfter)) {
                        sb.append(text, i, closeIdx + 1)
                        i = closeIdx + 1
                        continue
                    } else {
                        // Remove preceding space if removing the parenthetical leaves extra space
                        if (sb.isNotEmpty() && sb[sb.length - 1] == ' ' &&
                            (charAfter == ' ' || charAfter == '?' || charAfter == ',' || charAfter == '.' ||
                                charAfter == ':' || charAfter == ';' || charAfter == '-' || charAfter == '।')
                        ) {
                            sb.setLength(sb.length - 1)
                        }
                        i = closeIdx + 1
                        continue
                    }
                }
            }
            sb.append(ch)
            i++
        }

        return sb.toString()
            .replace(Regex("[ \\t]{2,}"), " ")
            .replace(Regex("\\s+([?,.;।])"), "$1")
            .trim()
    }

    private fun shouldKeepParentheticalMath(
        inner: String,
        openIndex: Int,
        charBefore: Char,
        charAfter: Char
    ): Boolean {
        if (inner.isEmpty()) return false

        // 1. Keep function arguments or chemical formula groups directly attached to a token: f(x), sin(x), CO(NH₂)₂
        if (!charBefore.isWhitespace()) return true

        // 2. Keep parentheticals immediately followed by exponents, subscripts, or prime: (1 + x)¹⁰, (A · B)', (18)₁₀
        if (charAfter in "^'²³¹⁰⁴⁵⁶⁷⁸⁹₁₂₃₄₅₆₇₈₉₀ⁿ") return true

        // 3. Keep leading math surd/algebraic group at start of question: (√5 + √3)-এর
        if (openIndex == 0 && inner.any { it in "+-×÷=≠<>√" }) return true

        // 4. Keep short variable symbols defined for formulas in options: (M), (D), (α), (β), (γ), (γ_r), (αβ), (GDP_MP), (NDP_MP)
        if (inner.matches(Regex("^[A-Za-zα-ωΑ-Ω](_[A-Za-z0-9]{1,3})?$")) ||
            inner == "αβ" || inner == "GDP_MP" || inner == "NDP_MP"
        ) {
            return true
        }

        // 5. Keep genuine math equations/conditions: (a ≠ 0), (ω ≠ 1), (N - 1), (x → 0), (sin 5x), (α + β), (আসল = P)
        val hasMathOperator = inner.any { it in "=≠<>→+√∩∪" } || inner.contains(" - ")
        if (hasMathOperator && inner.length <= 24) {
            val words = Regex("[A-Za-z]{3,}").findAll(inner).map { it.value.lowercase() }.toList()
            val allowedMathWords = setOf("sin", "cos", "tan", "cot", "sec", "csc", "log", "lim", "where", "msd")
            val hasUnallowedEnglishProse = words.any { it !in allowedMathWords }
            val hasBengaliProseWithoutEquals = Regex("[\\u0980-\\u09FF]{2,}").containsMatchIn(inner) && !inner.contains("=")
            if (!hasUnallowedEnglishProse && !hasBengaliProseWithoutEquals) {
                return true
            }
        }

        return false
    }

    private fun mixSeed(id: Int, textHash: Int): Long {
        var z = (id.toLong() shl 32) xor (textHash.toLong() and 0xFFFFFFFFL) xor 0x9E3779B97F4A7C15UL.toLong()
        z = (z xor (z ushr 30)) * -0x40a7b892e31b1a47L
        z = (z xor (z ushr 27)) * -0x6b2fb644ecceee15L
        return z xor (z ushr 31)
    }

    // Pre-cached O(1) lookup maps to eliminate UI lag
    private val examMap: Map<String, ExamCategory> by lazy {
        examCategories.associateBy { it.id }
    }

    private val allSubjectsList: List<Subject> by lazy {
        examCategories.flatMap { it.subjects }
    }

    private val subjectMap: Map<String, Subject> by lazy {
        allSubjectsList.associateBy { it.id }
    }

    private val allChaptersList: List<Chapter> by lazy {
        allSubjectsList.flatMap { it.chapters }
    }

    private val chapterMap: Map<String, Chapter> by lazy {
        allChaptersList.associateBy { it.id }
    }

    private val allSessionsList: List<PracticeSession> by lazy {
        allChaptersList.flatMap { it.sessions }
    }

    private val sessionMap: Map<String, PracticeSession> by lazy {
        allSessionsList.associateBy { it.id }
    }

    fun getTotalQuestionsCount(): Int {
        // Ensure examCategories is initialized
        return examCategories.sumOf { it.totalQuestions }
    }

    fun getExamById(examId: String): ExamCategory? = examMap[examId]

    fun getSubjectById(subjectId: String): Subject? = subjectMap[subjectId]

    fun getChapterById(chapterId: String): Chapter? = chapterMap[chapterId]

    fun getAllSessions(): List<PracticeSession> = allSessionsList

    fun getSessionsForExam(examId: String): List<PracticeSession> =
        examMap[examId]?.subjects?.flatMap { it.chapters }?.flatMap { it.sessions } ?: emptyList()

    fun getSessionsForSubject(subjectId: String): List<PracticeSession> =
        subjectMap[subjectId]?.chapters?.flatMap { it.sessions } ?: emptyList()

    fun getSessionById(sessionId: String): PracticeSession? = sessionMap[sessionId]

    fun getQuestionById(questionId: Int): Question? {
        // Ensure examCategories is initialized before reading maps
        if (examCategories.isEmpty()) return null

        val handcrafted = handcraftedQuestionMap[questionId]
        if (handcrafted != null) {
            val shielded = encryptedQuestionTextVault[questionId]
            return if (shielded != null) {
                handcrafted.copy(
                    text = ChanakyaCipherCodec.unshieldQuestionTextFromMemory(shielded, questionId)
                )
            } else {
                handcrafted
            }
        }
        return MegaQuestionBank50K.getGeneratedQuestionById(questionId)
    }

    fun isQuestionInExam(questionId: Int, examId: String): Boolean {
        if (examCategories.isEmpty()) return false
        val handcraftedExam = handcraftedQuestionExamMap[questionId]
        if (handcraftedExam != null) {
            return handcraftedExam == examId
        }
        return MegaQuestionBank50K.isQuestionInExam(questionId, examId)
    }

    /**
     * Samples `count` distinct random questions in O(count) time directly from matching sessions
     * without materializing all 50,000+ questions in memory.
     */
    fun sampleRandomQuestions(
        examId: String? = null,
        subjectId: String? = null,
        count: Int = 10
    ): List<Question> {
        val candidateSessions = when {
            !subjectId.isNullOrEmpty() && subjectId != "ALL" -> getSessionsForSubject(subjectId)
            !examId.isNullOrEmpty() && examId != "ALL" -> getSessionsForExam(examId)
            else -> allSessionsList
        }.filter { it.questions.isNotEmpty() }.ifEmpty {
            allSessionsList.filter { it.questions.isNotEmpty() }
        }

        if (candidateSessions.isEmpty()) return emptyList()

        val picked = LinkedHashMap<Int, Question>(count)
        val rng = kotlin.random.Random(System.nanoTime())
        var attempts = 0
        val maxAttempts = count * 12

        while (picked.size < count && attempts < maxAttempts) {
            attempts++
            val session = candidateSessions[rng.nextInt(candidateSessions.size)]
            val qList = session.questions
            if (qList.isNotEmpty()) {
                val q = qList[rng.nextInt(qList.size)]
                picked.putIfAbsent(q.id, q)
            }
        }

        if (picked.size < count) {
            for (session in candidateSessions) {
                for (q in session.questions) {
                    picked.putIfAbsent(q.id, q)
                    if (picked.size >= count) break
                }
                if (picked.size >= count) break
            }
        }

        return picked.values.toList()
    }

    fun getQuestionsByIds(ids: Set<Int>): List<Question> =
        ids.mapNotNull { getQuestionById(it) }
}
