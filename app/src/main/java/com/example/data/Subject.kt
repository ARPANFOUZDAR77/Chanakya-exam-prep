package com.example.data

data class Subject(
    val id: String,
    val name: String,
    val examId: String,
    val subtitle: String,
    val chapters: List<Chapter>
) {
    val totalSessions: Int
        get() = chapters.sumOf { it.sessions.size }

    val totalQuestions: Int
        get() = chapters.sumOf { ch -> ch.sessions.sumOf { it.questions.size } }
}
