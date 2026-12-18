package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AcRepository
import com.example.data.NarieDatabase
import com.example.data.NariePreferences
import com.example.ir.AcBrandCatalog
import com.example.ir.IrController
import com.example.model.AcBrand
import com.example.model.AcCodeSet
import com.example.model.AcMode
import com.example.model.AcState
import com.example.model.AcUnit
import com.example.model.FanSpeed
import com.example.model.IrTransmissionResult
import com.example.model.ScanCandidate
import com.example.model.SwingMode
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

data class CodeScanState(
    val isOpen: Boolean = false,
    val scopeBrandId: String? = null,
    val candidates: List<ScanCandidate> = AcBrandCatalog.allScanCandidates,
    val currentIndex: Int = 0,
    val hasSentCurrent: Boolean = false,
    val isAutoScanning: Boolean = false,
    val lastScanTx: IrTransmissionResult? = null,
    val scanPulseCounter: Long = 0L
) {
    val currentCandidate: ScanCandidate?
        get() = candidates.getOrNull(currentIndex)
}

data class NarieUiState(
    val isLoading: Boolean = true,
    val units: List<AcUnit> = emptyList(),
    val activeUnit: AcUnit? = null,
    val preferences: NariePreferences = NariePreferences(),
    val hasIrBlaster: Boolean = false,
    val supportedFrequencies: String = "",
    val lastTransmission: IrTransmissionResult? = null,
    val irPulseCounter: Long = 0L,
    val brandSearchQuery: String = "",
    val filteredBrands: List<AcBrand> = AcBrandCatalog.brands,
    val scanState: CodeScanState = CodeScanState()
)

class NarieViewModel(application: Application) : AndroidViewModel(application) {

    private val database = NarieDatabase.getInstance(application)
    private val repository = AcRepository(database.acUnitDao(), application)
    private val irController = IrController(application)

    private val lastTransmission = MutableStateFlow<IrTransmissionResult?>(null)
    private val irPulseCounter = MutableStateFlow(0L)
    private val brandSearchQuery = MutableStateFlow("")
    private val isInitialized = MutableStateFlow(false)
    private val scanState = MutableStateFlow(CodeScanState())

    private var autoScanJob: Job? = null

