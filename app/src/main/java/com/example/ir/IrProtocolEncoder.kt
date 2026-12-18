package com.example.ir

import com.example.model.AcCodeSet
import com.example.model.AcMode
import com.example.model.AcState
import com.example.model.FanSpeed
import com.example.model.ProtocolFamily
import com.example.model.SwingMode

data class EncodedIrSignal(
    val carrierHz: Int,
    val patternUs: IntArray,
    val frameHexPreview: String,
    val totalDurationMs: Int,
    val protocolLabel: String
)

object IrProtocolEncoder {

    fun encode(
        codeSet: AcCodeSet,
        state: AcState,
        isPowerToggleEvent: Boolean = false
    ): EncodedIrSignal {
        val frameBytes: ByteArray
        val pattern: IntArray

        when (codeSet.protocolFamily) {
            ProtocolFamily.DAIKIN -> {
                frameBytes = buildDaikinFrame(state, codeSet.variantIndex)
                pattern = encodeDaikinPulses(frameBytes)
            }
            ProtocolFamily.LG -> {
                frameBytes = buildLgFrame(state, isPowerToggleEvent, codeSet.variantIndex)
                pattern = encodeLgPulses(frameBytes)
            }
            ProtocolFamily.SAMSUNG -> {
                frameBytes = buildSamsungFrame(state, codeSet.variantIndex)
                pattern = encodePulseDistance(frameBytes, 3000, 9000, 500, 500, 1500, true, 3000)
            }
            ProtocolFamily.MITSUBISHI -> {
                frameBytes = buildMitsubishiFrame(state, codeSet.variantIndex)
                pattern = encodePulseDistance(frameBytes, 3400, 1750, 450, 420, 1300, true, 17100)
            }
            ProtocolFamily.PANASONIC -> {
                frameBytes = buildPanasonicFrame(state, codeSet.variantIndex)
                pattern = encodePanasonicPulses(frameBytes)
            }
            ProtocolFamily.MIDEA -> {
                frameBytes = buildMideaFrame(state, codeSet.variantIndex)
                pattern = encodePulseDistance(frameBytes, 4400, 4400, 550, 550, 1650, false, 5200)
            }
            ProtocolFamily.GREE -> {
                frameBytes = buildGreeFrame(state, codeSet.variantIndex)
                pattern = encodeGreePulses(frameBytes)
            }
            ProtocolFamily.HAIER -> {
                frameBytes = buildHaierFrame(state, codeSet.variantIndex)
                pattern = encodePulseDistance(frameBytes, 3000, 3000, 520, 550, 1650, false, 0)
            }
            ProtocolFamily.FUJITSU -> {
                frameBytes = buildFujitsuFrame(state, codeSet.variantIndex)
                pattern = encodePulseDistance(frameBytes, 3250, 1620, 420, 420, 1260, true, 0)
            }
            ProtocolFamily.HITACHI -> {
                frameBytes = buildHitachiFrame(state, codeSet.variantIndex)
                pattern = encodePulseDistance(frameBytes, 3300, 1700, 400, 400, 1250, true, 0)
            }
            ProtocolFamily.SHARP -> {
                frameBytes = buildSharpFrame(state, codeSet.variantIndex)
                pattern = encodePulseDistance(frameBytes, 3800, 1900, 460, 460, 1400, true, 0)
            }
            ProtocolFamily.WHIRLPOOL -> {
                frameBytes = buildWhirlpoolFrame(state, codeSet.variantIndex)
                pattern = encodePulseDistance(frameBytes, 9000, 4500, 560, 560, 1680, true, 0)
            }
            ProtocolFamily.COOLIX -> {
                frameBytes = buildCoolixFrame(state, codeSet.variantIndex)
                pattern = encodePulseDistance(frameBytes, 4690, 4400, 560, 560, 1650, false, 5400)
            }
            ProtocolFamily.KELVINATOR -> {
                frameBytes = buildKelvinatorFrame(state, codeSet.variantIndex)
                pattern = encodeKelvinatorPulses(frameBytes)
            }
            ProtocolFamily.TOSHIBA_AC -> {
                frameBytes = buildToshibaAcFrame(state, codeSet.variantIndex)
                pattern = encodePulseDistance(frameBytes, 4500, 4500, 560, 560, 1650, false, 5000)
            }
            ProtocolFamily.CARRIER_AC64 -> {
                frameBytes = buildCarrierAc64Frame(state, codeSet.variantIndex)
                pattern = encodePulseDistance(frameBytes, 8500, 4250, 500, 500, 1500, true, 0)
            }
            ProtocolFamily.ELECTRA_AC -> {
                frameBytes = buildElectraAcFrame(state, codeSet.variantIndex)
                pattern = encodePulseDistance(frameBytes, 9000, 4500, 600, 600, 1680, true, 0)
            }
            ProtocolFamily.ARGO -> {
                frameBytes = buildArgoFrame(state, codeSet.variantIndex)
                pattern = encodePulseDistance(frameBytes, 6400, 3300, 450, 900, 2200, true, 0)
            }
            ProtocolFamily.DELONGHI_AC -> {
                frameBytes = buildDelonghiFrame(state, codeSet.variantIndex)
                pattern = encodePulseDistance(frameBytes, 8900, 4400, 570, 570, 1690, true, 0)
            }
            ProtocolFamily.SANYO_AC -> {
                frameBytes = buildSanyoAcFrame(state, codeSet.variantIndex)
                pattern = encodePulseDistance(frameBytes, 8500, 4200, 500, 550, 1650, true, 0)
            }
            ProtocolFamily.VESTEL_AC -> {
                frameBytes = buildVestelAcFrame(state, codeSet.variantIndex)
                pattern = encodePulseDistance(frameBytes, 3000, 9000, 520, 520, 1550, true, 0)
            }
            ProtocolFamily.BOSCH_144 -> {
                frameBytes = buildBosch144Frame(state, codeSet.variantIndex)
                pattern = encodePulseDistance(frameBytes, 4400, 4400, 550, 550, 1650, false, 5200)
            }
            ProtocolFamily.TROTEC -> {
                frameBytes = buildTrotecFrame(state, codeSet.variantIndex)
                pattern = encodePulseDistance(frameBytes, 5900, 7300, 520, 520, 1560, true, 0)
            }
            ProtocolFamily.AMCOR -> {
                frameBytes = buildAmcorFrame(state, codeSet.variantIndex)
                pattern = encodePulseDistance(frameBytes, 8200, 4100, 500, 500, 1500, true, 0)
            }
            ProtocolFamily.MIRAGE -> {
                frameBytes = buildMirageFrame(state, codeSet.variantIndex)
                pattern = encodePulseDistance(frameBytes, 8400, 4200, 550, 550, 1650, true, 0)
            }
            ProtocolFamily.NEC_UNIVERSAL -> {
                frameBytes = buildNecUniversalFrame(state, codeSet.variantIndex)
                pattern = encodePulseDistance(frameBytes, 9000, 4500, 560, 560, 1690, true, 0)
            }
        }

        val totalUs = pattern.sumOf { it.toLong() }
        val durationMs = (totalUs / 1000L).toInt().coerceAtLeast(1)
        val previewHex = frameBytes
            .take(8)
            .joinToString(" ") { "%02X".format(it.toInt() and 0xFF) } +
            if (frameBytes.size > 8) " … (${frameBytes.size}B)" else ""

        return EncodedIrSignal(
            carrierHz = codeSet.carrierHz,
            patternUs = pattern,
            frameHexPreview = previewHex,
            totalDurationMs = durationMs,
            protocolLabel = codeSet.protocolFamily.displayName
        )
    }

