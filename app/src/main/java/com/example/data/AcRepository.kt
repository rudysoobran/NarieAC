package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.ir.AcBrandCatalog
import com.example.model.AcState
import com.example.model.AcUnit
import com.example.util.QrCodeGenerator
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.narieDataStore: DataStore<Preferences> by preferencesDataStore(name = "narie_prefs")

data class NariePreferences(
    val selectedUnitId: Long = 0L,
    val useFahrenheit: Boolean = false,
    val hapticFeedback: Boolean = true,
    val githubDownloadTarget: String = QrCodeGenerator.DEFAULT_GITHUB_REPO_URL
)

class AcRepository(
    private val dao: AcUnitDao,
    private val context: Context
) {
    private object Keys {
        val SELECTED_UNIT_ID = longPreferencesKey("selected_unit_id")
        val USE_FAHRENHEIT = booleanPreferencesKey("use_fahrenheit")
        val HAPTIC_FEEDBACK = booleanPreferencesKey("haptic_feedback")
        val GITHUB_DOWNLOAD_TARGET = stringPreferencesKey("github_download_target")
    }

    val units: Flow<List<AcUnit>> = dao.observeAllUnits().map { list ->
        list.map { it.toDomain() }
    }

    val preferences: Flow<NariePreferences> = context.narieDataStore.data.map { prefs ->
        NariePreferences(
            selectedUnitId = prefs[Keys.SELECTED_UNIT_ID] ?: 0L,
            useFahrenheit = prefs[Keys.USE_FAHRENHEIT] ?: false,
            hapticFeedback = prefs[Keys.HAPTIC_FEEDBACK] ?: true,
            githubDownloadTarget = prefs[Keys.GITHUB_DOWNLOAD_TARGET]
                ?.takeIf { it.isNotBlank() }
                ?: QrCodeGenerator.DEFAULT_GITHUB_REPO_URL
        )
    }

    suspend fun ensureDefaultUnitIfEmpty() {
        if (dao.getUnitCount() == 0) {
            val defaultBrand = AcBrandCatalog.findBrand("daikin")
            val defaultCodeSet = defaultBrand.codeSets.first()
            val id = dao.insertUnit(
                AcUnitEntity.fromDomain(
                    AcUnit(
                        roomName = "Living Room",
                        brandId = defaultBrand.id,
                        brandName = defaultBrand.name,
                        codeSetId = defaultCodeSet.id,
                        codeSetName = defaultCodeSet.name,
                        state = AcState(isPowerOn = true, temperatureC = 22),
                        isFavorite = true
                    )
                )
            )
            setSelectedUnitId(id)
        }
    }

    suspend fun addUnit(
        roomName: String,
        brandId: String,
        codeSetId: String
    ): Long {
        val brand = AcBrandCatalog.findBrand(brandId)
        val codeSet = AcBrandCatalog.findCodeSet(brandId, codeSetId)
        val id = dao.insertUnit(
            AcUnitEntity.fromDomain(
                AcUnit(
                    roomName = roomName.trim().ifBlank { "${brand.name} AC" },
                    brandId = brand.id,
                    brandName = brand.name,
                    codeSetId = codeSet.id,
                    codeSetName = codeSet.name,
                    state = AcState(isPowerOn = true, temperatureC = 22),
                    isFavorite = false,
                    lastUsedEpochMs = System.currentTimeMillis()
                )
            )
        )
        setSelectedUnitId(id)
        return id
    }

    suspend fun updateUnit(unit: AcUnit) {
        dao.updateUnit(AcUnitEntity.fromDomain(unit))
    }

    suspend fun deleteUnit(unitId: Long) {
        dao.deleteUnitById(unitId)
    }

    suspend fun setSelectedUnitId(unitId: Long) {
        context.narieDataStore.edit { prefs ->
            prefs[Keys.SELECTED_UNIT_ID] = unitId
        }
    }

    suspend fun setUseFahrenheit(enabled: Boolean) {
        context.narieDataStore.edit { prefs ->
            prefs[Keys.USE_FAHRENHEIT] = enabled
        }
    }

    suspend fun setHapticFeedback(enabled: Boolean) {
        context.narieDataStore.edit { prefs ->
            prefs[Keys.HAPTIC_FEEDBACK] = enabled
        }
    }

    suspend fun setGithubDownloadTarget(target: String) {
        context.narieDataStore.edit { prefs ->
            prefs[Keys.GITHUB_DOWNLOAD_TARGET] = target.trim()
        }
    }
}
