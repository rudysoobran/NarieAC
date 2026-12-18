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
            "https://github.com/octocat/NarieAC/releases/latest/download/NarieAC.apk",
            QrCodeGenerator.resolveGithubApkUrl("octocat/NarieAC")
        )
        assertEquals(
            "https://github.com/octocat/NarieAC/releases/latest/download/NarieAC.apk",
            QrCodeGenerator.resolveGithubApkUrl("https://github.com/octocat/NarieAC")
        )
        assertEquals(
            "https://github.com/octocat/NarieAC/releases/download/v1.0/NarieAC.apk",
            QrCodeGenerator.resolveGithubApkUrl("https://github.com/octocat/NarieAC/releases/download/v1.0/NarieAC.apk")
        )
        assertNull(QrCodeGenerator.resolveGithubApkUrl("   "))
    }

    @Test
    fun encodesGithubUrlIntoValidQrMatrix() {
        val url = "https://github.com/octocat/NarieAC/releases/latest/download/NarieAC.apk"
        val matrix = QrCodeGenerator.encode(url)
        assertNotNull(matrix)
        assertTrue(matrix!!.size >= 21)
        assertEquals(matrix.size * matrix.size, matrix.modules.size)
        // Must contain both dark and light modules
        assertTrue(matrix.modules.any { it })
        assertTrue(matrix.modules.any { !it })
    }
}