    private fun buildDaikinFrame(state: AcState, variant: Int): ByteArray {
        val bytes = ByteArray(19)
        bytes[0] = 0x11
        bytes[1] = 0xDA.toByte()
        bytes[2] = 0x27
        bytes[3] = 0x00
        bytes[4] = (0x00 + variant).toByte()
        val modeBits = when (state.mode) {
            AcMode.AUTO -> 0x00
            AcMode.DRY -> 0x20
            AcMode.COOL -> 0x30
            AcMode.HEAT -> 0x40
            AcMode.FAN -> 0x60
        }
        val powerBit = if (state.isPowerOn) 0x01 else 0x00
        val timerBit = if (state.timerHours > 0) 0x02 else 0x00
        bytes[5] = (modeBits or powerBit or timerBit).toByte()
        bytes[6] = (state.temperatureC.coerceIn(16, 30) * 2).toByte()
        val fanBits = when (state.fanSpeed) {
            FanSpeed.AUTO -> 0xA0
            FanSpeed.LOW -> 0x30
            FanSpeed.MEDIUM -> 0x50
            FanSpeed.HIGH, FanSpeed.TURBO -> 0x70
        }
        val swingBits = if (state.swingMode != SwingMode.OFF) 0x0F else 0x00
        bytes[8] = (fanBits or swingBits).toByte()
        bytes[9] = if (state.swingMode == SwingMode.BOTH || state.swingMode == SwingMode.HORIZONTAL) 0x0F else 0x00
        bytes[10] = (state.timerHours * 60 and 0xFF).toByte()
        bytes[11] = ((state.timerHours * 60) shr 8).toByte()
        bytes[13] = if (state.turboMode) 0x01 else 0x00
        bytes[16] = if (state.ecoMode) 0x04 else 0x00
        var sum = 0
        for (i in 0 until 18) sum += (bytes[i].toInt() and 0xFF)
        bytes[18] = (sum and 0xFF).toByte()
        return bytes
    }

    private fun encodeDaikinPulses(frame3: ByteArray): IntArray {
        val out = ArrayList<Int>(450)
        val frame1 = byteArrayOf(0x11, 0xDA.toByte(), 0x27, 0x00, 0xC5.toByte(), 0x00, 0x00, 0xD7.toByte())
        val frame2 = byteArrayOf(0x11, 0xDA.toByte(), 0x27, 0x00, 0x42, 0x00, 0x00, 0x54)
        for (frame in listOf(frame1, frame2, frame3)) {
            out.add(3480)
            out.add(1750)
            appendBytesLsb(out, frame, mark = 430, zeroSpace = 430, oneSpace = 1300)
            out.add(430)
            out.add(29000)
        }
        return out.toIntArray()
    }

