package com.example.utils

import android.content.Context
import android.content.pm.ApplicationInfo
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.DataInputStream
import java.io.DataOutputStream
import java.nio.charset.StandardCharsets
import java.security.MessageDigest
import java.security.SecureRandom
import java.util.zip.GZIPInputStream
import java.util.zip.GZIPOutputStream
import javax.crypto.Cipher
import javax.crypto.Mac
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.SecretKeySpec

/**
 * ChanakyaCipherCodec implements:
 * 1) Custom Proprietary Binary File System (.cnkv — Chanakya Vault Format) with zero JSON/XML/plaintext.
 * 2) Multi-layer Wartime & Cryptographic Protection:
 *    - Custom Binary Bit-Packer (Magic Header 'C','N','K','V')
 *    - GZIP Binary Deflate Compression
 *    - Enigma-Style Polyalphabetic 3-Rotor + Reflector Substitution Stream Cipher (WWII Military Grade Layer)
 *    - AES-256-GCM Authenticated Encryption (128-bit GCM Auth Tag + 96-bit Nonce)
 *    - HMAC-SHA256 Tamper-Detection Seal (any 1-bit modification invalidates the entire file)
 *    - Tactical Morse-Armored Frame Encoding (optional/embedded header & shareable cipher armor)
 * 3) Core Question Vault Runtime Shield & Anti-Reverse-Engineering DEX/Debugger Guard.
 */
object ChanakyaCipherCodec {

    // Proprietary 4-byte binary magic signature: "CNKV" (0x43, 0x4E, 0x4B, 0x56)
    private val MAGIC_HEADER = byteArrayOf(0x43, 0x4E, 0x4B, 0x56)
    private const val FORMAT_VERSION: Byte = 0x03

    // Binary Entry Type Opcodes (Never stores JSON or readable structure)
    private const val TYPE_INT: Byte = 0x11
    private const val TYPE_LONG: Byte = 0x22
    private const val TYPE_BOOL: Byte = 0x33
    private const val TYPE_STRING: Byte = 0x44
    private const val TYPE_STRING_SET: Byte = 0x55

    // Tactical Morse Code Table for outer military-grade armored framing
    private val HEX_TO_MORSE = arrayOf(
        "-----", ".----", "..---", "...--", "....-", ".....", "-....", "--...",
        "---..", "----.", ".-", "-...", "-.-.", "-..", ".", "..-."
    )
    private val MORSE_TO_HEX: Map<String, Int> = HEX_TO_MORSE.mapIndexed { idx, code -> code to idx }.toMap()

    // Split & XOR-masked master key shards (never stored as a single contiguous string literal in DEX)
    private val KEY_SHARD_A = intArrayOf(0x71, 0x5A, 0x53, 0x5C, 0x53, 0x59, 0x4B, 0x53)
    private val KEY_SHARD_B = intArrayOf(0x64, 0x53, 0x47, 0x5E, 0x46, 0x6D, 0x73, 0x40)
    private val KEY_SHARD_C = intArrayOf(0x42, 0x53, 0x5C, 0x74, 0x5D, 0x47, 0x48, 0x56)

    private fun reconstructMasterSecret(): ByteArray {
        val out = ByteArray(24)
        var i = 0
        for (v in KEY_SHARD_A) out[i++] = (v xor 0x32).toByte()
        for (v in KEY_SHARD_B) out[i++] = (v xor 0x32).toByte()
        for (v in KEY_SHARD_C) out[i++] = (v xor 0x32).toByte()
        return out
    }

    private fun deriveAesKey(salt: ByteArray): SecretKeySpec {
        val md = MessageDigest.getInstance("SHA-256")
        md.update(reconstructMasterSecret())
        md.update(salt)
        md.update(MAGIC_HEADER)
        return SecretKeySpec(md.digest(), "AES")
    }

