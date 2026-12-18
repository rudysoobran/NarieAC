package com.example

import com.example.util.QrCodeGenerator
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class QrCodeGeneratorTest {

    @Test
    fun resolvesOwnerRepoToDirectReleaseApkUrl() {
        assertEquals(
            "https://github.com/rudysoobran/NarieAC/releases/latest/download/NarieAC.apk",
            QrCodeGenerator.resolveGithubApkUrl(QrCodeGenerator.DEFAULT_GITHUB_REPO_URL)
        )
        assertEquals(
            "https://github.com/rudysoobran/NarieAC/releases/latest/download/NarieAC.apk",
            QrCodeGenerator.resolveGithubApkUrl("https://github.com/rudysoobran/NarieAC.git")
        )
        assertEquals(
            "https://github.com/rudysoobran/NarieAC/releases/latest/download/NarieAC.apk",
            QrCodeGenerator.resolveGithubApkUrl("rudysoobran/NarieAC")
        )
        assertEquals(
            "https://github.com/rudysoobran/NarieAC/releases/download/v1.0/NarieAC.apk",
            QrCodeGenerator.resolveGithubApkUrl("https://github.com/rudysoobran/NarieAC/releases/download/v1.0/NarieAC.apk")
        )
        assertNull(QrCodeGenerator.resolveGithubApkUrl("   "))
    }

    @Test
    fun encodesGithubUrlIntoValidQrMatrix() {
        val url = QrCodeGenerator.resolveGithubApkUrl(QrCodeGenerator.DEFAULT_GITHUB_REPO_URL)!!
        val matrix = QrCodeGenerator.encode(url)
        assertNotNull(matrix)
        assertTrue(matrix!!.size >= 21)
        assertEquals(matrix.size * matrix.size, matrix.modules.size)
        // Must contain both dark and light modules
        assertTrue(matrix.modules.any { it })
        assertTrue(matrix.modules.any { !it })
    }
}
