package com.example.util

import com.google.zxing.BarcodeFormat
import com.google.zxing.EncodeHintType
import com.google.zxing.qrcode.QRCodeWriter
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel

data class QrMatrix(
    val size: Int,
    val modules: BooleanArray
) {
    fun isDark(x: Int, y: Int): Boolean = modules[y * size + x]

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is QrMatrix) return false
        return size == other.size && modules.contentEquals(other.modules)
    }

    override fun hashCode(): Int = 31 * size + modules.contentHashCode()
}

object QrCodeGenerator {

    const val DEFAULT_GITHUB_REPO_URL = "https://github.com/rudysoobran/NarieAC"

    fun encode(content: String): QrMatrix? {
        val trimmed = content.trim()
        if (trimmed.isEmpty()) return null
        return try {
            val hints = mapOf(
                EncodeHintType.ERROR_CORRECTION to ErrorCorrectionLevel.M,
                EncodeHintType.MARGIN to 2,
                EncodeHintType.CHARACTER_SET to "UTF-8"
            )
            val bitMatrix = QRCodeWriter().encode(trimmed, BarcodeFormat.QR_CODE, 0, 0, hints)
            val width = bitMatrix.width
            val height = bitMatrix.height
            val size = maxOf(width, height)
            val modules = BooleanArray(size * size)
            for (y in 0 until height) {
                for (x in 0 until width) {
                    modules[y * size + x] = bitMatrix.get(x, y)
                }
            }
            QrMatrix(size = size, modules = modules)
        } catch (_: Throwable) {
            null
        }
    }

    fun resolveGithubApkUrl(input: String): String? {
        val raw = input.trim()
        if (raw.isEmpty()) return null
        if (raw.startsWith("https://", ignoreCase = true) || raw.startsWith("http://", ignoreCase = true)) {
            return if (raw.contains("github.com/", ignoreCase = true) &&
                !raw.contains("/releases", ignoreCase = true) &&
                !raw.endsWith(".apk", ignoreCase = true)
            ) {
                val cleaned = raw.trimEnd('/').removeSuffix(".git")
                "$cleaned/releases/latest/download/NarieAC.apk"
            } else {
                raw
            }
        }
        val withoutHost = raw
            .removePrefix("github.com/")
            .trim('/')
        val parts = withoutHost.split("/").filter { it.isNotBlank() }
        if (parts.size >= 2) {
            val owner = parts[0]
            val repo = parts[1].removeSuffix(".git")
            return "https://github.com/$owner/$repo/releases/latest/download/NarieAC.apk"
        }
        return null
    }
}
