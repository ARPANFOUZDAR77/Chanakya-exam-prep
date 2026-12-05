package com.example.data

data class Chapter(
    val id: String,
    val name: String,
    val subjectId: String,
    val description: String,
    val sessions: List<PracticeSession>
)
