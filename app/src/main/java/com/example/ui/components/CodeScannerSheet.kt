package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Pause
import androidx.compose.material.icons.outlined.PlayArrow
import androidx.compose.material.icons.outlined.Replay
import androidx.compose.material.icons.outlined.Sensors
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.SkipNext
import androidx.compose.material.icons.rounded.SkipPrevious
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.ir.AcBrandCatalog
import com.example.model.AcUnit
import com.example.ui.CodeScanState
import com.example.ui.theme.LocalClimatePalette

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun CodeScannerSheet(
    scanState: CodeScanState,
    activeUnit: AcUnit?,
    hasIrBlaster: Boolean,
    hapticEnabled: Boolean,
    onDismiss: () -> Unit,
    onScopeChange: (String?) -> Unit,
    onNextCode: () -> Unit,
    onPreviousCode: () -> Unit,
    onResendCode: () -> Unit,
    onToggleAutoScan: () -> Unit,
    onConfirmCode: (roomName: String, applyToActiveUnit: Boolean) -> Unit
) {
    if (!scanState.isOpen) return

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val haptic = LocalHapticFeedback.current
    val palette = LocalClimatePalette.current
    val candidate = scanState.currentCandidate

    var applyToActive by remember(scanState.isOpen, activeUnit?.id) {
        mutableStateOf(activeUnit != null)
    }
    var hasEditedRoomName by remember(scanState.isOpen) { mutableStateOf(false) }
    var roomNameDraft by remember(scanState.isOpen) {
        mutableStateOf(
            if (activeUnit != null) activeUnit.roomName
            else "${candidate?.brand?.name ?: "AC"} Room"
        )
    }

    LaunchedEffect(candidate?.brand?.id, applyToActive) {
        if (!hasEditedRoomName) {
            roomNameDraft = if (applyToActive && activeUnit != null) {
                activeUnit.roomName
            } else {
                "${candidate?.brand?.name ?: "AC"} Room"
            }
        }
    }

    val pulseScale = remember { Animatable(1f) }
    LaunchedEffect(scanState.scanPulseCounter) {
        if (scanState.scanPulseCounter > 0L) {
            pulseScale.snapTo(1.22f)
            pulseScale.animateTo(1f, tween(300, easing = FastOutSlowInEasing))
        }
    }

    fun pulseHaptic() {
        if (hapticEnabled) {
            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
        }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 4.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "IR Code Scanner",
                        style = MaterialTheme.typography.headlineMedium
                    )
                    Text(
                        text = "Point phone at AC & try codes one at a time until it beeps.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(onClick = onDismiss) {
                    Icon(Icons.Rounded.Close, contentDescription = "Close scanner")
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Scope filter chips: All Brands vs Active/Scoped Brand
            val scopedBrand = scanState.scopeBrandId?.let { AcBrandCatalog.findBrand(it) }
            val activeBrand = activeUnit?.let { AcBrandCatalog.findBrand(it.brandId) }
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                FilterChip(
                    selected = scanState.scopeBrandId == null,
                    onClick = { onScopeChange(null) },
                    label = { Text("All Brands (${AcBrandCatalog.allScanCandidates.size})") }
                )
                val brandOption = scopedBrand ?: activeBrand
                if (brandOption != null) {
                    FilterChip(
                        selected = scanState.scopeBrandId == brandOption.id,
                        onClick = { onScopeChange(brandOption.id) },
                        label = { Text("${brandOption.name} Only (${brandOption.codeSets.size})") }
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            val total = scanState.candidates.size.coerceAtLeast(1)
            val currentStep = (scanState.currentIndex + 1).coerceAtMost(total)
            val progress = currentStep.toFloat() / total.toFloat()

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Code $currentStep of $total",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = if (scanState.hasSentCurrent) {
                        if (hasIrBlaster) "IR Signal Sent" else "Preview Signal Encoded"
                    } else {
                        "Ready to test"
                    },
                    style = MaterialTheme.typography.labelSmall,
                    color = if (scanState.hasSentCurrent) palette.activeGreen else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(CircleShape)
            )

            Spacer(modifier = Modifier.height(14.dp))

            if (candidate != null) {
                val cardBg by animateColorAsState(
                    targetValue = if (scanState.hasSentCurrent) {
                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                    } else {
                        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)
                    },
                    label = "scanCardBg"
                )
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = cardBg,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = candidate.brand.name,
                                    style = MaterialTheme.typography.titleLarge,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = candidate.codeSet.name,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .size(42.dp)
                                    .scale(pulseScale.value)
                                    .clip(CircleShape)
                                    .background(
                                        if (scanState.hasSentCurrent) MaterialTheme.colorScheme.primary
                                        else MaterialTheme.colorScheme.surface
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Sensors,
                                    contentDescription = "Infrared status",
                                    tint = if (scanState.hasSentCurrent) {
                                        MaterialTheme.colorScheme.onPrimary
                                    } else {
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                    },
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "${candidate.codeSet.description} • ${candidate.codeSet.protocolFamily.displayName} • ${candidate.codeSet.carrierHz / 1000.0} kHz",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        scanState.lastScanTx?.let { tx ->
                            if (scanState.hasSentCurrent) {
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "${tx.pulseCount} pulses (${tx.durationMs} ms) • ${tx.frameHexPreview}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Primary One-at-a-Time Scan Button
            Button(
                onClick = {
                    pulseHaptic()
                    onNextCode()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .testTag("scan_next_code_button"),
                shape = CircleShape
            ) {
                Icon(
                    imageVector = Icons.Rounded.SkipNext,
                    contentDescription = null,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (!scanState.hasSentCurrent) {
                        "Send Code 1 of $total"
                    } else {
                        "Try Next Code (${if (currentStep >= total) 1 else currentStep + 1}/$total)"
                    },
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Step Back / Resend / Auto-Step Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        pulseHaptic()
                        onPreviousCode()
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("scan_prev_code_button")
                ) {
                    Icon(
                        Icons.Rounded.SkipPrevious,
                        contentDescription = "Previous code",
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Prev", maxLines = 1)
                }

                OutlinedButton(
                    onClick = {
                        pulseHaptic()
                        onResendCode()
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("scan_resend_code_button")
                ) {
                    Icon(
                        Icons.Outlined.Replay,
                        contentDescription = "Resend current code",
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Resend", maxLines = 1)
                }

                OutlinedButton(
                    onClick = {
                        pulseHaptic()
                        onToggleAutoScan()
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("scan_auto_toggle_button"),
                    colors = if (scanState.isAutoScanning) {
                        ButtonDefaults.outlinedButtonColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    } else {
                        ButtonDefaults.outlinedButtonColors()
                    }
                ) {
                    Icon(
                        imageVector = if (scanState.isAutoScanning) Icons.Outlined.Pause else Icons.Outlined.PlayArrow,
                        contentDescription = if (scanState.isAutoScanning) "Pause auto scan" else "Start auto scan",
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(if (scanState.isAutoScanning) "Pause" else "Auto", maxLines = 1)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Save / Confirm section
            if (activeUnit != null) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = applyToActive,
                        onClick = { applyToActive = true },
                        label = { Text("Update ${activeUnit.roomName}") }
                    )
                    FilterChip(
                        selected = !applyToActive,
                        onClick = { applyToActive = false },
                        label = { Text("Save as New Room") }
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
            }

            if (!applyToActive || activeUnit == null) {
                OutlinedTextField(
                    value = roomNameDraft,
                    onValueChange = {
                        hasEditedRoomName = true
                        roomNameDraft = it
                    },
                    label = { Text("Room Name") },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(10.dp))
            }

            Button(
                onClick = {
                    pulseHaptic()
                    onConfirmCode(roomNameDraft, applyToActive)
                },
                enabled = candidate != null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("scan_confirm_code_button"),
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            ) {
                Icon(Icons.Rounded.Check, contentDescription = null, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (applyToActive && activeUnit != null) {
                        "AC Responded • Apply to ${activeUnit.roomName}"
                    } else {
                        "AC Responded • Save New Room"
                    },
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