    private fun buildLgFrame(state: AcState, isPowerToggle: Boolean, variant: Int): ByteArray {
        val nibble1 = 0x8
        val nibble2 = 0x8
        val nibble3 = when {
            !state.isPowerOn -> 0xC
            isPowerToggle -> 0x0
            else -> 0x0
        }
        val modeNibble = if (!state.isPowerOn) 0x0 else when (state.mode) {
            AcMode.COOL -> 0x0
            AcMode.DRY -> 0x1
            AcMode.FAN -> 0x2
            AcMode.AUTO -> 0x3
            AcMode.HEAT -> 0x4
        }
        val tempNibble = (state.temperatureC.coerceIn(16, 30) - 15).coerceIn(0, 15)
        val fanNibble = when (state.fanSpeed) {
            FanSpeed.LOW -> 0x0
            FanSpeed.MEDIUM -> 0x2
            FanSpeed.HIGH -> 0x4
            FanSpeed.AUTO, FanSpeed.TURBO -> 0x5
        }
        val variantBias = variant and 0x03
        val checksum = (nibble3 + modeNibble + tempNibble + fanNibble + variantBias) and 0x0F
        val code28 = (nibble1 shl 24) or
            (nibble2 shl 20) or
            (nibble3 shl 16) or
            (modeNibble shl 12) or
            (tempNibble shl 8) or
            (fanNibble shl 4) or
            checksum
        return byteArrayOf(
            ((code28 shr 24) and 0xFF).toByte(),
            ((code28 shr 16) and 0xFF).toByte(),
            ((code28 shr 8) and 0xFF).toByte(),
            (code28 and 0xFF).toByte()
        )
    }

    private fun encodeLgPulses(bytes: ByteArray): IntArray {
        val code28 = ((bytes[0].toInt() and 0xFF) shl 24) or
            ((bytes[1].toInt() and 0xFF) shl 16) or
            ((bytes[2].toInt() and 0xFF) shl 8) or
            (bytes[3].toInt() and 0xFF)
        val out = ArrayList<Int>(64)
        out.add(8400)
        out.add(4200)
        for (bit in 27 downTo 0) {
            out.add(520)
            val isOne = ((code28 ushr bit) and 1) == 1
            out.add(if (isOne) 1620 else 520)
        }
        out.add(520)
        out.add(20000)
        return out.toIntArray()
    }

    private fun buildSamsungFrame(state: AcState, variant: Int): ByteArray {
        val bytes = ByteArray(14)
        bytes[0] = 0x02
        bytes[1] = (0x92 + variant).toByte()
        bytes[2] = 0x0F
        bytes[5] = if (state.isPowerOn) 0xF0.toByte() else 0xC0.toByte()
        bytes[11] = (((state.temperatureC.coerceIn(16, 30) - 16) shl 4) or 0x0F).toByte()
        val modeVal = when (state.mode) {
            AcMode.AUTO -> 0x00
            AcMode.COOL -> 0x10
            AcMode.DRY -> 0x20
            AcMode.FAN -> 0x30
            AcMode.HEAT -> 0x40
        }
        val fanVal = when (state.fanSpeed) {
            FanSpeed.AUTO -> 0x00
            FanSpeed.LOW -> 0x04
            FanSpeed.MEDIUM -> 0x08
            FanSpeed.HIGH -> 0x0A
            FanSpeed.TURBO -> 0x0E
        }
        bytes[12] = (modeVal or fanVal).toByte()
        bytes[8] = countSetBitsChecksum(bytes, 0, 6)
        bytes[13] = countSetBitsChecksum(bytes, 7, 13)
        return bytes
    }

    private fun countSetBitsChecksum(bytes: ByteArray, from: Int, toExclusive: Int): Byte {
        var ones = 0
        for (i in from until toExclusive) {
            ones += Integer.bitCount(bytes[i].toInt() and 0xFF)
        }
        return ((0x0F - (ones % 16)) shl 4 or 0x01).toByte()
    }

    private fun buildMitsubishiFrame(state: AcState, variant: Int): ByteArray {
        val bytes = ByteArray(18)
        bytes[0] = 0x23
        bytes[1] = 0xCB.toByte()
        bytes[2] = 0x26
        bytes[3] = 0x01
        bytes[4] = variant.toByte()
        bytes[5] = if (state.isPowerOn) 0x20 else 0x00
        bytes[6] = when (state.mode) {
            AcMode.HEAT -> 0x08
            AcMode.DRY -> 0x10
            AcMode.COOL -> 0x18
            AcMode.AUTO -> 0x20
            AcMode.FAN -> 0x38
        }.toByte()
        bytes[7] = (state.temperatureC.coerceIn(16, 30) - 16).toByte()
        val fanVal = when (state.fanSpeed) {
            FanSpeed.AUTO -> 0x00
            FanSpeed.LOW -> 0x01
            FanSpeed.MEDIUM -> 0x03
            FanSpeed.HIGH -> 0x04
            FanSpeed.TURBO -> 0x05
        }
        val vaneVal = if (state.swingMode != SwingMode.OFF) 0x38 else 0x00
        bytes[9] = (fanVal or vaneVal or 0x40).toByte()
        bytes[14] = if (state.ecoMode) 0x02 else 0x00
        var sum = 0
        for (i in 0 until 17) sum += (bytes[i].toInt() and 0xFF)
        bytes[17] = (sum and 0xFF).toByte()
        return bytes
    }