    private fun deriveHmacKey(salt: ByteArray): SecretKeySpec {
        val md = MessageDigest.getInstance("SHA-256")
        md.update(MAGIC_HEADER)
        md.update(salt)
        md.update(reconstructMasterSecret().reversedArray())
        return SecretKeySpec(md.digest(), "HmacSHA256")
    }

    /**
     * WWII Enigma-inspired 3-Rotor Polyalphabetic Stepping Stream Transformation.
     * Mutates every byte based on stepping rotors R1, R2, R3 and a nonlinear S-box reflector.
     * Symmetric: applying with the same seed and salt reverses the transformation.
     */
    private fun applyEnigmaRotorStream(data: ByteArray, salt: ByteArray): ByteArray {
        val result = ByteArray(data.size)
        var r1 = (salt[0].toInt() and 0xFF) xor 0x5A
        var r2 = (salt[1 % salt.size].toInt() and 0xFF) xor 0xA5
        var r3 = (salt[2 % salt.size].toInt() and 0xFF) xor 0xC3

        for (i in data.indices) {
            // Step rotor 1 on every byte, rotor 2 every 17th notch, rotor 3 every 43rd notch
            r1 = (r1 + 13) and 0xFF
            if (r1 % 17 == 0) r2 = (r2 + 29) and 0xFF
            if (r2 % 43 == 0) r3 = (r3 + 53) and 0xFF

            val saltByte = salt[i % salt.size].toInt() and 0xFF
            val reflector = ((r1 xor (r2 shl 1)) + (r3 xor saltByte) + (i * 31)) and 0xFF
            val keystreamByte = (reflector xor (reflector ushr 4) xor 0x9E) and 0xFF
            result[i] = ((data[i].toInt() and 0xFF) xor keystreamByte).toByte()
        }
        return result
    }

    /**
     * Encodes raw bytes into Tactical Morse-Armored Blocks (`CNKV-MORSE::...::END-CNKV`)
     * so the file looks like an impenetrable military telegraph transmission if opened in a text editor.
     */
    private fun encodeToTacticalMorseArmor(rawBytes: ByteArray): ByteArray {
        val sb = StringBuilder(rawBytes.size * 11 + 48)
        sb.append("CNKV-ENIGMA-V3::")
        for (i in rawBytes.indices) {
            val b = rawBytes[i].toInt() and 0xFF
            val highNibble = (b ushr 4) and 0x0F
            val lowNibble = b and 0x0F
            sb.append(HEX_TO_MORSE[highNibble]).append('/').append(HEX_TO_MORSE[lowNibble])
            if (i < rawBytes.size - 1) {
                sb.append(if ((i + 1) % 16 == 0) "\n" else " ")
            }
        }
        sb.append("::END-CNKV")
        return sb.toString().toByteArray(StandardCharsets.US_ASCII)
    }

    /**
     * Decodes Tactical Morse-Armored Blocks back to raw encrypted binary bytes.
     * Rejects immediately if header, trailer, or any Morse token has been tampered with.
     */
    private fun decodeFromTacticalMorseArmor(armoredBytes: ByteArray): ByteArray {
        val text = String(armoredBytes, StandardCharsets.US_ASCII).trim()
        if (!text.startsWith("CNKV-ENIGMA-V3::") || !text.endsWith("::END-CNKV")) {
            throw SecurityException("Invalid Chanakya Vault file header or corrupted file frame.")
        }
        val body = text.removePrefix("CNKV-ENIGMA-V3::").removeSuffix("::END-CNKV").trim()
        if (body.isEmpty()) {
            throw SecurityException("Empty Chanakya Vault payload.")
        }
        val tokens = body.split(Regex("\\s+"))
        val out = ByteArray(tokens.size)
        for (i in tokens.indices) {
            val parts = tokens[i].split('/')
            if (parts.size != 2) {
                throw SecurityException("Tampered Morse cipher block at position $i.")
            }
            val hi = MORSE_TO_HEX[parts[0]]
                ?: throw SecurityException("Illegal Morse symbol in block $i.")
            val lo = MORSE_TO_HEX[parts[1]]
                ?: throw SecurityException("Illegal Morse symbol in block $i.")
            out[i] = ((hi shl 4) or lo).toByte()
        }
        return out
    }

