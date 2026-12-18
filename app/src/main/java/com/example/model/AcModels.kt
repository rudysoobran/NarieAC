package com.example.model

enum class AcMode(
    val label: String,
    val shortLabel: String,
    val supportsTemp: Boolean
) {
    COOL("Cool", "Cool", true),
    HEAT("Heat", "Heat", true),
    DRY("Dry", "Dry", true),
    FAN("Fan", "Fan", false),
    AUTO("Auto", "Auto", true)
}

enum class FanSpeed(val label: String, val level: Int) {
    AUTO("Auto", 0),
    LOW("Low", 1),
    MEDIUM("Med", 2),
    HIGH("High", 3),
    TURBO("Max", 4)
}

enum class SwingMode(val label: String) {
    OFF("Fixed"),
    VERTICAL("Vertical"),
    HORIZONTAL("Horiz"),
    BOTH("3D Auto")
}

enum class ProtocolFamily(val displayName: String) {
    DAIKIN("Daikin ARC"),
    LG("LG 28-bit"),
    SAMSUNG("Samsung AC"),
    MITSUBISHI("Mitsubishi 144-bit"),
    PANASONIC("Panasonic Kaseikyo"),
    MIDEA("Midea 48-bit"),
    GREE("Gree 64-bit"),
    HAIER("Haier 104-bit"),
    FUJITSU("Fujitsu General"),
    HITACHI("Hitachi 264-bit"),
    SHARP("Sharp 104-bit"),
    WHIRLPOOL("Whirlpool / Voltas"),
    COOLIX("Coolix 48-bit"),
    KELVINATOR("Kelvinator 128-bit"),
    TOSHIBA_AC("Toshiba 72-bit"),
    CARRIER_AC64("Carrier 64-bit"),
    ELECTRA_AC("Electra / AUX 104-bit"),
    ARGO("Argo 96-bit"),
    DELONGHI_AC("De'Longhi 64-bit"),
    SANYO_AC("Sanyo / Corona 72-bit"),
    VESTEL_AC("Vestel 56-bit"),
    BOSCH_144("Bosch 144-bit"),
    TROTEC("Trotec 72-bit"),
    AMCOR("Amcor 64-bit"),
    MIRAGE("Mirage 120-bit"),
    NEC_UNIVERSAL("Universal NEC-AC")
}

data class AcCodeSet(
    val id: String,
    val name: String,
    val description: String,
    val carrierHz: Int,
    val protocolFamily: ProtocolFamily,
    val variantIndex: Int = 0
)

data class AcBrand(
    val id: String,
    val name: String,
    val region: String,
    val tagline: String,
    val aliases: List<String>,
    val codeSets: List<AcCodeSet>
)

data class ScanCandidate(
    val brand: AcBrand,
    val codeSet: AcCodeSet,
    val globalIndex: Int
)

data class AcState(
    val isPowerOn: Boolean = false,
    val temperatureC: Int = 22,
    val mode: AcMode = AcMode.COOL,
    val fanSpeed: FanSpeed = FanSpeed.AUTO,
    val swingMode: SwingMode = SwingMode.VERTICAL,
    val ecoMode: Boolean = false,
    val sleepMode: Boolean = false,
    val turboMode: Boolean = false,
    val timerHours: Int = 0,
    val ledDisplayOn: Boolean = true
) {
    companion object {
        const val MIN_TEMP_C = 16
        const val MAX_TEMP_C = 30
    }
}

data class AcUnit(
    val id: Long = 0L,
    val roomName: String,
    val brandId: String,
    val brandName: String,
    val codeSetId: String,
    val codeSetName: String,
    val state: AcState = AcState(),
    val isFavorite: Boolean = false,
    val lastUsedEpochMs: Long = System.currentTimeMillis()
)

data class IrTransmissionResult(
    val success: Boolean,
    val hasHardwareBlaster: Boolean,
    val carrierHz: Int,
    val pulseCount: Int,
    val durationMs: Int,
    val protocolLabel: String,
    val frameHexPreview: String,
    val actionLabel: String,
    val timestampMs: Long = System.currentTimeMillis(),
    val errorMessage: String? = null
)

fun celsiusToFahrenheit(c: Int): Int = ((c * 9.0 / 5.0) + 32.0).toInt()