    private fun buildPanasonicFrame(state: AcState, variant: Int): ByteArray {
        val bytes = ByteArray(19)
        bytes[0] = 0x02
        bytes[1] = 0x20
        bytes[2] = 0xE0.toByte()
        bytes[3] = 0x04
        bytes[4] = variant.toByte()
        val modeBits = when (state.mode) {
            AcMode.AUTO -> 0x00
            AcMode.DRY -> 0x20
            AcMode.COOL -> 0x30
            AcMode.HEAT -> 0x40
            AcMode.FAN -> 0x60
        }
        bytes[5] = (modeBits or if (state.isPowerOn) 0x01 else 0x00).toByte()
        bytes[6] = (state.temperatureC.coerceIn(16, 30) * 2).toByte()
        bytes[8] = when (state.fanSpeed) {
            FanSpeed.AUTO -> 0xA0.toByte()
            FanSpeed.LOW -> 0x30
            FanSpeed.MEDIUM -> 0x50
            FanSpeed.HIGH, FanSpeed.TURBO -> 0x70
        }
        bytes[13] = if (state.turboMode) 0x01 else if (state.sleepMode) 0x20 else 0x00
        var sum = 0
        for (i in 0 until 18) sum += (bytes[i].toInt() and 0xFF)
        bytes[18] = (sum and 0xFF).toByte()
        return bytes
    }

    private fun encodePanasonicPulses(frame2: ByteArray): IntArray {
        val headerFrame = byteArrayOf(0x02, 0x20, 0xE0.toByte(), 0x04, 0x00, 0x00, 0x00, 0x06)
        val out = ArrayList<Int>(460)
        for (frame in listOf(headerFrame, frame2)) {
            out.add(3500)
            out.add(1750)
            appendBytesLsb(out, frame, mark = 432, zeroSpace = 432, oneSpace = 1296)
            out.add(432)
            out.add(10000)
        }
        return out.toIntArray()
    }

    private fun buildMideaFrame(state: AcState, variant: Int): ByteArray {
        val b0 = (0xB2 + variant).toByte()
        val fanBits = if (!state.isPowerOn) 0x00 else when (state.fanSpeed) {
            FanSpeed.AUTO -> 0xBF
            FanSpeed.LOW -> 0x9F
            FanSpeed.MEDIUM -> 0x5F
            FanSpeed.HIGH, FanSpeed.TURBO -> 0x3F
        }
        val b1 = (fanBits and 0xFF).toByte()
        val tempMap = intArrayOf(
            0x00, 0x10, 0x30, 0x20, 0x60, 0x70, 0x50, 0x40,
            0xC0, 0xD0, 0x90, 0x80, 0xA0, 0xB0, 0xE0
        )
        val tempNibble = tempMap[(state.temperatureC.coerceIn(16, 30) - 16).coerceIn(0, 14)]
        val modeLow = if (!state.isPowerOn) 0x0B else when (state.mode) {
            AcMode.COOL -> 0x00
            AcMode.DRY -> 0x04
            AcMode.AUTO -> 0x08
            AcMode.HEAT -> 0x0C
            AcMode.FAN -> 0x04
        }
        val b2 = (tempNibble or modeLow).toByte()
        return byteArrayOf(
            b0, (b0.toInt() xor 0xFF).toByte(),
            b1, (b1.toInt() xor 0xFF).toByte(),
            b2, (b2.toInt() xor 0xFF).toByte()
        )
    }

    private fun buildGreeFrame(state: AcState, variant: Int): ByteArray {
        val bytes = ByteArray(8)
        val modeVal = when (state.mode) {
            AcMode.AUTO -> 0
            AcMode.COOL -> 1
            AcMode.DRY -> 2
            AcMode.FAN -> 3
            AcMode.HEAT -> 4
        }
        val powerBit = if (state.isPowerOn) 0x08 else 0x00
        val fanBits = when (state.fanSpeed) {
            FanSpeed.AUTO -> 0x00
            FanSpeed.LOW -> 0x10
            FanSpeed.MEDIUM -> 0x20
            FanSpeed.HIGH, FanSpeed.TURBO -> 0x30
        }
        val sleepBit = if (state.sleepMode) 0x80 else 0x00
        bytes[0] = (modeVal or powerBit or fanBits or sleepBit).toByte()
        bytes[1] = (state.temperatureC.coerceIn(16, 30) - 16).toByte()
        bytes[2] = ((if (state.turboMode) 0x10 else 0x00) or (if (state.ledDisplayOn) 0x20 else 0x00)).toByte()
        bytes[3] = (0x50 + variant).toByte()
        bytes[4] = if (state.swingMode != SwingMode.OFF) 0x01 else 0x00
        val checksum = ((bytes[0].toInt() and 0x0F) +
            (bytes[1].toInt() and 0x0F) +
            (bytes[2].toInt() and 0x0F) +
            (bytes[3].toInt() and 0x0F) +
            ((bytes[4].toInt() shr 4) and 0x0F) +
            ((bytes[5].toInt() shr 4) and 0x0F) +
            ((bytes[6].toInt() shr 4) and 0x0F) + 10) and 0x0F
        bytes[7] = (checksum shl 4).toByte()
        return bytes
    }

