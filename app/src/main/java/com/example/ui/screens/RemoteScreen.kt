package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AcUnit
import androidx.compose.material.icons.outlined.Air
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Bedtime
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.Eco
import androidx.compose.material.icons.outlined.ExpandMore
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.LocalFireDepartment
import androidx.compose.material.icons.outlined.QrCode2
import androidx.compose.material.icons.outlined.Sensors
import androidx.compose.material.icons.outlined.SwapVert
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material.icons.outlined.WaterDrop
import androidx.compose.material.icons.rounded.AcUnit
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Air
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.ir.AcBrandCatalog
import com.example.model.AcCodeSet
import com.example.model.AcMode
import com.example.model.AcState
import com.example.model.AcUnit
import com.example.model.FanSpeed
import com.example.model.IrTransmissionResult
import com.example.ui.NarieUiState
import com.example.ui.components.ThermostatDialCard
import com.example.ui.theme.LocalClimatePalette

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RemoteScreen(
    uiState: NarieUiState,
    onSelectUnit: (Long) -> Unit,
    onTogglePower: () -> Unit,
    onSetTemperature: (Int) -> Unit,
    onAdjustTemperature: (Int) -> Unit,
    onSetMode: (AcMode) -> Unit,
    onCycleFanSpeed: () -> Unit,
    onCycleSwingMode: () -> Unit,
    onToggleEco: () -> Unit,
    onToggleSleep: () -> Unit,
    onToggleTurbo: () -> Unit,
    onCycleTimer: () -> Unit,
    onToggleLed: () -> Unit,
    onSwitchCodeSet: (AcCodeSet) -> Unit,
    onSetUseFahrenheit: (Boolean) -> Unit,
    onSetHapticFeedback: (Boolean) -> Unit,
    onOpenBrandsSetup: () -> Unit,
    onOpenCodeScanner: (String?) -> Unit,
    onOpenFullScreenQr: () -> Unit,
    modifier: Modifier = Modifier
) {
    val activeUnit = uiState.activeUnit
    val haptic = LocalHapticFeedback.current
    val hapticEnabled = uiState.preferences.hapticFeedback

    fun performHaptic() {
        if (hapticEnabled) {
            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
        }
    }

    var showDiagnosticsSheet by remember { mutableStateOf(false) }
    var showCodeSetSheet by remember { mutableStateOf(false) }

    if (activeUnit == null) {
        EmptyRemoteState(onOpenBrandsSetup = onOpenBrandsSetup, modifier = modifier)
        return
    }

    val palette = LocalClimatePalette.current
    val activeAccent = palette.accentFor(activeUnit.state.mode, activeUnit.state.isPowerOn)

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val isWide = maxWidth >= 700.dp

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(modifier = Modifier.widthIn(max = 960.dp)) {
                RemoteTopBar(
                    activeUnit = activeUnit,
                    allUnits = uiState.units,
                    hasIrBlaster = uiState.hasIrBlaster,
                    lastTransmission = uiState.lastTransmission,
                    onSelectUnit = onSelectUnit,
                    onOpenCodeSets = { showCodeSetSheet = true },
                    onOpenDiagnostics = { showDiagnosticsSheet = true },
                    onOpenBrandsSetup = onOpenBrandsSetup,
                    onOpenCodeScanner = { onOpenCodeScanner(activeUnit.brandId) },
                    onOpenFullScreenQr = onOpenFullScreenQr
                )

                Spacer(modifier = Modifier.height(14.dp))

                if (isWide) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(20.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        ThermostatDialCard(
                            state = activeUnit.state,
                            useFahrenheit = uiState.preferences.useFahrenheit,
                            irPulseCounter = uiState.irPulseCounter,
                            onSetTemperature = {
                                performHaptic()
                                onSetTemperature(it)
                            },
                            onAdjustTemperature = {
                                performHaptic()
                                onAdjustTemperature(it)
                            },
                            onTogglePower = {
                                performHaptic()
                                onTogglePower()
                            },
                            modifier = Modifier.weight(1f)
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            ModeSelectorRow(
                                currentMode = activeUnit.state.mode,
                                isPowerOn = activeUnit.state.isPowerOn,
                                onSelectMode = {
                                    performHaptic()
                                    onSetMode(it)
                                }
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            ControlDeckSection(
                                state = activeUnit.state,
                                accentColor = activeAccent,
                                onCycleFanSpeed = { performHaptic(); onCycleFanSpeed() },
                                onCycleSwingMode = { performHaptic(); onCycleSwingMode() },
                                onToggleEco = { performHaptic(); onToggleEco() },
                                onToggleSleep = { performHaptic(); onToggleSleep() },
                                onToggleTurbo = { performHaptic(); onToggleTurbo() },
                                onCycleTimer = { performHaptic(); onCycleTimer() },
                                onToggleLed = { performHaptic(); onToggleLed() }
                            )
                        }
                    }
                } else {
                    ThermostatDialCard(
                        state = activeUnit.state,
                        useFahrenheit = uiState.preferences.useFahrenheit,
                        irPulseCounter = uiState.irPulseCounter,
                        onSetTemperature = {
                            performHaptic()
                            onSetTemperature(it)
                        },
                        onAdjustTemperature = {
                            performHaptic()
                            onAdjustTemperature(it)
                        },
                        onTogglePower = {
                            performHaptic()
                            onTogglePower()
                        }
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    ModeSelectorRow(
                        currentMode = activeUnit.state.mode,
                        isPowerOn = activeUnit.state.isPowerOn,
                        onSelectMode = {
                            performHaptic()
                            onSetMode(it)
                        }
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    ControlDeckSection(
                        state = activeUnit.state,
                        accentColor = activeAccent,
                        onCycleFanSpeed = { performHaptic(); onCycleFanSpeed() },
                        onCycleSwingMode = { performHaptic(); onCycleSwingMode() },
                        onToggleEco = { performHaptic(); onToggleEco() },
                        onToggleSleep = { performHaptic(); onToggleSleep() },
                        onToggleTurbo = { performHaptic(); onToggleTurbo() },
                        onCycleTimer = { performHaptic(); onCycleTimer() },
                        onToggleLed = { performHaptic(); onToggleLed() }
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))
                IrStatusFooter(
                    hasIrBlaster = uiState.hasIrBlaster,
                    lastTransmission = uiState.lastTransmission,
                    onClick = { showDiagnosticsSheet = true }
                )
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }

    if (showCodeSetSheet) {
        val brand = AcBrandCatalog.findBrand(activeUnit.brandId)
        ModalBottomSheet(onDismissRequest = { showCodeSetSheet = false }) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 8.dp)
            ) {
                Text(
                    text = "${brand.name} IR Profiles",
                    style = MaterialTheme.typography.titleLarge
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "If your AC unit doesn't respond, switch to another code set for ${brand.name}.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(16.dp))
                brand.codeSets.forEach { codeSet ->
                    val selected = codeSet.id == activeUnit.codeSetId
                    Surface(
                        onClick = {
                            performHaptic()
                            onSwitchCodeSet(codeSet)
                            showCodeSetSheet = false
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        shape = RoundedCornerShape(18.dp),
                        color = if (selected) {
                            MaterialTheme.colorScheme.primaryContainer
                        } else {
                            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)
                        }
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = codeSet.name,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "${codeSet.description} • ${codeSet.carrierHz / 1000.0} kHz",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            if (selected) {
                                Icon(
                                    imageVector = Icons.Rounded.Check,
                                    contentDescription = "Active profile",
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }

    if (showDiagnosticsSheet) {
        ModalBottomSheet(onDismissRequest = { showDiagnosticsSheet = false }) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 8.dp)
            ) {
                Text(
                    text = "Remote & IR Diagnostics",
                    style = MaterialTheme.typography.titleLarge
                )
                Spacer(modifier = Modifier.height(16.dp))

                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text("Temperature Scale", style = MaterialTheme.typography.titleSmall)
                                Text(
                                    text = if (uiState.preferences.useFahrenheit) "Fahrenheit (°F)" else "Celsius (°C)",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Switch(
                                checked = uiState.preferences.useFahrenheit,
                                onCheckedChange = onSetUseFahrenheit
                            )
                        }
                        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text("Tactile Haptics", style = MaterialTheme.typography.titleSmall)
                                Text(
                                    text = "Subtle vibration on remote taps",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Switch(
                                checked = uiState.preferences.hapticFeedback,
                                onCheckedChange = onSetHapticFeedback
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Surface(
                    onClick = {
                        showDiagnosticsSheet = false
                        showCodeSetSheet = true
                    },
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Active Code Set", style = MaterialTheme.typography.titleSmall)
                            Text(
                                text = "${activeUnit.brandName} • ${activeUnit.codeSetName}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Text(
                            text = "Switch",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Hardware Emitter", style = MaterialTheme.typography.titleSmall)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (uiState.hasIrBlaster) {
                                "Active ConsumerIR • ${uiState.supportedFrequencies}"
                            } else {
                                "No built-in IR blaster detected on this device. Commands encode full protocol frames in Preview Mode."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        uiState.lastTransmission?.let { tx ->
                            Spacer(modifier = Modifier.height(12.dp))
                            Text("Last Encoded Frame", style = MaterialTheme.typography.labelMedium)
                            Text(
                                text = "${tx.protocolLabel} • ${tx.carrierHz} Hz • ${tx.pulseCount} pulses (${tx.durationMs} ms)",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = tx.frameHexPreview,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Surface(
                    onClick = {
                        showDiagnosticsSheet = false
                        onOpenFullScreenQr()
                    },
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("open_qr_button")
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.QrCode2,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text("GitHub APK Download QR", style = MaterialTheme.typography.titleSmall)
                                Text(
                                    text = "Show full-screen QR to share APK",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Text(
                            text = "Open",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
private fun RemoteTopBar(
    activeUnit: AcUnit,
    allUnits: List<AcUnit>,
    hasIrBlaster: Boolean,
    lastTransmission: IrTransmissionResult?,
    onSelectUnit: (Long) -> Unit,
    onOpenCodeSets: () -> Unit,
    onOpenDiagnostics: () -> Unit,
    onOpenBrandsSetup: () -> Unit,
    onOpenCodeScanner: () -> Unit,
    onOpenFullScreenQr: () -> Unit
) {
    var menuExpanded by remember { mutableStateOf(false) }
    val palette = LocalClimatePalette.current

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Box(modifier = Modifier.weight(1f)) {
            Surface(
                onClick = { menuExpanded = true },
                modifier = Modifier.testTag("room_switcher_button"),
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 1.dp
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .clip(CircleShape)
                            .background(
                                if (activeUnit.state.isPowerOn) palette.activeGreen
                                else MaterialTheme.colorScheme.outline
                            )
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f, fill = false)) {
                        Text(
                            text = activeUnit.roomName,
                            style = MaterialTheme.typography.titleMedium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "${activeUnit.brandName} • ${activeUnit.codeSetName}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(
                        imageVector = Icons.Outlined.ExpandMore,
                        contentDescription = "Switch AC room",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            DropdownMenu(
                expanded = menuExpanded,
                onDismissRequest = { menuExpanded = false }
            ) {
                allUnits.forEach { unit ->
                    DropdownMenuItem(
                        text = {
                            Column {
                                Text(unit.roomName, style = MaterialTheme.typography.titleSmall)
                                Text(
                                    "${unit.brandName} • ${unit.codeSetName}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        },
                        trailingIcon = {
                            if (unit.id == activeUnit.id) {
                                Icon(Icons.Rounded.Check, contentDescription = "Selected")
                            }
                        },
                        onClick = {
                            menuExpanded = false
                            onSelectUnit(unit.id)
                        }
                    )
                }
                HorizontalDivider()
                DropdownMenuItem(
                    text = { Text("Scan Codes One-by-One") },
                    leadingIcon = { Icon(Icons.Outlined.Sensors, contentDescription = null) },
                    onClick = {
                        menuExpanded = false
                        onOpenCodeScanner()
                    }
                )
                DropdownMenuItem(
                    text = { Text("Switch ${activeUnit.brandName} Code Set") },
                    leadingIcon = { Icon(Icons.Outlined.Tune, contentDescription = null) },
                    onClick = {
                        menuExpanded = false
                        onOpenCodeSets()
                    }
                )
                DropdownMenuItem(
                    text = { Text("Add New AC Unit") },
                    leadingIcon = { Icon(Icons.Rounded.Add, contentDescription = null) },
                    onClick = {
                        menuExpanded = false
                        onOpenBrandsSetup()
                    }
                )
                DropdownMenuItem(
                    text = { Text("APK Download QR Code") },
                    leadingIcon = { Icon(Icons.Outlined.QrCode2, contentDescription = null) },
                    onClick = {
                        menuExpanded = false
                        onOpenFullScreenQr()
                    }
                )
            }
        }

        Spacer(modifier = Modifier.width(8.dp))

        Surface(
            onClick = onOpenCodeScanner,
            modifier = Modifier
                .height(48.dp)
                .testTag("open_scanner_button"),
            shape = CircleShape,
            color = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Outlined.Sensors,
                    contentDescription = "Scan IR codes",
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Scan",
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }

        IconButton(
            onClick = onOpenDiagnostics,
            modifier = Modifier.testTag("diagnostics_button")
        ) {
            Icon(
                imageVector = Icons.Outlined.Tune,
                contentDescription = "IR diagnostics and settings",
                tint = if (hasIrBlaster) palette.activeGreen else MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun ModeSelectorRow(
    currentMode: AcMode,
    isPowerOn: Boolean,
    onSelectMode: (AcMode) -> Unit
) {
    val palette = LocalClimatePalette.current
    Surface(
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 1.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(6.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            AcMode.entries.forEach { mode ->
                val isSelected = isPowerOn && currentMode == mode
                val modeAccent = palette.accentFor(mode, true)
                val modeContainer = palette.containerFor(mode, true)
                val bgColor by animateColorAsState(
                    targetValue = if (isSelected) modeContainer else Color.Transparent,
                    animationSpec = tween(200),
                    label = "modeBg"
                )
                val fgColor by animateColorAsState(
                    targetValue = if (isSelected) modeAccent else MaterialTheme.colorScheme.onSurfaceVariant,
                    animationSpec = tween(200),
                    label = "modeFg"
                )

                Surface(
                    onClick = { onSelectMode(mode) },
                    modifier = Modifier
                        .weight(1f)
                        .height(60.dp)
                        .testTag("mode_${mode.name.lowercase()}"),
                    shape = RoundedCornerShape(18.dp),
                    color = bgColor
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = iconForMode(mode, isSelected),
                            contentDescription = mode.label,
                            tint = fgColor,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.height(3.dp))
                        Text(
                            text = mode.shortLabel,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            color = fgColor,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ControlDeckSection(
    state: AcState,
    accentColor: Color,
    onCycleFanSpeed: () -> Unit,
    onCycleSwingMode: () -> Unit,
    onToggleEco: () -> Unit,
    onToggleSleep: () -> Unit,
    onToggleTurbo: () -> Unit,
    onCycleTimer: () -> Unit,
    onToggleLed: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Primary 2-card row: Fan Speed & Swing
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Surface(
                onClick = onCycleFanSpeed,
                modifier = Modifier
                    .weight(1f)
                    .height(88.dp)
                    .testTag("fan_speed_card"),
                shape = RoundedCornerShape(22.dp),
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 1.dp
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Air,
                            contentDescription = null,
                            tint = accentColor,
                            modifier = Modifier.size(20.dp)
                        )
                        FanLevelBars(
                            speed = state.fanSpeed,
                            activeColor = if (state.isPowerOn) accentColor else MaterialTheme.colorScheme.outline
                        )
                    }
                    Column {
                        Text(
                            text = "Fan Speed",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = state.fanSpeed.label,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            Surface(
                onClick = onCycleSwingMode,
                modifier = Modifier
                    .weight(1f)
                    .height(88.dp)
                    .testTag("swing_mode_card"),
                shape = RoundedCornerShape(22.dp),
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 1.dp
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.SwapVert,
                            contentDescription = null,
                            tint = accentColor,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = "TAP TO CYCLE",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Column {
                        Text(
                            text = "Airflow Swing",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = state.swingMode.label,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        // Secondary 5-action feature strip
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            QuickFeatureTile(
                label = "Eco",
                icon = Icons.Outlined.Eco,
                active = state.isPowerOn && state.ecoMode,
                accentColor = accentColor,
                onClick = onToggleEco,
                modifier = Modifier
                    .weight(1f)
                    .testTag("eco_toggle")
            )
            QuickFeatureTile(
                label = "Sleep",
                icon = Icons.Outlined.Bedtime,
                active = state.isPowerOn && state.sleepMode,
                accentColor = accentColor,
                onClick = onToggleSleep,
                modifier = Modifier
                    .weight(1f)
                    .testTag("sleep_toggle")
            )
            QuickFeatureTile(
                label = "Turbo",
                icon = Icons.Outlined.Bolt,
                active = state.isPowerOn && state.turboMode,
                accentColor = accentColor,
                onClick = onToggleTurbo,
                modifier = Modifier
                    .weight(1f)
                    .testTag("turbo_toggle")
            )
            QuickFeatureTile(
                label = if (state.timerHours > 0) "${state.timerHours}h" else "Timer",
                icon = Icons.Outlined.Timer,
                active = state.isPowerOn && state.timerHours > 0,
                accentColor = accentColor,
                onClick = onCycleTimer,
                modifier = Modifier
                    .weight(1f)
                    .testTag("timer_toggle")
            )
            QuickFeatureTile(
                label = "LED",
                icon = Icons.Outlined.Lightbulb,
                active = state.ledDisplayOn,
                accentColor = accentColor,
                onClick = onToggleLed,
                modifier = Modifier
                    .weight(1f)
                    .testTag("led_toggle")
            )
        }
    }
}

@Composable
private fun QuickFeatureTile(
    label: String,
    icon: ImageVector,
    active: Boolean,
    accentColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        modifier = modifier.height(68.dp),
        shape = RoundedCornerShape(18.dp),
        color = if (active) accentColor.copy(alpha = 0.14f) else MaterialTheme.colorScheme.surface,
        tonalElevation = if (active) 0.dp else 1.dp,
        border = if (active) {
            androidx.compose.foundation.BorderStroke(1.dp, accentColor.copy(alpha = 0.45f))
        } else null
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = if (active) accentColor else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = if (active) FontWeight.Bold else FontWeight.Medium,
                color = if (active) accentColor else MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun FanLevelBars(speed: FanSpeed, activeColor: Color) {
    val activeBars = when (speed) {
        FanSpeed.AUTO -> 4
        FanSpeed.LOW -> 1
        FanSpeed.MEDIUM -> 2
        FanSpeed.HIGH -> 3
        FanSpeed.TURBO -> 4
    }
    Row(
        horizontalArrangement = Arrangement.spacedBy(3.dp),
        verticalAlignment = Alignment.Bottom
    ) {
        for (i in 1..4) {
            val h = (6 + i * 3).dp
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(h)
                    .clip(RoundedCornerShape(2.dp))
                    .background(
                        if (i <= activeBars) activeColor
                        else MaterialTheme.colorScheme.outlineVariant
                    )
            )
        }
    }
}

@Composable
private fun IrStatusFooter(
    hasIrBlaster: Boolean,
    lastTransmission: IrTransmissionResult?,
    onClick: () -> Unit
) {
    val palette = LocalClimatePalette.current
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .clip(CircleShape)
                        .background(if (hasIrBlaster) palette.activeGreen else palette.warningAmber)
                )
                Spacer(modifier = Modifier.width(8.dp))
                val summary = if (lastTransmission != null) {
                    "${lastTransmission.actionLabel} • ${lastTransmission.protocolLabel} (${lastTransmission.carrierHz / 1000} kHz)"
                } else if (hasIrBlaster) {
                    "IR Blaster Ready • Point top edge at AC unit"
                } else {
                    "Preview Mode (No IR blaster on device) • Tap for details"
                }
                Text(
                    text = summary,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Text(
                text = "Details",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
private fun EmptyRemoteState(
    onOpenBrandsSetup: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(32.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                imageVector = Icons.Outlined.AcUnit,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(56.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "No AC Unit Selected",
                style = MaterialTheme.typography.headlineMedium
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Choose your air conditioner brand to pair your first remote.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(20.dp))
            Surface(
                onClick = onOpenBrandsSetup,
                shape = CircleShape,
                color = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Text(
                    text = "Browse AC Brands",
                    style = MaterialTheme.typography.labelLarge,
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 14.dp)
                )
            }
        }
    }
}

private fun iconForMode(mode: AcMode, selected: Boolean): ImageVector = when (mode) {
    AcMode.COOL -> if (selected) Icons.Rounded.AcUnit else Icons.Outlined.AcUnit
    AcMode.HEAT -> if (selected) Icons.Rounded.LocalFireDepartment else Icons.Outlined.LocalFireDepartment
    AcMode.DRY -> if (selected) Icons.Rounded.WaterDrop else Icons.Outlined.WaterDrop
    AcMode.FAN -> if (selected) Icons.Rounded.Air else Icons.Outlined.Air
    AcMode.AUTO -> if (selected) Icons.Rounded.AutoAwesome else Icons.Outlined.AutoAwesome
}
