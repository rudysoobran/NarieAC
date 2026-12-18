package com.example

import com.example.ir.AcBrandCatalog
import com.example.ir.IrProtocolEncoder
import com.example.model.AcMode
import com.example.model.AcState
import com.example.model.FanSpeed
import com.example.model.SwingMode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class IrProtocolEncoderTest {

    @Test
    fun allBrandsAndCodeSetsEncodeValidIrPatterns() {
        val sampleState = AcState(
            isPowerOn = true,
            temperatureC = 23,
            mode = AcMode.COOL,
            fanSpeed = FanSpeed.MEDIUM,
            swingMode = SwingMode.VERTICAL,
            ecoMode = false,
            sleepMode = false,
            turboMode = false,
            timerHours = 2,
            ledDisplayOn = true
        )

        assertTrue("Expected at least 45 brands", AcBrandCatalog.brands.size >= 45)
        assertTrue("Expected at least 100 scan candidates", AcBrandCatalog.allScanCandidates.size >= 100)

        for (candidate in AcBrandCatalog.allScanCandidates) {
            val encoded = IrProtocolEncoder.encode(candidate.codeSet, sampleState, isPowerToggleEvent = true)
            assertTrue(
                "Pattern for ${candidate.brand.name} / ${candidate.codeSet.name} must be non-empty",
                encoded.patternUs.isNotEmpty()
            )
            assertTrue(
                "Pattern for ${candidate.brand.name} / ${candidate.codeSet.name} must have even mark/space pairs",
                encoded.patternUs.size % 2 == 0
            )
            assertTrue(
                "All pulse durations for ${candidate.brand.name} / ${candidate.codeSet.name} must be positive",
                encoded.patternUs.all { it > 0 }
            )
            assertTrue(
                "Carrier frequency must be within standard IR range",
                encoded.carrierHz in 30000..60000
            )
        }
    }

    @Test
    fun scanCandidatesForBrandFiltersCorrectly() {
        val daikinCandidates = AcBrandCatalog.scanCandidatesFor("daikin")
        assertEquals(4, daikinCandidates.size)
        assertTrue(daikinCandidates.all { it.brand.id == "daikin" })
    }
}