    val uiState: StateFlow<NarieUiState> = combine(
        combine(
            repository.units,
            repository.preferences,
            lastTransmission,
            irPulseCounter
        ) { units, prefs, tx, pulse ->
            Quad(units, prefs, tx, pulse)
        },
        brandSearchQuery,
        isInitialized,
        scanState
    ) { core, query, ready, scan ->
        val units = core.first
        val prefs = core.second
        val tx = core.third
        val pulse = core.fourth

        val activeUnit = units.find { it.id == prefs.selectedUnitId } ?: units.firstOrNull()
        val trimmed = query.trim()
        val filtered = if (trimmed.isEmpty()) {
            AcBrandCatalog.brands
        } else {
            AcBrandCatalog.brands.filter { brand ->
                brand.name.contains(trimmed, ignoreCase = true) ||
                    brand.tagline.contains(trimmed, ignoreCase = true) ||
                    brand.aliases.any { it.contains(trimmed, ignoreCase = true) }
            }
        }

        NarieUiState(
            isLoading = !ready,
            units = units,
            activeUnit = activeUnit,
            preferences = prefs,
            hasIrBlaster = irController.hasIrBlaster,
            supportedFrequencies = irController.getSupportedFrequencySummary(),
            lastTransmission = tx,
            irPulseCounter = pulse,
            brandSearchQuery = query,
            filteredBrands = filtered,
            scanState = scan
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = NarieUiState(
            hasIrBlaster = irController.hasIrBlaster,
            supportedFrequencies = irController.getSupportedFrequencySummary()
        )
    )

    init {
        viewModelScope.launch {
            repository.ensureDefaultUnitIfEmpty()
            isInitialized.value = true
        }
    }

    fun updateBrandSearch(query: String) {
        brandSearchQuery.value = query
    }

    fun selectUnit(unitId: Long) {
        viewModelScope.launch {
            repository.setSelectedUnitId(unitId)
        }
    }

    fun togglePower() {
        mutateActiveState(
            actionLabel = "Power",
            isPowerToggle = true
        ) { current ->
            current.copy(isPowerOn = !current.isPowerOn)
        }
    }

    fun adjustTemperature(deltaC: Int) {
        mutateActiveState(actionLabel = if (deltaC > 0) "Temp +" else "Temp -") { current ->
            val nextTemp = (current.temperatureC + deltaC)
                .coerceIn(AcState.MIN_TEMP_C, AcState.MAX_TEMP_C)
            current.copy(
                isPowerOn = true,
                temperatureC = nextTemp
            )
        }
    }

    fun setTemperature(tempC: Int) {
        val clamped = tempC.coerceIn(AcState.MIN_TEMP_C, AcState.MAX_TEMP_C)
        val currentTemp = uiState.value.activeUnit?.state?.temperatureC
        if (currentTemp == clamped && uiState.value.activeUnit?.state?.isPowerOn == true) return
        mutateActiveState(actionLabel = "Set $clamped°C") { current ->
            current.copy(
                isPowerOn = true,
                temperatureC = clamped
            )
        }
    }

    fun setMode(mode: AcMode) {
        mutateActiveState(actionLabel = "Mode: ${mode.label}") { current ->
            current.copy(
                isPowerOn = true,
                mode = mode
            )
        }
    }

    fun cycleFanSpeed() {
        val all = FanSpeed.entries
        mutateActiveState(actionLabel = "Fan Speed") { current ->
            val next = all[(all.indexOf(current.fanSpeed) + 1) % all.size]
            current.copy(
                isPowerOn = true,
                fanSpeed = next,
                turboMode = next == FanSpeed.TURBO
            )
        }
    }

    fun cycleSwingMode() {
        val all = SwingMode.entries
        mutateActiveState(actionLabel = "Airflow Swing") { current ->
            val next = all[(all.indexOf(current.swingMode) + 1) % all.size]
            current.copy(
                isPowerOn = true,
                swingMode = next
            )
        }
    }

    fun toggleEcoMode() {
        mutateActiveState(actionLabel = "Eco Mode") { current ->
            val nextEco = !current.ecoMode
            current.copy(
                isPowerOn = true,
                ecoMode = nextEco,
                turboMode = if (nextEco) false else current.turboMode
            )
        }
    }

    fun toggleSleepMode() {
        mutateActiveState(actionLabel = "Sleep Mode") { current ->
            current.copy(
                isPowerOn = true,
                sleepMode = !current.sleepMode
            )
        }
    }

    fun toggleTurboMode() {
        mutateActiveState(actionLabel = "Turbo") { current ->
            val nextTurbo = !current.turboMode
            current.copy(
                isPowerOn = true,
                turboMode = nextTurbo,
                ecoMode = if (nextTurbo) false else current.ecoMode,
                fanSpeed = if (nextTurbo) FanSpeed.TURBO else FanSpeed.AUTO
            )
        }
    }

    fun cycleTimerHours() {
        val steps = listOf(0, 1, 2, 4, 8)
        mutateActiveState(actionLabel = "Timer") { current ->
            val idx = steps.indexOf(current.timerHours)
            val next = if (idx == -1) 1 else steps[(idx + 1) % steps.size]
            current.copy(
                isPowerOn = true,
                timerHours = next
            )
        }
    }

    fun toggleLedDisplay() {
        mutateActiveState(actionLabel = "Unit LED") { current ->
            current.copy(ledDisplayOn = !current.ledDisplayOn)
        }
    }

    fun switchActiveUnitCodeSet(codeSet: AcCodeSet) {
        val unit = uiState.value.activeUnit ?: return
        viewModelScope.launch {
            val updated = unit.copy(
                codeSetId = codeSet.id,
                codeSetName = codeSet.name,
                lastUsedEpochMs = System.currentTimeMillis()
            )
            repository.updateUnit(updated)
            transmitForUnit(updated, "Code Set: ${codeSet.name}", isPowerToggle = false)
        }
    }

    fun toggleFavorite(unit: AcUnit) {
        viewModelScope.launch {
            repository.updateUnit(unit.copy(isFavorite = !unit.isFavorite))
        }
    }

    fun renameUnit(unit: AcUnit, newName: String) {
        val cleaned = newName.trim()
        if (cleaned.isEmpty()) return
        viewModelScope.launch {
            repository.updateUnit(unit.copy(roomName = cleaned))
        }
    }

    fun deleteUnit(unitId: Long) {
        viewModelScope.launch {
            repository.deleteUnit(unitId)
        }
    }

    fun setUseFahrenheit(enabled: Boolean) {
        viewModelScope.launch {
            repository.setUseFahrenheit(enabled)
        }
    }

    fun setHapticFeedback(enabled: Boolean) {
        viewModelScope.launch {
            repository.setHapticFeedback(enabled)
        }
    }

    fun setGithubDownloadTarget(target: String) {
        viewModelScope.launch {
            repository.setGithubDownloadTarget(target)
        }
    }

    fun testBrandPowerSignal(brandId: String, codeSetId: String, testPowerOn: Boolean) {
        val codeSet = AcBrandCatalog.findCodeSet(brandId, codeSetId)
        val brand = AcBrandCatalog.findBrand(brandId)
        viewModelScope.launch {
            val testState = AcState(
                isPowerOn = testPowerOn,
                temperatureC = 22,
                mode = AcMode.COOL,
                fanSpeed = FanSpeed.AUTO
            )
            val result = irController.transmitState(
                codeSet = codeSet,
                state = testState,
                actionLabel = "Test ${brand.name} (${codeSet.name})",
                isPowerToggleEvent = true
            )
            lastTransmission.value = result
            irPulseCounter.update { it + 1 }
        }
    }

    fun addConfiguredUnit(roomName: String, brandId: String, codeSetId: String) {
        viewModelScope.launch {
            repository.addUnit(
                roomName = roomName,
                brandId = brandId,
                codeSetId = codeSetId
            )
        }
    }

    // --- Step-by-Step IR Code Scanner ---

    fun openCodeScanner(brandId: String? = null) {
        stopAutoScanInternal()
        val candidates = AcBrandCatalog.scanCandidatesFor(brandId)
        scanState.value = CodeScanState(
            isOpen = true,
            scopeBrandId = brandId,
            candidates = candidates,
            currentIndex = 0,
            hasSentCurrent = false,
            isAutoScanning = false,
            lastScanTx = null,
            scanPulseCounter = 0L
        )
    }

    fun closeCodeScanner() {
        stopAutoScanInternal()
        scanState.update { it.copy(isOpen = false, isAutoScanning = false) }
    }

    fun setScannerScopeBrand(brandId: String?) {
        stopAutoScanInternal()
        val candidates = AcBrandCatalog.scanCandidatesFor(brandId)
        scanState.update {
            it.copy(
                scopeBrandId = brandId,
                candidates = candidates,
                currentIndex = 0,
                hasSentCurrent = false,
                isAutoScanning = false
            )
        }
    }

    fun scanNextCode() {
        val current = scanState.value
        if (current.candidates.isEmpty()) return
        val nextIndex = if (!current.hasSentCurrent) {
            current.currentIndex
        } else {
            (current.currentIndex + 1) % current.candidates.size
        }
        transmitCandidateAt(nextIndex)
    }

    fun scanPreviousCode() {
        val current = scanState.value
        if (current.candidates.isEmpty()) return
        val prevIndex = if (current.currentIndex <= 0) {
            current.candidates.lastIndex
        } else {
            current.currentIndex - 1
        }
        transmitCandidateAt(prevIndex)
    }

    fun resendCurrentScanCode() {
        val current = scanState.value
        if (current.candidates.isEmpty()) return
        transmitCandidateAt(current.currentIndex)
    }

    fun toggleAutoScan() {
        if (scanState.value.isAutoScanning) {
            stopAutoScanInternal()
            scanState.update { it.copy(isAutoScanning = false) }
        } else {
            scanState.update { it.copy(isAutoScanning = true) }
            autoScanJob?.cancel()
            autoScanJob = viewModelScope.launch {
                while (isActive && scanState.value.isOpen && scanState.value.isAutoScanning) {
                    scanNextCode()
                    delay(1900L)
                }
            }
        }
    }

    fun confirmScannedCode(roomName: String, applyToActiveUnit: Boolean) {
        val candidate = scanState.value.currentCandidate ?: return
        stopAutoScanInternal()
        viewModelScope.launch {
            val active = uiState.value.activeUnit
            if (applyToActiveUnit && active != null) {
                val updated = active.copy(
                    brandId = candidate.brand.id,
                    brandName = candidate.brand.name,
                    codeSetId = candidate.codeSet.id,
                    codeSetName = candidate.codeSet.name,
                    lastUsedEpochMs = System.currentTimeMillis()
                )
                repository.updateUnit(updated)
            } else {
                repository.addUnit(
                    roomName = roomName.ifBlank { "${candidate.brand.name} Room" },
                    brandId = candidate.brand.id,
                    codeSetId = candidate.codeSet.id
                )
            }
            scanState.update { it.copy(isOpen = false, isAutoScanning = false) }
        }
    }

    private fun stopAutoScanInternal() {
        autoScanJob?.cancel()
        autoScanJob = null
    }

    private fun transmitCandidateAt(index: Int) {
        val candidates = scanState.value.candidates
        val candidate = candidates.getOrNull(index) ?: return
        scanState.update {
            it.copy(
                currentIndex = index,
                hasSentCurrent = true
            )
        }
        viewModelScope.launch {
            val testState = AcState(
                isPowerOn = true,
                temperatureC = 22,
                mode = AcMode.COOL,
                fanSpeed = FanSpeed.AUTO
            )
            val result = irController.transmitState(
                codeSet = candidate.codeSet,
                state = testState,
                actionLabel = "Scan ${candidate.brand.name} (${candidate.codeSet.name})",
                isPowerToggleEvent = true
            )
            lastTransmission.value = result
            irPulseCounter.update { it + 1 }
            scanState.update {
                it.copy(
                    lastScanTx = result,
                    scanPulseCounter = it.scanPulseCounter + 1
                )
            }
        }
    }

    private fun mutateActiveState(
        actionLabel: String,
        isPowerToggle: Boolean = false,
        transform: (AcState) -> AcState
    ) {
        val unit = uiState.value.activeUnit ?: return
        val nextState = transform(unit.state)
        val updatedUnit = unit.copy(
            state = nextState,
            lastUsedEpochMs = System.currentTimeMillis()
        )
        viewModelScope.launch {
            repository.updateUnit(updatedUnit)
            transmitForUnit(updatedUnit, actionLabel, isPowerToggle)
        }
    }

    private suspend fun transmitForUnit(
        unit: AcUnit,
        actionLabel: String,
        isPowerToggle: Boolean
    ) {
        val codeSet = AcBrandCatalog.findCodeSet(unit.brandId, unit.codeSetId)
        val result = irController.transmitState(
            codeSet = codeSet,
            state = unit.state,
            actionLabel = actionLabel,
            isPowerToggleEvent = isPowerToggle
        )
        lastTransmission.value = result
        irPulseCounter.update { it + 1 }
    }

    override fun onCleared() {
        stopAutoScanInternal()
        super.onCleared()
    }
}

private data class Quad<A, B, C, D>(
    val first: A,
    val second: B,
    val third: C,
    val fourth: D
)