    private fun encodeGreePulses(bytes: ByteArray): IntArray {
        val out = ArrayList<Int>(160)
        out.add(9000)
        out.add(4500)
        appendBytesLsb(out, bytes.copyOfRange(0, 4), 620, 580, 1680)
        for (b in intArrayOf(0, 1, 0)) {
            out.add(620)
            out.add(if (b == 1) 1680 else 580)
        }
        out.add(620)
        out.add(20000)
        appendBytesLsb(out, bytes.copyOfRange(4, 8), 620, 580, 1680)
        out.add(620)
        out.add(20000)
        return out.toIntArray()
    }

    private fun buildHaierFrame(state: AcState, variant: Int): ByteArray {
        val bytes = ByteArray(13)
        bytes[0] = (0xA6 + variant).toByte()
        val tempBits = ((state.temperatureC.coerceIn(16, 30) - 16) shl 4)
        val swingBits = if (state.swingMode != SwingMode.OFF) 0x0C else 0x00
        bytes[1] = (tempBits or swingBits).toByte()
        bytes[4] = if (state.isPowerOn) 0x40 else 0x00
        bytes[7] = when (state.mode) {
            AcMode.AUTO -> 0x00
            AcMode.COOL -> 0x20
            AcMode.DRY -> 0x40
            AcMode.HEAT -> 0x80
            AcMode.FAN -> 0xC0
        }.toByte()
        var sum = 0
        for (i in 0 until 12) sum += (bytes[i].toInt() and 0xFF)
        bytes[12] = (sum and 0xFF).toByte()
        return bytes
    }

    private fun buildFujitsuFrame(state: AcState, variant: Int): ByteArray {
        val bytes = ByteArray(16)
        bytes[0] = 0x14
        bytes[1] = 0x63
        bytes[2] = 0x00
        bytes[3] = 0x10
        bytes[4] = (0x10 + variant).toByte()
        bytes[5] = 0xFE.toByte()
        bytes[6] = 0x09
        bytes[7] = 0x30
        val tempNibble = (state.temperatureC.coerceIn(16, 30) - 16) shl 4
        bytes[8] = (tempNibble or if (state.isPowerOn) 0x01 else 0x00).toByte()
        bytes[9] = when (state.mode) {
            AcMode.AUTO -> 0x00
            AcMode.COOL -> 0x01
            AcMode.DRY -> 0x02
            AcMode.FAN -> 0x03
            AcMode.HEAT -> 0x04
        }.toByte()
        bytes[10] = when (state.fanSpeed) {
            FanSpeed.AUTO -> 0x00
            FanSpeed.HIGH, FanSpeed.TURBO -> 0x01
            FanSpeed.MEDIUM -> 0x02
            FanSpeed.LOW -> 0x03
        }.toByte()
        var sum = 0
        for (i in 7 until 15) sum += (bytes[i].toInt() and 0xFF)
        bytes[15] = ((256 - (sum and 0xFF)) and 0xFF).toByte()
        return bytes
    }

    private fun buildHitachiFrame(state: AcState, variant: Int): ByteArray {
        val bytes = ByteArray(27)
        bytes[0] = 0x01
        bytes[1] = 0x10
        bytes[2] = 0x00
        bytes[3] = 0x40
        bytes[4] = (0xFF - variant).toByte()
        bytes[10] = (state.temperatureC.coerceIn(16, 30) shl 2).toByte()
        bytes[11] = (bytes[10].toInt() xor 0xFF).toByte()
        bytes[12] = when (state.mode) {
            AcMode.FAN -> 0x01
            AcMode.COOL -> 0x03
            AcMode.DRY -> 0x05
            AcMode.HEAT -> 0x06
            AcMode.AUTO -> 0x07
        }.toByte()
        bytes[13] = (bytes[12].toInt() xor 0xFF).toByte()
        bytes[26] = if (state.isPowerOn) 0xF1.toByte() else 0xE1.toByte()
        return bytes
    }

    private fun buildSharpFrame(state: AcState, variant: Int): ByteArray {
        val bytes = ByteArray(13)
        bytes[0] = 0xAA.toByte()
        bytes[1] = 0x5A
        bytes[2] = (0xCF + variant).toByte()
        bytes[3] = 0x10
        bytes[4] = (state.temperatureC.coerceIn(16, 30) - 17).coerceIn(0, 15).toByte()
        bytes[5] = if (state.isPowerOn) 0x11 else 0x21
        bytes[6] = when (state.mode) {
            AcMode.AUTO -> 0x00
            AcMode.HEAT -> 0x01
            AcMode.COOL -> 0x02
            AcMode.DRY -> 0x03
            AcMode.FAN -> 0x04
        }.toByte()
        var xorParity = 0
        for (i in 0 until 12) xorParity = xorParity xor (bytes[i].toInt() and 0xFF)
        bytes[12] = ((xorParity xor (xorParity shr 4)) and 0x0F).toByte()
        return bytes
    }

