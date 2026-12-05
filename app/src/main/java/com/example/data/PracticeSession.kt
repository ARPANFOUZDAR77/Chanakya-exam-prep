package com.example.data

enum class PracticeMode(val displayName: String, val subtitle: String) {
    SMART_PRACTICE("Smart Practice", "Immediate answer check, explanation & live score"),
    MOCK_TEST("Mock Test", "Timed test without instant hints; results at end"),
    RANDOM_PRACTICE("Random Practice", "Shuffled non-repeating questions with custom count"),
    REVISION_PRACTICE("Revision Practice", "Focuses on previously wrong answers & weak areas")
}

data class PracticeSession(
    val id: String,
    val title: String,
    val examId: String,
    val examName: String,
    val subjectId: String,
    val subjectName: String,
    val chapterId: String,
    val chapterName: String,
    val difficulty: String = "Medium",
    val durationMinutes: Int = 15,
    val questions: List<Question>
)
