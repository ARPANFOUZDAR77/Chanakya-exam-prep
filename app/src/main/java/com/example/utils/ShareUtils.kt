package com.example.utils

import android.content.Context
import android.content.Intent

object ShareUtils {

    fun sharePracticeResult(
        context: Context,
        sessionTitle: String,
        examName: String,
        result: SessionResult
    ) {
        val shareText = buildString {
            appendLine("📚 Chanakya Exam Preparation - Practice Result")
            appendLine("━━━━━━━━━━━━━━━━━━━━")
            appendLine("🎯 Exam: $examName")
            appendLine("📝 Session: $sessionTitle")
            appendLine("✅ Accuracy: ${result.accuracyPercent}% (${result.performanceMessage})")
            appendLine("✔️ Correct: ${result.correctCount} | ❌ Incorrect: ${result.incorrectCount} | ⚪ Unanswered: ${result.unansweredCount}")
            appendLine("⏱️ Time Taken: ${ScoreCalculator.formatDuration(result.timeTakenSeconds)}")
            appendLine("🏆 Total Score: ${result.totalScore} pts")
            appendLine("Practiced 100% offline with Chanakya!")
            append("✨ Created by Arpan Fouzdar")
        }

        val sendIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, "Chanakya Practice Result - $sessionTitle")
            putExtra(Intent.EXTRA_TEXT, shareText)
        }
        val chooser = Intent.createChooser(sendIntent, "Share Practice Result")
        context.startActivity(chooser)
    }
}