    private fun buildWhirlpoolFrame(state: AcState, variant: Int): ByteArray {
        val bytes = ByteArray(21)
        bytes[0] = 0x83.toByte()
        bytes[1] = (0x06 + variant).toByte()
        bytes[2] = if (state.isPowerOn) 0x04 else 0x00
        bytes[3] = ((state.temperatureC.coerceIn(16, 30) - 16) shl 4).toByte()
        bytes[4] = when (state.mode) {
            AcMode.HEAT -> 0x00
            AcMode.AUTO -> 0x01
            AcMode.COOL -> 0x02
            AcMode.DRY -> 0x03
            AcMode.FAN -> 0x04
        }.toByte()
        var xorSum = 0
        for (i in 0 until 20) xorSum = xorSum xor (bytes[i].toInt() and 0xFF)
        bytes[20] = xorSum.toByte()
        return bytes
    }

    private fun buildCoolixFrame(state: AcState, variant: Int): ByteArray {
        val b0 = (0xB2 + variant).toByte()
        val fanBits = if (!state.isPowerOn) 0x00 else when (state.fanSpeed) {
            FanSpeed.AUTO -> 0xBF
            FanSpeed.LOW -> 0x9F
            FanSpeed.MEDIUM -> 0x5F
            FanSpeed.HIGH, FanSpeed.TURBO -> 0x3F
        }
        val b1 = fanBits.toByte()
        val tempTable = intArrayOf(
            0x00, 0x10, 0x30, 0x20, 0x60, 0x70, 0x50, 0x40,
            0xC0, 0xD0, 0x90, 0x80, 0xA0, 0xB0, 0xE0
        )
        val tempNibble = tempTable[(state.temperatureC.coerceIn(16, 30) - 16).coerceIn(0, 14)]
        val modeLow = if (!state.isPowerOn) 0x0B else when (state.mode) {
            AcMode.COOL -> 0x00
            AcMode.DRY -> 0x04
            AcMode.AUTO -> 0x08
            AcMode.HEAT -> 0x0C
            AcMode.FAN -> 0x04
        }
        val b2 = (tempNibble or modeLow).toByte()
        return byteArrayOf(
            b0, (b0.toInt() xor 0xFF).toByte(),
            b1, (b1.toInt() xor 0xFF).toByte(),
            b2, (b2.toInt() xor 0xFF).toByte()
        )
    }

    private fun buildKelvinatorFrame(state: AcState, variant: Int): ByteArray {
        val bytes = ByteArray(16)
        val modeBits = when (state.mode) {
            AcMode.AUTO -> 0x00
            AcMode.COOL -> 0x01
            AcMode.DRY -> 0x02
            AcMode.FAN -> 0x03
            AcMode.HEAT -> 0x04
        }
        bytes[0] = (modeBits or (if (state.isPowerOn) 0x08 else 0x00) or ((state.fanSpeed.level.coerceAtMost(3)) shl 4)).toByte()
        bytes[1] = (state.temperatureC.coerceIn(16, 30) - 16).toByte()
        bytes[3] = (0x50 + variant).toByte()
        bytes[8] = bytes[0]
        bytes[9] = bytes[1]
        bytes[11] = (0x70 + variant).toByte()
        var sum1 = 0
        for (i in 0 until 7) sum1 += (bytes[i].toInt() and 0x0F)
        bytes[7] = (((sum1 + 10) and 0x0F) shl 4).toByte()
        var sum2 = 0
        for (i in 8 until 15) sum2 += (bytes[i].toInt() and 0x0F)
        bytes[15] = (((sum2 + 10) and 0x0F) shl 4).toByte()
        return bytes
    }

    private fun encodeKelvinatorPulses(bytes: ByteArray): IntArray {
        val out = ArrayList<Int>(260)
        for (blockStart in listOf(0, 8)) {
            out.add(9000)
            out.add(4500)
            appendBytesLsb(out, bytes.copyOfRange(blockStart, blockStart + 4), 620, 550, 1650)
            for (b in intArrayOf(0, 1, 0)) {
                out.add(620)
                out.add(if (b == 1) 1650 else 550)
            }
            out.add(620)
            out.add(19000)
            appendBytesLsb(out, bytes.copyOfRange(blockStart + 4, blockStart + 8), 620, 550, 1650)
            out.add(620)
            out.add(19000)
        }
        return out.toIntArray()
    }

