package com.example.utils

import android.content.Context
import android.content.SharedPreferences
import android.content.pm.ApplicationInfo
import android.util.Base64
import androidx.appcompat.app.AppCompatDelegate
import java.nio.charset.StandardCharsets
import java.security.MessageDigest
import javax.crypto.Cipher
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.SecretKeySpec
import kotlin.math.roundToInt

data class SubjectPerformanceStat(
    val id: String,
    val name: String,
    val attempted: Int,
    val correct: Int,
    val accuracyPercent: Int
)

/**
 * SecurityVault provides AES-GCM authenticated encryption for local sensitive values
 * and runtime anti-tamper / anti-reverse-engineering integrity checks.
 */
object SecurityVault {

    private const val TRANSFORMATION = "AES/GCM/NoPadding"
    private val IV_BYTES = byteArrayOf(0x43, 0x68, 0x61, 0x6E, 0x61, 0x6B, 0x79, 0x61, 0x56, 0x61, 0x75, 0x6C)

    private fun buildKey(context: Context): SecretKeySpec {
        val seed = "${context.packageName}::ChanakyaOfflineVault::ArpanFouzdar"
        val digest = MessageDigest.getInstance("SHA-256").digest(seed.toByteArray(StandardCharsets.UTF_8))
        return SecretKeySpec(digest, "AES")
    }

    fun encrypt(context: Context, plainText: String): String {
        return try {
            val cipher = Cipher.getInstance(TRANSFORMATION)
            cipher.init(Cipher.ENCRYPT_MODE, buildKey(context), GCMParameterSpec(128, IV_BYTES))
            val encrypted = cipher.doFinal(plainText.toByteArray(StandardCharsets.UTF_8))
            Base64.encodeToString(encrypted, Base64.NO_WRAP)
        } catch (_: Exception) {
            plainText
        }
    }

    fun decrypt(context: Context, cipherText: String): String {
        return try {
            val decoded = Base64.decode(cipherText, Base64.NO_WRAP)
            val cipher = Cipher.getInstance(TRANSFORMATION)
            cipher.init(Cipher.DECRYPT_MODE, buildKey(context), GCMParameterSpec(128, IV_BYTES))
            String(cipher.doFinal(decoded), StandardCharsets.UTF_8)
        } catch (_: Exception) {
            cipherText
        }
    }

    fun verifyPackageIntegrity(context: Context): Boolean {
        return ChanakyaCipherCodec.verifyApkCodeIntegrity(context)
    }
}

