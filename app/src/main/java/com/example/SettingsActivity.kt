package com.example

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat
import com.example.questions.QuestionRepository
import com.example.utils.ChanakyaCipherCodec
import com.example.utils.ProgressManager
import java.nio.charset.StandardCharsets

class SettingsActivity : AppCompatActivity() {

    private lateinit var progressManager: ProgressManager
    private lateinit var tvStorageSummary: TextView
    private lateinit var tvSettingsEnrolledExam: TextView
    private lateinit var tvVaultIntegrityStatus: TextView

    // Android Storage Access Framework launcher for exporting .cnkv file
    private val exportVaultLauncher = registerForActivityResult(
        ActivityResultContracts.CreateDocument("application/octet-stream")
    ) { uri: Uri? ->
        if (uri != null) {
            performFileExport(uri)
        }
    }

    // Android Storage Access Framework launcher for importing .cnkv file
    private val importVaultLauncher = registerForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        if (uri != null) {
            performFileImport(uri)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        ProgressManager.applySavedTheme(this)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        progressManager = ProgressManager(this)

        val btnBack: ImageButton = findViewById(R.id.btnSettingsBack)
        val switchDarkTheme: SwitchCompat = findViewById(R.id.switchDarkTheme)
        val switchHaptic: SwitchCompat = findViewById(R.id.switchHapticFeedback)
        val switchSound: SwitchCompat = findViewById(R.id.switchSoundFeedback)
        tvSettingsEnrolledExam = findViewById(R.id.tvSettingsEnrolledExam)
        val btnChangeEnrollment: Button = findViewById(R.id.btnSettingsChangeEnrollment)
        val btnExportVault: Button = findViewById(R.id.btnExportVault)
        val btnImportVault: Button = findViewById(R.id.btnImportVault)
        val btnCopyCipherCode: Button = findViewById(R.id.btnCopyCipherCode)
        val btnPasteCipherCode: Button = findViewById(R.id.btnPasteCipherCode)
        tvVaultIntegrityStatus = findViewById(R.id.tvVaultIntegrityStatus)
        tvStorageSummary = findViewById(R.id.tvSettingsStorageSummary)
        val btnReset: Button = findViewById(R.id.btnResetHistory)

        btnBack.setOnClickListener { finish() }

        switchDarkTheme.isChecked = progressManager.isDarkThemeEnabled()
        switchHaptic.isChecked = progressManager.isHapticEnabled()
        switchSound.isChecked = progressManager.isSoundEnabled()

        switchDarkTheme.setOnCheckedChangeListener { _, isChecked ->
            if (progressManager.isDarkThemeEnabled() != isChecked) {
                progressManager.setDarkThemeEnabled(isChecked)
                val modeLabel = if (isChecked) "Dark Theme Activated" else "Light Theme Activated"
                Toast.makeText(this, modeLabel, Toast.LENGTH_SHORT).show()
            }
        }

        switchHaptic.setOnCheckedChangeListener { _, isChecked ->
            progressManager.setHapticEnabled(isChecked)
            val msg = if (isChecked) "Haptic feedback enabled" else "Haptic feedback turned off"
            Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
        }

        switchSound.setOnCheckedChangeListener { _, isChecked ->
            progressManager.setSoundEnabled(isChecked)
            val msg = if (isChecked) "Sound effects enabled" else "Sound effects turned off"
            Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
        }

        btnChangeEnrollment.setOnClickListener {
            showEnrollmentDialog()
        }

        // Export .cnkv proprietary encrypted binary vault file
        btnExportVault.setOnClickListener {
            val fileName = "chanakya_vault_${System.currentTimeMillis() / 1000}.cnkv"
            exportVaultLauncher.launch(fileName)
        }

        // Import .cnkv proprietary encrypted binary vault file
        btnImportVault.setOnClickListener {
            importVaultLauncher.launch(arrayOf("*/*"))
        }

        // Copy Morse-Armored Enigma+AES-256-GCM cipher block directly to clipboard
        btnCopyCipherCode.setOnClickListener {
            try {
                val encryptedBytes = progressManager.exportEncryptedVaultData()
                val morseText = String(encryptedBytes, StandardCharsets.US_ASCII)
                val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                clipboard.setPrimaryClip(ClipData.newPlainText("Chanakya Encrypted Vault", morseText))
                AlertDialog.Builder(this)
                    .setTitle("Encrypted Morse Cipher Copied!")
                    .setMessage(
                        "Your progress has been encrypted using Chanakya's Enigma 3-Rotor + AES-256-GCM + Tactical Morse Code cipher and copied to your clipboard.\n\n" +
                            "Preview:\n${morseText.take(150)}...\n\n" +
                            "Send this cipher or .cnkv file to your new phone and tap 'Import Morse Cipher' to restore."
                    )
                    .setPositiveButton("OK", null)
                    .show()
            } catch (e: Exception) {
                Toast.makeText(this, "Export failed: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }

        // Paste & Decode Morse-Armored Enigma+AES-256-GCM cipher block
        btnPasteCipherCode.setOnClickListener {
            showPasteCipherDialog()
        }

        val intact = ChanakyaCipherCodec.verifyApkCodeIntegrity(this)
        tvVaultIntegrityStatus.text = if (intact) {
            "APK & Code Shield: Verified Intact (Enigma + AES-256-GCM + R8 Obfuscation)"
        } else {
            "APK Security Alert: Unverified Environment Detected"
        }

        refreshEnrollmentSummary()
        refreshStorageSummary()

        btnReset.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Reset Practice History?")
                .setMessage("Are you sure you want to clear all local practice statistics, subject accuracy, and wrong-answer revision history?")
                .setPositiveButton("Reset History") { _, _ ->
                    progressManager.clearAllHistory()
                    refreshStorageSummary()
                    Toast.makeText(
                        this,
                        "All local practice history has been reset.",
                        Toast.LENGTH_SHORT
                    ).show()
                }
                .setNegativeButton("Cancel", null)
                .show()
        }
    }

    private fun performFileExport(uri: Uri) {
        try {
            val encryptedVaultBytes = progressManager.exportEncryptedVaultData()
            contentResolver.openOutputStream(uri)?.use { out ->
                out.write(encryptedVaultBytes)
                out.flush()
            }
            Toast.makeText(
                this,
                "Encrypted .cnkv Vault exported successfully! (${encryptedVaultBytes.size} bytes)",
                Toast.LENGTH_LONG
            ).show()
        } catch (e: Exception) {
            Toast.makeText(
                this,
                "Could not export .cnkv file: ${e.message}",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    private fun performFileImport(uri: Uri) {
        try {
            val bytes = contentResolver.openInputStream(uri)?.use { it.readBytes() }
                ?: throw SecurityException("Unable to read selected file.")
            val count = progressManager.importEncryptedVaultData(bytes)
            refreshUIOnImportSuccess(count)
        } catch (e: SecurityException) {
            AlertDialog.Builder(this)
                .setTitle("Tamper or Format Alert!")
                .setMessage(
                    "Chanakya rejected this file because it is not a genuine .cnkv vault or was modified externally.\n\n" +
                        "Reason: ${e.message}"
                )
                .setPositiveButton("OK", null)
                .show()
        } catch (e: Exception) {
            Toast.makeText(this, "Import error: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    private fun showPasteCipherDialog() {
        val input = EditText(this).apply {
            hint = "Paste CNKV-ENIGMA-V3::...::END-CNKV Morse cipher here"
            minLines = 4
            maxLines = 8
            setPadding(36, 28, 36, 28)
        }

        // Pre-fill from clipboard if it contains a CNKV cipher
        val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
        val clipText = clipboard?.primaryClip?.getItemAt(0)?.text?.toString()
        if (!clipText.isNullOrBlank() && clipText.contains("CNKV-ENIGMA-V3::")) {
            input.setText(clipText)
        }

        AlertDialog.Builder(this)
            .setTitle("Import Encrypted Morse Cipher")
            .setMessage("Paste the Chanakya Tactical Morse Cipher block below. If even a single dot, dash, or bit was modified, import will be blocked.")
            .setView(input)
            .setPositiveButton("Verify & Restore") { _, _ ->
                val rawCipher = input.text.toString().trim()
                if (rawCipher.isEmpty()) {
                    Toast.makeText(this, "Please paste a valid cipher first.", Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }
                try {
                    val count = progressManager.importEncryptedVaultData(
                        rawCipher.toByteArray(StandardCharsets.US_ASCII)
                    )
                    refreshUIOnImportSuccess(count)
                } catch (e: Exception) {
                    AlertDialog.Builder(this)
                        .setTitle("Decryption & Tamper Check Failed")
                        .setMessage("The cipher could not be verified. Any modification to the Morse/Enigma/AES-GCM payload invalidates the cryptographic seal.\n\nDetails: ${e.message}")
                        .setPositiveButton("OK", null)
                        .show()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun refreshUIOnImportSuccess(restoredCount: Int) {
        val switchDarkTheme: SwitchCompat = findViewById(R.id.switchDarkTheme)
        val switchHaptic: SwitchCompat = findViewById(R.id.switchHapticFeedback)
        val switchSound: SwitchCompat = findViewById(R.id.switchSoundFeedback)
        switchDarkTheme.isChecked = progressManager.isDarkThemeEnabled()
        switchHaptic.isChecked = progressManager.isHapticEnabled()
        switchSound.isChecked = progressManager.isSoundEnabled()
        refreshEnrollmentSummary()
        refreshStorageSummary()
        Toast.makeText(
            this,
            "Vault verified & restored ($restoredCount encrypted records imported)!",
            Toast.LENGTH_LONG
        ).show()
    }

    private fun refreshEnrollmentSummary() {
        val enrolledId = progressManager.getEnrolledExamId()
        val exam = if (enrolledId != null) QuestionRepository.getExamById(enrolledId) else null
        tvSettingsEnrolledExam.text = if (exam != null) {
            "Currently Enrolled: ${exam.name} (${exam.badge})"
        } else {
            "Currently Enrolled: All Exams (No specific exam locked)"
        }
    }

    private fun showEnrollmentDialog() {
        val allExams = QuestionRepository.examCategories
        val currentId = progressManager.getEnrolledExamId()

        val options = mutableListOf<String>()
        options.add(
            if (currentId == null) "✓ Show All Exams (No Single Exam Locked)"
            else "Show All Exams (Clear Enrollment)"
        )
        allExams.forEach { exam ->
            val prefix = if (exam.id == currentId) "✓ " else ""
            options.add("${prefix}${exam.name} (${exam.badge})")
        }

        AlertDialog.Builder(this)
            .setTitle("Choose Your Enrolled Exam")
            .setItems(options.toTypedArray()) { _, which ->
                if (which == 0) {
                    progressManager.setEnrolledExamId(null)
                    Toast.makeText(this, "Showing all exams.", Toast.LENGTH_SHORT).show()
                } else {
                    val chosen = allExams[which - 1]
                    progressManager.setEnrolledExamId(chosen.id)
                    Toast.makeText(this, "Enrolled in ${chosen.name}!", Toast.LENGTH_SHORT).show()
                }
                refreshEnrollmentSummary()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun refreshStorageSummary() {
        val sessions = progressManager.getTotalSessionsAttempted()
        val questions = progressManager.getTotalQuestionsAttempted()
        val wrongs = progressManager.getWrongQuestionIds().size
        tvStorageSummary.text =
            "Local Progress: $sessions Sessions • $questions Questions Solved • $wrongs Wrong Answers in Revision Queue"
    }
}