    private fun buildToshibaAcFrame(state: AcState, variant: Int): ByteArray {
        val bytes = ByteArray(9)
        bytes[0] = (0xF2 + variant).toByte()
        bytes[1] = (bytes[0].toInt() xor 0xFF).toByte()
        bytes[2] = 0x03
        bytes[3] = 0xFC.toByte()
        bytes[4] = 0x01
        bytes[5] = ((state.temperatureC.coerceIn(17, 30) - 17) shl 4).toByte()
        val modeBits = when (state.mode) {
            AcMode.AUTO -> 0x00
            AcMode.COOL -> 0x01
            AcMode.DRY -> 0x02
            AcMode.HEAT -> 0x03
            AcMode.FAN -> 0x04
        }
        bytes[6] = (modeBits or if (state.isPowerOn) 0x00 else 0x07).toByte()
        var xor = 0
        for (i in 0 until 8) xor = xor xor (bytes[i].toInt() and 0xFF)
        bytes[8] = xor.toByte()
        return bytes
    }

    private fun buildCarrierAc64Frame(state: AcState, variant: Int): ByteArray {
        val bytes = ByteArray(8)
        bytes[0] = (0x4B + variant).toByte()
        bytes[1] = (bytes[0].toInt() xor 0xFF).toByte()
        bytes[2] = if (state.isPowerOn) 0x80.toByte() else 0x00
        bytes[3] = (state.temperatureC.coerceIn(16, 30) - 16).toByte()
        bytes[4] = when (state.mode) {
            AcMode.AUTO -> 0x00
            AcMode.COOL -> 0x01
            AcMode.DRY -> 0x02
            AcMode.FAN -> 0x03
            AcMode.HEAT -> 0x04
        }.toByte()
        bytes[5] = state.fanSpeed.level.toByte()
        var sum = 0
        for (i in 0 until 7) sum += (bytes[i].toInt() and 0xFF)
        bytes[7] = (sum and 0xFF).toByte()
        return bytes
    }

    private fun buildElectraAcFrame(state: AcState, variant: Int): ByteArray {
        val bytes = ByteArray(13)
        bytes[0] = (0xC3 + variant).toByte()
        bytes[1] = (((state.temperatureC.coerceIn(16, 30) - 8) shl 3) or if (state.swingMode != SwingMode.OFF) 0x07 else 0x00).toByte()
        bytes[4] = (state.fanSpeed.level shl 5).toByte()
        bytes[6] = when (state.mode) {
            AcMode.AUTO -> 0x00
            AcMode.COOL -> 0x20
            AcMode.DRY -> 0x40
            AcMode.HEAT -> 0x60
            AcMode.FAN -> 0xC0
        }.toByte()
        bytes[9] = if (state.isPowerOn) 0x20 else 0x00
        var sum = 0
        for (i in 0 until 12) sum += (bytes[i].toInt() and 0xFF)
        bytes[12] = (sum and 0xFF).toByte()
        return bytes
    }

    private fun buildArgoFrame(state: AcState, variant: Int): ByteArray {
        val bytes = ByteArray(12)
        bytes[0] = 0x35
        bytes[1] = (0xAF + variant).toByte()
        bytes[2] = (((state.temperatureC.coerceIn(16, 30) - 10) shl 3) or state.mode.ordinal).toByte()
        bytes[3] = ((state.fanSpeed.level shl 3) or if (state.isPowerOn) 0x20 else 0x00).toByte()
        var sum = 0
        for (i in 0 until 11) sum += (bytes[i].toInt() and 0xFF)
        bytes[11] = (sum and 0xFF).toByte()
        return bytes
    }

    private fun buildDelonghiFrame(state: AcState, variant: Int): ByteArray {
        val bytes = ByteArray(8)
        bytes[0] = 0x53
        bytes[1] = (0x01 + variant).toByte()
        bytes[2] = if (state.isPowerOn) 0x80.toByte() else 0x00
        bytes[3] = (state.temperatureC.coerceIn(16, 30) - 16).toByte()
        bytes[4] = state.mode.ordinal.toByte()
        bytes[5] = state.fanSpeed.level.toByte()
        var sum = 0
        for (i in 0 until 7) sum += (bytes[i].toInt() and 0xFF)
        bytes[7] = (sum and 0xFF).toByte()
        return bytes
    }

    private fun buildSanyoAcFrame(state: AcState, variant: Int): ByteArray {
        val bytes = ByteArray(9)
        bytes[0] = (0xFC + variant).toByte()
        bytes[1] = 0x03
        bytes[2] = state.temperatureC.coerceIn(16, 30).toByte()
        bytes[3] = ((if (state.isPowerOn) 0x80 else 0x00) or (state.mode.ordinal shl 4) or state.fanSpeed.level).toByte()
        var xor = 0
        for (i in 0 until 8) xor = xor xor (bytes[i].toInt() and 0xFF)
        bytes[8] = xor.toByte()
        return bytes
    }

    private fun buildVestelAcFrame(state: AcState, variant: Int): ByteArray {
        val bytes = ByteArray(7)
        bytes[0] = (0x20 + variant).toByte()
        bytes[1] = 0x01
        bytes[2] = if (state.isPowerOn) 0x0F else 0x00
        bytes[3] = ((state.temperatureC.coerceIn(16, 30) - 16) shl 4 or state.mode.ordinal).toByte()
        bytes[4] = state.fanSpeed.level.toByte()
        var sum = 0
        for (i in 0 until 6) sum += (bytes[i].toInt() and 0xFF)
        bytes[6] = (sum and 0xFF).toByte()
        return bytes
    }

