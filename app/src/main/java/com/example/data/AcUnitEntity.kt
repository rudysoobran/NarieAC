package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.ir.AcBrandCatalog
import com.example.model.AcMode
import com.example.model.AcState
import com.example.model.AcUnit
import com.example.model.FanSpeed
import com.example.model.SwingMode

@Entity(tableName = "ac_units")
data class AcUnitEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val roomName: String,
    val brandId: String,
    val brandName: String,
    val codeSetId: String,
    val codeSetName: String,
    val isPowerOn: Boolean,
    val temperatureC: Int,
    val modeName: String,
    val fanSpeedName: String,
    val swingModeName: String,
    val ecoMode: Boolean,
    val sleepMode: Boolean,
    val turboMode: Boolean,
    val timerHours: Int,
    val ledDisplayOn: Boolean,
    val isFavorite: Boolean,
    val lastUsedEpochMs: Long
) {
    fun toDomain(): AcUnit {
        val brand = AcBrandCatalog.findBrand(brandId)
        val codeSet = AcBrandCatalog.findCodeSet(brandId, codeSetId)
        return AcUnit(
            id = id,
            roomName = roomName,
            brandId = brand.id,
            brandName = brand.name,
            codeSetId = codeSet.id,
            codeSetName = codeSet.name,
            state = AcState(
                isPowerOn = isPowerOn,
                temperatureC = temperatureC.coerceIn(AcState.MIN_TEMP_C, AcState.MAX_TEMP_C),
                mode = AcMode.entries.find { it.name == modeName } ?: AcMode.COOL,
                fanSpeed = FanSpeed.entries.find { it.name == fanSpeedName } ?: FanSpeed.AUTO,
                swingMode = SwingMode.entries.find { it.name == swingModeName } ?: SwingMode.VERTICAL,
                ecoMode = ecoMode,
                sleepMode = sleepMode,
                turboMode = turboMode,
                timerHours = timerHours,
                ledDisplayOn = ledDisplayOn
            ),
            isFavorite = isFavorite,
            lastUsedEpochMs = lastUsedEpochMs
        )
    }

    companion object {
        fun fromDomain(unit: AcUnit): AcUnitEntity = AcUnitEntity(
            id = unit.id,
            roomName = unit.roomName,
            brandId = unit.brandId,
            brandName = unit.brandName,
            codeSetId = unit.codeSetId,
            codeSetName = unit.codeSetName,
            isPowerOn = unit.state.isPowerOn,
            temperatureC = unit.state.temperatureC,
            modeName = unit.state.mode.name,
            fanSpeedName = unit.state.fanSpeed.name,
            swingModeName = unit.state.swingMode.name,
            ecoMode = unit.state.ecoMode,
            sleepMode = unit.state.sleepMode,
            turboMode = unit.state.turboMode,
            timerHours = unit.state.timerHours,
            ledDisplayOn = unit.state.ledDisplayOn,
            isFavorite = unit.isFavorite,
            lastUsedEpochMs = unit.lastUsedEpochMs
        )
    }
}