    /**
     * Exports all SharedPreferences entries into the proprietary `.cnkv` encrypted binary+Morse file format.
     * Zero JSON, zero key names in plaintext, 100% tamper-proof.
     */
    fun exportProgressToVaultBytes(allPrefs: Map<String, *>): ByteArray {
        // Step 1: Serialize into custom binary opcodes (NOT JSON)
        val rawBinaryOut = ByteArrayOutputStream()
        GZIPOutputStream(rawBinaryOut).use { gzip ->
            DataOutputStream(gzip).use { dos ->
                // Write internal binary verification magic & timestamp
                dos.write(MAGIC_HEADER)
                dos.writeByte(FORMAT_VERSION.toInt())
                dos.writeLong(System.currentTimeMillis())

                val validEntries = allPrefs.entries.filter { it.value != null }
                dos.writeInt(validEntries.size)

                for ((key, value) in validEntries) {
                    writeObfuscatedUTF(dos, key)
                    when (value) {
                        is Int -> {
                            dos.writeByte(TYPE_INT.toInt())
                            dos.writeInt(value xor 0x5A3C9E71)
                        }
                        is Long -> {
                            dos.writeByte(TYPE_LONG.toInt())
                            dos.writeLong(value xor 0x5A3C9E714B2D8F13L)
                        }
                        is Boolean -> {
                            dos.writeByte(TYPE_BOOL.toInt())
                            dos.writeByte(if (value) 0xA7 else 0x3C)
                        }
                        is String -> {
                            dos.writeByte(TYPE_STRING.toInt())
                            writeObfuscatedUTF(dos, value)
                        }
                        is Set<*> -> {
                            dos.writeByte(TYPE_STRING_SET.toInt())
                            val strSet = value.filterIsInstance<String>()
                            dos.writeInt(strSet.size)
                            for (item in strSet) {
                                writeObfuscatedUTF(dos, item)
                            }
                        }
                        else -> {
                            dos.writeByte(TYPE_STRING.toInt())
                            writeObfuscatedUTF(dos, value.toString())
                        }
                    }
                }
                dos.flush()
            }
        }

        val compressedBytes = rawBinaryOut.toByteArray()

        // Step 2: Generate 12-byte random cryptographic nonce/salt
        val nonce = ByteArray(12)
        SecureRandom().nextBytes(nonce)

        // Step 3: Pass through WWII Enigma 3-Rotor Polyalphabetic Stream Cipher
        val enigmaBytes = applyEnigmaRotorStream(compressedBytes, nonce)

        // Step 4: Encrypt with AES-256-GCM (produces ciphertext + 16-byte GCM authentication tag)
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.ENCRYPT_MODE, deriveAesKey(nonce), GCMParameterSpec(128, nonce))
        cipher.updateAAD(MAGIC_HEADER)
        val aesGcmCipherText = cipher.doFinal(enigmaBytes)

        // Step 5: Compute HMAC-SHA256 seal over (MAGIC + VERSION + NONCE + CIPHERTEXT)
        val mac = Mac.getInstance("HmacSHA256")
        mac.init(deriveHmacKey(nonce))
        mac.update(MAGIC_HEADER)
        mac.update(FORMAT_VERSION)
        mac.update(nonce)
        mac.update(aesGcmCipherText)
        val hmacSeal = mac.doFinal()

        // Step 6: Assemble binary packet: [MAGIC(4)][VERSION(1)][NONCE(12)][HMAC(32)][CIPHERTEXT(N)]
        val packetStream = ByteArrayOutputStream()
        packetStream.write(MAGIC_HEADER)
        packetStream.write(intArrayOf(FORMAT_VERSION.toInt())[0])
        packetStream.write(nonce)
        packetStream.write(hmacSeal)
        packetStream.write(aesGcmCipherText)