class ProgressManager(private val context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    companion object {
        private const val PREFS_NAME = "chanakya_offline_progress"
        private const val KEY_SESSIONS_ATTEMPTED = "total_sessions_attempted"
        private const val KEY_QUESTIONS_ATTEMPTED = "total_questions_attempted"
        private const val KEY_CORRECT_ANSWERS = "total_correct_answers"
        private const val KEY_INCORRECT_ANSWERS = "total_incorrect_answers"
        private const val KEY_BEST_ACCURACY = "best_accuracy_percent"
        private const val KEY_BEST_SCORE = "best_score_points"
        private const val KEY_LAST_SESSION_ID = "last_session_id"
        private const val KEY_LAST_SESSION_TITLE = "last_session_title"
        private const val KEY_LAST_SESSION_MODE = "last_session_mode"
        private const val KEY_WRONG_QUESTION_IDS = "wrong_question_ids"
        private const val KEY_HAPTIC_ENABLED = "pref_haptic_enabled"
        private const val KEY_SOUND_ENABLED = "pref_sound_enabled"
        private const val KEY_DARK_THEME = "pref_dark_theme"
        private const val KEY_ENROLLED_EXAM_ID = "enrolled_exam_id_enc"
        private const val KEY_ENROLLED_EXAM_PLAIN_BACKUP = "enrolled_exam_id_raw"

        fun applySavedTheme(context: Context) {
            val pm = ProgressManager(context)
            val isDark = pm.isDarkThemeEnabled()
            val targetMode = if (isDark) {
                AppCompatDelegate.MODE_NIGHT_YES
            } else {
                AppCompatDelegate.MODE_NIGHT_NO
            }
            if (AppCompatDelegate.getDefaultNightMode() != targetMode) {
                AppCompatDelegate.setDefaultNightMode(targetMode)
            }
        }
    }

    fun getEnrolledExamId(): String? {
        val raw = prefs.getString(KEY_ENROLLED_EXAM_ID, null) ?: return null
        val decrypted = SecurityVault.decrypt(context, raw)
        return decrypted.takeIf { it.isNotBlank() && it != "NONE" }
    }

    fun setEnrolledExamId(examId: String?) {
        if (examId.isNullOrBlank()) {
            prefs.edit().remove(KEY_ENROLLED_EXAM_ID).apply()
        } else {
            val encrypted = SecurityVault.encrypt(context, examId)
            prefs.edit().putString(KEY_ENROLLED_EXAM_ID, encrypted).apply()
        }
    }

    /**
     * Exports all user progress, session scores, subject stats, wrong-answer queue, and exam enrollment
     * into the proprietary `.cnkv` (Chanakya Vault) binary + Enigma + AES-256-GCM + Morse-Armored format.
     * No JSON or plaintext is ever used.
     */
    fun exportEncryptedVaultData(): ByteArray {
        val snapshot = prefs.all.toMutableMap()
        val currentEnrolled = getEnrolledExamId()
        if (!currentEnrolled.isNullOrBlank()) {
            snapshot[KEY_ENROLLED_EXAM_PLAIN_BACKUP] = currentEnrolled
        }
        return ChanakyaCipherCodec.exportProgressToVaultBytes(snapshot)
    }

    /**
     * Imports and verifies a `.cnkv` (Chanakya Vault) binary + Enigma + AES-256-GCM + Morse-Armored file.
     * Throws SecurityException if any character or bit in the file was modified externally.
     */
    fun importEncryptedVaultData(vaultBytes: ByteArray): Int {
        val decodedMap = ChanakyaCipherCodec.importProgressFromVaultBytes(vaultBytes)
        val editor = prefs.edit().clear()
        var restoredEntries = 0
        var enrolledToRestore: String? = null

        for ((key, value) in decodedMap) {
            if (key == KEY_ENROLLED_EXAM_PLAIN_BACKUP && value is String) {
                enrolledToRestore = value
                continue
            }
            when (value) {
                is Int -> {
                    editor.putInt(key, value)
                    restoredEntries++
                }
                is Long -> {
                    editor.putLong(key, value)
                    restoredEntries++
                }
                is Boolean -> {
                    editor.putBoolean(key, value)
                    restoredEntries++
                }
                is String -> {
                    editor.putString(key, value)
                    restoredEntries++
                }
                is Set<*> -> {
                    @Suppress("UNCHECKED_CAST")
                    editor.putStringSet(key, value as Set<String>)
                    restoredEntries++
                }
            }
        }
        editor.commit()

        if (!enrolledToRestore.isNullOrBlank()) {
            setEnrolledExamId(enrolledToRestore)
        }
        applySavedTheme(context)
        return restoredEntries
    }

    fun recordSessionCompletion(
        sessionId: String,
        sessionTitle: String,
        modeName: String,
        subjectId: String,
        chapterId: String,
        result: SessionResult,
        wrongQuestionIds: List<Int>,
        correctedQuestionIds: List<Int>
    ) {
        val currentSessions = getTotalSessionsAttempted() + 1
        val answeredInSession = result.correctCount + result.incorrectCount
        val currentQuestions = getTotalQuestionsAttempted() + answeredInSession
        val currentCorrect = getTotalCorrectAnswers() + result.correctCount
        val currentIncorrect = getTotalIncorrectAnswers() + result.incorrectCount
        val bestAccuracy = maxOf(getBestAccuracy(), result.accuracyPercent)
        val bestScore = maxOf(getBestScore(), result.totalScore)

        val subAttemptedKey = "sub_att_$subjectId"
        val subCorrectKey = "sub_cor_$subjectId"
        val chapAttemptedKey = "chap_att_$chapterId"
        val chapCorrectKey = "chap_cor_$chapterId"
        val sessionCompletedKey = "sess_done_$sessionId"
        val sessionBestAccKey = "sess_acc_$sessionId"

        val updatedWrongIds = getWrongQuestionIds().toMutableSet()
        updatedWrongIds.addAll(wrongQuestionIds)
        updatedWrongIds.removeAll(correctedQuestionIds.toSet())

        prefs.edit()
            .putInt(KEY_SESSIONS_ATTEMPTED, currentSessions)
            .putInt(KEY_QUESTIONS_ATTEMPTED, currentQuestions)
            .putInt(KEY_CORRECT_ANSWERS, currentCorrect)
            .putInt(KEY_INCORRECT_ANSWERS, currentIncorrect)
            .putInt(KEY_BEST_ACCURACY, bestAccuracy)
            .putInt(KEY_BEST_SCORE, bestScore)
            .putString(KEY_LAST_SESSION_ID, sessionId)
            .putString(KEY_LAST_SESSION_TITLE, sessionTitle)
            .putString(KEY_LAST_SESSION_MODE, modeName)
            .putInt(subAttemptedKey, prefs.getInt(subAttemptedKey, 0) + answeredInSession)
            .putInt(subCorrectKey, prefs.getInt(subCorrectKey, 0) + result.correctCount)
            .putInt(chapAttemptedKey, prefs.getInt(chapAttemptedKey, 0) + answeredInSession)
            .putInt(chapCorrectKey, prefs.getInt(chapCorrectKey, 0) + result.correctCount)
            .putBoolean(sessionCompletedKey, true)
            .putInt(sessionBestAccKey, maxOf(prefs.getInt(sessionBestAccKey, -1), result.accuracyPercent))
            .putStringSet(KEY_WRONG_QUESTION_IDS, updatedWrongIds.map { it.toString() }.toSet())
            .apply()
    }

    fun recordSingleWrongAnswer(questionId: Int) {
        val current = getWrongQuestionIds().toMutableSet()
        current.add(questionId)
        prefs.edit()
            .putStringSet(KEY_WRONG_QUESTION_IDS, current.map { it.toString() }.toSet())
            .apply()
    }

    fun getTotalSessionsAttempted(): Int = prefs.getInt(KEY_SESSIONS_ATTEMPTED, 0)

    fun getTotalQuestionsAttempted(): Int = prefs.getInt(KEY_QUESTIONS_ATTEMPTED, 0)

    fun getTotalCorrectAnswers(): Int = prefs.getInt(KEY_CORRECT_ANSWERS, 0)

    fun getTotalIncorrectAnswers(): Int = prefs.getInt(KEY_INCORRECT_ANSWERS, 0)

    fun getOverallAccuracy(): Int {
        val total = getTotalQuestionsAttempted()
        if (total <= 0) return 0
        return ((getTotalCorrectAnswers().toDouble() / total.toDouble()) * 100.0).roundToInt()
    }

    fun getBestAccuracy(): Int = prefs.getInt(KEY_BEST_ACCURACY, 0)

    fun getBestScore(): Int = prefs.getInt(KEY_BEST_SCORE, 0)

    fun getLastSessionId(): String? = prefs.getString(KEY_LAST_SESSION_ID, null)

    fun getLastSessionTitle(): String? = prefs.getString(KEY_LAST_SESSION_TITLE, null)

    fun getLastSessionMode(): String = prefs.getString(KEY_LAST_SESSION_MODE, "SMART_PRACTICE") ?: "SMART_PRACTICE"

    fun isSessionCompleted(sessionId: String): Boolean =
        prefs.getBoolean("sess_done_$sessionId", false)

    fun getSessionBestAccuracy(sessionId: String): Int =
        prefs.getInt("sess_acc_$sessionId", -1)

    fun getSubjectStat(subjectId: String, subjectName: String): SubjectPerformanceStat {
        val attempted = prefs.getInt("sub_att_$subjectId", 0)
        val correct = prefs.getInt("sub_cor_$subjectId", 0)
        val acc = if (attempted > 0) ((correct.toDouble() / attempted) * 100.0).roundToInt() else 0
        return SubjectPerformanceStat(subjectId, subjectName, attempted, correct, acc)
    }

    fun getChapterStat(chapterId: String, chapterName: String): SubjectPerformanceStat {
        val attempted = prefs.getInt("chap_att_$chapterId", 0)
        val correct = prefs.getInt("chap_cor_$chapterId", 0)
        val acc = if (attempted > 0) ((correct.toDouble() / attempted) * 100.0).roundToInt() else 0
        return SubjectPerformanceStat(chapterId, chapterName, attempted, correct, acc)
    }

    fun getWrongQuestionIds(): Set<Int> {
        val raw = prefs.getStringSet(KEY_WRONG_QUESTION_IDS, emptySet()) ?: emptySet()
        return raw.mapNotNull { it.toIntOrNull() }.toSet()
    }

    fun isHapticEnabled(): Boolean = prefs.getBoolean(KEY_HAPTIC_ENABLED, true)

    fun setHapticEnabled(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_HAPTIC_ENABLED, enabled).apply()
    }

    fun isSoundEnabled(): Boolean = prefs.getBoolean(KEY_SOUND_ENABLED, true)

    fun setSoundEnabled(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_SOUND_ENABLED, enabled).apply()
    }

    fun isDarkThemeEnabled(): Boolean = prefs.getBoolean(KEY_DARK_THEME, true)

    fun setDarkThemeEnabled(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_DARK_THEME, enabled).apply()
        val mode = if (enabled) AppCompatDelegate.MODE_NIGHT_YES else AppCompatDelegate.MODE_NIGHT_NO
        AppCompatDelegate.setDefaultNightMode(mode)
    }

    fun clearAllHistory() {
        val haptic = isHapticEnabled()
        val sound = isSoundEnabled()
        val dark = isDarkThemeEnabled()
        val enrolled = getEnrolledExamId()
        prefs.edit().clear()
            .putBoolean(KEY_HAPTIC_ENABLED, haptic)
            .putBoolean(KEY_SOUND_ENABLED, sound)
            .putBoolean(KEY_DARK_THEME, dark)
            .apply()
        setEnrolledExamId(enrolled)
    }
}
