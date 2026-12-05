package com.example.utils

import com.example.data.Question
import kotlin.math.roundToInt

data class SessionResult(
    val totalQuestions: Int,
    val correctCount: Int,
    val incorrectCount: Int,
    val unansweredCount: Int,
    val accuracyPercent: Int,
    val totalScore: Int,
    val timeTakenSeconds: Long,
    val performanceMessage: String
)

object ScoreCalculator {

    fun evaluateSession(
        questions: List<Question>,
        selectedAnswers: Map<Int, Int>,
        timeTakenSeconds: Long
    ): SessionResult {
        var correct = 0
        var incorrect = 0
        var unanswered = 0

        for (q in questions) {
            val picked = selectedAnswers[q.id]
            if (picked == null || picked < 0) {
                unanswered++
            } else if (picked == q.answerIndex) {
                correct++
            } else {
                incorrect++
            }
        }

        val total = questions.size
        val accuracy = if (total > 0) {
            ((correct.toDouble() / total.toDouble()) * 100.0).roundToInt()
        } else {
            0
        }

        val score = correct * 4 - incorrect // Standard competitive exam style or positive score
        val positiveScore = (correct * 10).coerceAtLeast(0)

        return SessionResult(
            totalQuestions = total,
            correctCount = correct,
            incorrectCount = incorrect,
            unansweredCount = unanswered,
            accuracyPercent = accuracy,
            totalScore = positiveScore,
            timeTakenSeconds = timeTakenSeconds,
            performanceMessage = getPerformanceMessage(accuracy)
        )
    }

    fun getPerformanceMessage(accuracyPercent: Int): String {
        return when {
            accuracyPercent >= 85 -> "Excellent!"
            accuracyPercent >= 70 -> "Very Good!"
            accuracyPercent >= 50 -> "Good Practice!"
            else -> "Keep Improving!"
        }
    }

    fun formatDuration(seconds: Long): String {
        val mins = seconds / 60
        val secs = seconds % 60
        return if (mins > 0) {
            "$mins min ${secs}s"
        } else {
            "${secs}s"
        }
    }
}