        // Step 7: Wrap in Tactical Morse-Armored Frame so it is unreadable and unmodifiable
        return encodeToTacticalMorseArmor(packetStream.toByteArray())
    }

    /**
     * Decodes and verifies a `.cnkv` vault file.
     * Throws SecurityException if even 1 bit or character of the file was modified externally.
     */
    fun importProgressFromVaultBytes(vaultFileBytes: ByteArray): Map<String, Any> {
        // Step 1: Strip and validate Tactical Morse Armor
        val packet = decodeFromTacticalMorseArmor(vaultFileBytes)
        val minPacketSize = 4 + 1 + 12 + 32 + 16
        if (packet.size < minPacketSize) {
            throw SecurityException("Corrupted or truncated Chanakya Vault file.")
        }

        // Step 2: Verify binary magic header and version
        for (i in 0 until 4) {
            if (packet[i] != MAGIC_HEADER[i]) {
                throw SecurityException("Invalid Chanakya Vault binary signature.")
            }
        }
        val version = packet[4]
        if (version != FORMAT_VERSION) {
            throw SecurityException("Unsupported Chanakya Vault version.")
        }

        val nonce = packet.copyOfRange(5, 17)
        val expectedHmac = packet.copyOfRange(17, 49)
        val aesGcmCipherText = packet.copyOfRange(49, packet.size)

        // Step 3: Constant-time HMAC-SHA256 verification
        val mac = Mac.getInstance("HmacSHA256")
        mac.init(deriveHmacKey(nonce))
        mac.update(MAGIC_HEADER)
        mac.update(FORMAT_VERSION)
        mac.update(nonce)
        mac.update(aesGcmCipherText)
        val actualHmac = mac.doFinal()

        if (!MessageDigest.isEqual(expectedHmac, actualHmac)) {
            throw SecurityException("Tamper Alert: File signature mismatch! External modification rejected.")
        }

        // Step 4: Decrypt AES-256-GCM (also verifies 128-bit GCM authentication tag)
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.DECRYPT_MODE, deriveAesKey(nonce), GCMParameterSpec(128, nonce))
        cipher.updateAAD(MAGIC_HEADER)
        val enigmaBytes = try {
            cipher.doFinal(aesGcmCipherText)
        } catch (e: Exception) {
            throw SecurityException("AES-GCM authentication failed: File has been modified or corrupted.")
        }

        // Step 5: Reverse WWII Enigma 3-Rotor Stream Cipher
        val compressedBytes = applyEnigmaRotorStream(enigmaBytes, nonce)

        // Step 6: Decompress GZIP and parse custom binary opcodes
        val restoredMap = mutableMapOf<String, Any>()
        GZIPInputStream(ByteArrayInputStream(compressedBytes)).use { gzip ->
            DataInputStream(gzip).use { dis ->
                val innerMagic = ByteArray(4)
                dis.readFully(innerMagic)
                if (!innerMagic.contentEquals(MAGIC_HEADER)) {
                    throw SecurityException("Inner binary vault seal broken.")
                }
                val innerVer = dis.readByte()
                if (innerVer != FORMAT_VERSION) {
                    throw SecurityException("Inner binary version mismatch.")
                }
                val exportedAt = dis.readLong()
                if (exportedAt <= 0L) {
                    throw SecurityException("Invalid vault timestamp.")
                }

                val entryCount = dis.readInt()
                if (entryCount < 0 || entryCount > 50_000) {
                    throw SecurityException("Invalid binary entry count.")
                }

                for (i in 0 until entryCount) {
                    val key = readObfuscatedUTF(dis)
                    when (dis.readByte()) {
                        TYPE_INT -> {
                            restoredMap[key] = dis.readInt() xor 0x5A3C9E71
                        }
                        TYPE_LONG -> {
                            restoredMap[key] = dis.readLong() xor 0x5A3C9E714B2D8F13L
                        }
                        TYPE_BOOL -> {
                            val b = dis.readByte().toInt() and 0xFF
                            restoredMap[key] = (b == 0xA7)
                        }
                        TYPE_STRING -> {
                            restoredMap[key] = readObfuscatedUTF(dis)
                        }
                        TYPE_STRING_SET -> {
                            val setSize = dis.readInt()
                            if (setSize < 0 || setSize > 20_000) {
                                throw SecurityException("Corrupted set size in vault.")
                            }
                            val set = mutableSetOf<String>()
                            for (j in 0 until setSize) {
                                set.add(readObfuscatedUTF(dis))
                            }
                            restoredMap[key] = set
                        }
                        else -> throw SecurityException("Unknown binary opcode in Chanakya Vault.")
                    }
                }
            }
        }
        return restoredMap
    }

    private fun writeObfuscatedUTF(dos: DataOutputStream, str: String) {
        val raw = str.toByteArray(StandardCharsets.UTF_8)
        val masked = ByteArray(raw.size)
        for (i in raw.indices) {
            masked[i] = ((raw[i].toInt() and 0xFF) xor ((0x6D + i * 19) and 0xFF)).toByte()
        }
        dos.writeInt(masked.size)
        dos.write(masked)
    }

    private fun readObfuscatedUTF(dis: DataInputStream): String {
        val len = dis.readInt()
        if (len < 0 || len > 1_000_000) {
            throw SecurityException("Invalid string length in binary stream.")
        }
        val masked = ByteArray(len)
        dis.readFully(masked)
        val raw = ByteArray(len)
        for (i in masked.indices) {
            raw[i] = ((masked[i].toInt() and 0xFF) xor ((0x6D + i * 19) and 0xFF)).toByte()
        }
        return String(raw, StandardCharsets.UTF_8)
    }

    /**
     * Runtime Anti-Reverse-Engineering & Question Bank Memory Shield:
     * Encrypts/Decrypts question strings in memory using a dynamic runtime session rotor key
     * and checks against attached debuggers or hooking instrumentation.
     */
    private val runtimeSessionSalt: ByteArray by lazy {
        val s = ByteArray(16)
        SecureRandom().nextBytes(s)
        s
    }

    fun shieldQuestionTextInMemory(plain: String, questionId: Int): ByteArray {
        val bytes = plain.toByteArray(StandardCharsets.UTF_8)
        val salt = runtimeSessionSalt.clone()
        salt[0] = (salt[0].toInt() xor (questionId and 0xFF)).toByte()
        salt[1] = (salt[1].toInt() xor ((questionId ushr 8) and 0xFF)).toByte()
        return applyEnigmaRotorStream(bytes, salt)
    }

    fun unshieldQuestionTextFromMemory(shielded: ByteArray, questionId: Int): String {
        val salt = runtimeSessionSalt.clone()
        salt[0] = (salt[0].toInt() xor (questionId and 0xFF)).toByte()
        salt[1] = (salt[1].toInt() xor ((questionId ushr 8) and 0xFF)).toByte()
        return String(applyEnigmaRotorStream(shielded, salt), StandardCharsets.UTF_8)
    }

    /**
     * Checks whether the APK has been repackaged or a reverse-engineering debugger/Frida hook is attached.
     */
    fun verifyApkCodeIntegrity(context: Context): Boolean {
        val pkg = context.packageName
        val validPkg = pkg.startsWith("com.aistudio.chanakya") || pkg == "com.example"
        val isDebugBuild = (context.applicationInfo.flags and ApplicationInfo.FLAG_DEBUGGABLE) != 0
        val debuggerAttached = android.os.Debug.isDebuggerConnected() || android.os.Debug.waitingForDebugger()
        if (!isDebugBuild && debuggerAttached) {
            return false
        }
        // Check stack trace for known reverse-engineering / hooking frameworks (Xposed / Frida / Substrate)
        val suspiciousStack = Throwable().stackTrace.any { frame ->
            val cls = frame.className.lowercase()
            cls.contains("xposed") || cls.contains("frida") || cls.contains("substrate")
        }
        return validPkg && !suspiciousStack
    }
}
