package com.example

import com.example.questions.MegaQuestionBank50K
import com.example.questions.QuestionRepository
import org.junit.Assert.*
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun verify50KQuestionsAndNonPatternedRandomOptions() {
        val exams = QuestionRepository.examCategories
        assertEquals(16, exams.size)

        val totalQuestions = QuestionRepository.getTotalQuestionsCount()
        assertTrue(
            "Expected at least 100,300 total questions, found $totalQuestions",
            totalQuestions >= 100_300
        )

        val totalChapters = exams.sumOf { ex -> ex.subjects.sumOf { it.chapters.size } }
        val expectedMinPerChapter = 100_000 / totalChapters

        val optionCounts = IntArray(4)
        var totalInspected = 0

        for (exam in exams) {
            assertTrue("Exam ${exam.name} must have subjects", exam.subjects.isNotEmpty())
            for (subject in exam.subjects) {
                assertTrue("Subject ${subject.name} must have chapters", subject.chapters.isNotEmpty())
                for (chapter in subject.chapters) {
                    assertTrue(
                        "Chapter ${chapter.name} should have multiple sets (found ${chapter.sessions.size})",
                        chapter.sessions.size >= 9
                    )
                    val chapterQuestionCount = chapter.sessions.sumOf { it.questions.size }
                    assertTrue(
                        "Chapter ${chapter.name} should have $expectedMinPerChapter+ questions (found $chapterQuestionCount)",
                        chapterQuestionCount >= expectedMinPerChapter
                    )
                    // Inspect sample questions from each session in the chapter
                    for (session in chapter.sessions) {
                        assertFalse(
                            "Session title '${session.title}' should not have parentheses",
                            session.title.contains("(") || session.title.contains(")")
                        )
                        for (qIndex in 0 until minOf(10, session.questions.size)) {
                            val q = session.questions[qIndex]
                            assertFalse(
                                "Question text '${q.text}' must not have Q1. prefix or [subtopic] bracket prefix",
                                q.text.startsWith("Q1.") || q.text.startsWith("[")
                            )
                            assertFalse(
                                "Question text '${q.text}' must not contain unwanted parenthetical hints",
                                q.text.contains("(Turbulent Sphere)") ||
                                    q.text.contains("(Cube)") ||
                                    q.text.contains("(Mean)") ||
                                    q.text.contains("(2, 3, 5, 7, 11)") ||
                                    q.text.contains("(each letter shifted")
                            )
                            assertEquals(4, q.options.size)
                            assertTrue(q.answerIndex in 0..3)
                            optionCounts[q.answerIndex]++
                            totalInspected++
                        }
                    }
                }
            }
        }

        // Verify each of A, B, C, D gets between 20% and 30% of correct answers (no Option-A bias)
        for (optIdx in 0..3) {
            val ratio = optionCounts[optIdx].toDouble() / totalInspected.toDouble()
            assertTrue(
                "Option ${'A' + optIdx} ratio $ratio should be balanced (~0.25)",
                ratio in 0.20..0.30
            )
        }

        // Verify direct ID lookup for generated questions across the 50,000 range
        val firstGen = QuestionRepository.getQuestionById(MegaQuestionBank50K.START_QUESTION_ID)
        val midGen = QuestionRepository.getQuestionById(MegaQuestionBank50K.START_QUESTION_ID + 25_000)
        val lastGen = QuestionRepository.getQuestionById(MegaQuestionBank50K.END_QUESTION_ID)
        assertNotNull(firstGen)
        assertNotNull(midGen)
        assertNotNull(lastGen)
    }
}