    private fun buildBosch144Frame(state: AcState, variant: Int): ByteArray {
        val bytes = ByteArray(18)
        bytes[0] = (0xB2 + variant).toByte()
        bytes[1] = (bytes[0].toInt() xor 0xFF).toByte()
        bytes[2] = if (state.isPowerOn) 0xBF.toByte() else 0x7B
        bytes[3] = (bytes[2].toInt() xor 0xFF).toByte()
        bytes[4] = ((state.temperatureC.coerceIn(16, 30) - 16) shl 4 or state.mode.ordinal).toByte()
        bytes[5] = (bytes[4].toInt() xor 0xFF).toByte()
        var sum = 0
        for (i in 0 until 17) sum += (bytes[i].toInt() and 0xFF)
        bytes[17] = (sum and 0xFF).toByte()
        return bytes
    }

    private fun buildTrotecFrame(state: AcState, variant: Int): ByteArray {
        val bytes = ByteArray(9)
        bytes[0] = (0x12 + variant).toByte()
        bytes[1] = if (state.isPowerOn) 0x28 else 0x20
        bytes[2] = (state.temperatureC.coerceIn(16, 30) - 16).toByte()
        bytes[3] = ((state.mode.ordinal shl 4) or state.fanSpeed.level).toByte()
        var sum = 0
        for (i in 0 until 8) sum += (bytes[i].toInt() and 0xFF)
        bytes[8] = (sum and 0xFF).toByte()
        return bytes
    }

    private fun buildAmcorFrame(state: AcState, variant: Int): ByteArray {
        val bytes = ByteArray(8)
        bytes[0] = (0x01 + variant).toByte()
        bytes[1] = ((state.mode.ordinal shl 4) or state.fanSpeed.level).toByte()
        bytes[2] = state.temperatureC.coerceIn(16, 30).toByte()
        bytes[6] = if (state.isPowerOn) 0x10 else 0x00
        var sum = 0
        for (i in 0 until 7) sum += (bytes[i].toInt() and 0xFF)
        bytes[7] = (sum and 0xFF).toByte()
        return bytes
    }

    private fun buildMirageFrame(state: AcState, variant: Int): ByteArray {
        val bytes = ByteArray(15)
        bytes[0] = (0x56 + variant).toByte()
        bytes[1] = (state.temperatureC.coerceIn(16, 30) + 0x5C).toByte()
        bytes[4] = ((state.mode.ordinal shl 4) or state.fanSpeed.level).toByte()
        bytes[5] = if (state.isPowerOn) 0xC0.toByte() else 0x00
        var sum = 0
        for (i in 0 until 14) sum += (bytes[i].toInt() and 0xFF)
        bytes[14] = (sum and 0xFF).toByte()
        return bytes
    }

    private fun buildNecUniversalFrame(state: AcState, variant: Int): ByteArray {
        val addr = (0x40 + variant).toByte()
        val cmd = (((state.temperatureC.coerceIn(16, 30) - 16) shl 3) or
            (state.mode.ordinal and 0x07) or
            (if (state.isPowerOn) 0x80 else 0x00)).toByte()
        return byteArrayOf(
            addr,
            (addr.toInt() xor 0xFF).toByte(),
            cmd,
            (cmd.toInt() xor 0xFF).toByte()
        )
    }

    private fun encodePulseDistance(
        bytes: ByteArray,
        headerMark: Int,
        headerSpace: Int,
        bitMark: Int,
        zeroSpace: Int,
        oneSpace: Int,
        lsbFirst: Boolean,
        repeatGapUs: Int
    ): IntArray {
        val count = if (repeatGapUs > 0) 2 else 1
        val out = ArrayList<Int>((bytes.size * 16 + 4) * count)
        repeat(count) { idx ->
            out.add(headerMark)
            out.add(headerSpace)
            if (lsbFirst) {
                appendBytesLsb(out, bytes, bitMark, zeroSpace, oneSpace)
            } else {
                appendBytesMsb(out, bytes, bitMark, zeroSpace, oneSpace)
            }
            out.add(bitMark)
            out.add(if (idx == 0 && repeatGapUs > 0) repeatGapUs else 20000)
        }
        return out.toIntArray()
    }

    private fun appendBytesLsb(
        out: MutableList<Int>,
        bytes: ByteArray,
        mark: Int,
        zeroSpace: Int,
        oneSpace: Int
    ) {
        for (byte in bytes) {
            val v = byte.toInt() and 0xFF
            for (bit in 0 until 8) {
                out.add(mark)
                out.add(if (((v ushr bit) and 1) == 1) oneSpace else zeroSpace)
            }
        }
    }

    private fun appendBytesMsb(
        out: MutableList<Int>,
        bytes: ByteArray,
        mark: Int,
        zeroSpace: Int,
        oneSpace: Int
    ) {
        for (byte in bytes) {
            val v = byte.toInt() and 0xFF
            for (bit in 7 downTo 0) {
                out.add(mark)
                out.add(if (((v ushr bit) and 1) == 1) oneSpace else zeroSpace)
            }
        }
    }
}
