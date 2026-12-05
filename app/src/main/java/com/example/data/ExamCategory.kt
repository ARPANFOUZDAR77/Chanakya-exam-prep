package com.example.data

data class ExamCategory(
    val id: String,
    val name: String,
    val badge: String,
    val subtitle: String,
    val courseTag: String,
    val logoUrls: List<String>,
    val subjects: List<Subject>
) {
    val totalSubjects: Int = subjects.size
    val totalSessions: Int = subjects.sumOf { it.totalSessions }
    val totalQuestions: Int = subjects.sumOf { it.totalQuestions }
}
