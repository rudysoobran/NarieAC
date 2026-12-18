package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.PowerSettingsNew
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.AcMode
import com.example.model.AcState
import com.example.model.celsiusToFahrenheit
import com.example.ui.theme.LocalClimatePalette
import kotlin.math.PI
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

@Composable
fun ThermostatDialCard(
    state: AcState,
    useFahrenheit: Boolean,
    irPulseCounter: Long,
    onSetTemperature: (Int) -> Unit,
    onAdjustTemperature: (Int) -> Unit,
    onTogglePower: () -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalClimatePalette.current
    val targetAccent = palette.accentFor(state.mode, state.isPowerOn)
    val targetTint = palette.containerFor(state.mode, state.isPowerOn)

    val animatedAccent by animateColorAsState(
        targetValue = targetAccent,
        animationSpec = tween(durationMillis = 260),
        label = "dialAccent"
    )
    val animatedTint by animateColorAsState(
        targetValue = targetTint,
        animationSpec = tween(durationMillis = 260),
        label = "dialTint"
    )

    val tempRange = (AcState.MAX_TEMP_C - AcState.MIN_TEMP_C).toFloat()
    val rawProgress = ((state.temperatureC - AcState.MIN_TEMP_C) / tempRange).coerceIn(0f, 1f)
    val animatedProgress by animateFloatAsState(
        targetValue = if (state.isPowerOn) rawProgress else 0f,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "dialProgress"
    )

    val pulseAlpha = remember { Animatable(0f) }
    val pulseScale = remember { Animatable(0.88f) }

    LaunchedEffect(irPulseCounter) {
        if (irPulseCounter > 0L) {
            pulseAlpha.snapTo(0.55f)
            pulseScale.snapTo(0.92f)
            pulseAlpha.animateTo(0f, tween(520, easing = FastOutSlowInEasing))
        }
    }
    LaunchedEffect(irPulseCounter) {
        if (irPulseCounter > 0L) {
            pulseScale.animateTo(1.08f, tween(520, easing = FastOutSlowInEasing))
        }
    }

    val surfaceColor = MaterialTheme.colorScheme.surface
    val trackColor = MaterialTheme.colorScheme.surfaceVariant
    val outlineColor = MaterialTheme.colorScheme.outlineVariant
    val onSurfaceColor = MaterialTheme.colorScheme.onSurface
    val onSurfaceVariant = MaterialTheme.colorScheme.onSurfaceVariant

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(32.dp),
        color = surfaceColor,
        tonalElevation = 2.dp,
        shadowElevation = 1.dp
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            animatedTint.copy(alpha = if (state.isPowerOn) 0.45f else 0.16f),
                            surfaceColor
                        )
                    )
                )
                .padding(horizontal = 20.dp, vertical = 22.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Dial Container
                Box(
                    modifier = Modifier
                        .widthIn(max = 264.dp)
                        .fillMaxWidth(0.76f)
                        .aspectRatio(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(
                        modifier = Modifier
                            .fillMaxSize()
                            .pointerInput(state.mode) {
                                detectTapGestures { offset ->
                                    val temp = touchOffsetToTemp(
                                        offset = offset,
                                        width = size.width.toFloat(),
                                        height = size.height.toFloat()
                                    )
                                    if (temp != null) onSetTemperature(temp)
                                }
                            }
                            .pointerInput(state.mode) {
                                detectDragGestures { change, _ ->
                                    change.consume()
                                    val temp = touchOffsetToTemp(
                                        offset = change.position,
                                        width = size.width.toFloat(),
                                        height = size.height.toFloat()
                                    )
                                    if (temp != null) onSetTemperature(temp)
                                }
                            }
                    ) {
                        val strokeWidth = 14.dp.toPx()
                        val padding = strokeWidth / 2f + 12.dp.toPx()
                        val arcDiameter = size.minDimension - padding * 2f
                        val topLeft = Offset(
                            x = (size.width - arcDiameter) / 2f,
                            y = (size.height - arcDiameter) / 2f
                        )
                        val arcSize = Size(arcDiameter, arcDiameter)
                        val startAngle = 135f
                        val totalSweep = 270f

                        // IR transmit pulse halo
                        if (pulseAlpha.value > 0.01f) {
                            drawCircle(
                                color = animatedAccent.copy(alpha = pulseAlpha.value),
                                radius = (size.minDimension / 2f) * pulseScale.value,
                                style = Stroke(width = 3.dp.toPx())
                            )
                        }

                        // Subtle tick marks
                        val radius = arcDiameter / 2f
                        val center = Offset(size.width / 2f, size.height / 2f)
                        val tickSteps = AcState.MAX_TEMP_C - AcState.MIN_TEMP_C
                        for (i in 0..tickSteps) {
                            val fraction = i / tickSteps.toFloat()
                            val angleRad = ((startAngle + fraction * totalSweep) * PI / 180.0).toFloat()
                            val innerR = radius - 20.dp.toPx()
                            val outerR = radius - 14.dp.toPx()
                            val isActiveTick = state.isPowerOn && fraction <= animatedProgress + 0.01f
                            drawLine(
                                color = if (isActiveTick) {
                                    animatedAccent.copy(alpha = 0.85f)
                                } else {
                                    outlineColor.copy(alpha = 0.7f)
                                },
                                start = Offset(
                                    center.x + innerR * cos(angleRad),
                                    center.y + innerR * sin(angleRad)
                                ),
                                end = Offset(
                                    center.x + outerR * cos(angleRad),
                                    center.y + outerR * sin(angleRad)
                                ),
                                strokeWidth = if (i % 2 == 0) 2.dp.toPx() else 1.2.dp.toPx(),
                                cap = StrokeCap.Round
                            )
                        }

                        // Background Track Arc
                        drawArc(
                            color = trackColor,
                            startAngle = startAngle,
                            sweepAngle = totalSweep,
                            useCenter = false,
                            topLeft = topLeft,
                            size = arcSize,
                            style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                        )

                        // Active Temperature Sweep Arc
                        if (state.isPowerOn && animatedProgress > 0f) {
                            drawArc(
                                color = animatedAccent,
                                startAngle = startAngle,
                                sweepAngle = totalSweep * animatedProgress.coerceAtLeast(0.03f),
                                useCenter = false,
                                topLeft = topLeft,
                                size = arcSize,
                                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                            )

                            // Knob Indicator
                            val thumbAngleRad =
                                ((startAngle + totalSweep * animatedProgress) * PI / 180.0).toFloat()
                            val thumbCenter = Offset(
                                x = center.x + radius * cos(thumbAngleRad),
                                y = center.y + radius * sin(thumbAngleRad)
                            )
                            drawCircle(
                                color = Color.White,
                                radius = 7.dp.toPx(),
                                center = thumbCenter
                            )
                            drawCircle(
                                color = animatedAccent,
                                radius = 4.dp.toPx(),
                                center = thumbCenter
                            )
                        }
                    }

                    // Center Digital Readout
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(animatedTint)
                                .padding(horizontal = 12.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = if (state.isPowerOn) state.mode.label.uppercase() else "STANDBY",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = animatedAccent
                            )
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        val displayTemp = if (useFahrenheit) {
                            celsiusToFahrenheit(state.temperatureC)
                        } else {
                            state.temperatureC
                        }
                        val unitSymbol = if (useFahrenheit) "°F" else "°C"

                        if (state.isPowerOn && !state.mode.supportsTemp) {
                            Text(
                                text = "FAN",
                                style = MaterialTheme.typography.displayMedium,
                                color = onSurfaceColor
                            )
                            Text(
                                text = state.fanSpeed.label,
                                style = MaterialTheme.typography.bodyMedium,
                                color = onSurfaceVariant
                            )
                        } else {
                            Row(
                                verticalAlignment = Alignment.Top,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = if (state.isPowerOn) "$displayTemp" else "--",
                                    style = MaterialTheme.typography.displayLarge,
                                    color = if (state.isPowerOn) onSurfaceColor else onSurfaceVariant
                                )
                                Text(
                                    text = unitSymbol,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = if (state.isPowerOn) animatedAccent else onSurfaceVariant,
                                    modifier = Modifier.padding(top = 8.dp, start = 2.dp)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Tactile Stepper + Power Control Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    FilledIconButton(
                        onClick = { onAdjustTemperature(-1) },
                        enabled = !state.isPowerOn || state.temperatureC > AcState.MIN_TEMP_C,
                        modifier = Modifier
                            .size(56.dp)
                            .testTag("temp_down_button"),
                        colors = IconButtonDefaults.filledIconButtonColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant,
                            contentColor = MaterialTheme.colorScheme.onSurface
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Remove,
                            contentDescription = stringResource(R.string.temp_decrease),
                            modifier = Modifier.size(26.dp)
                        )
                    }

                    // Prominent Power Pill Button
                    val powerLabel = if (state.isPowerOn) {
                        stringResource(R.string.power_on)
                    } else {
                        stringResource(R.string.power_off)
                    }
                    Surface(
                        onClick = onTogglePower,
                        modifier = Modifier
                            .height(56.dp)
                            .widthIn(min = 128.dp)
                            .testTag("power_toggle_button")
                            .semantics { contentDescription = "Power $powerLabel" },
                        shape = CircleShape,
                        color = if (state.isPowerOn) animatedAccent else MaterialTheme.colorScheme.surfaceVariant,
                        contentColor = if (state.isPowerOn) Color.White else MaterialTheme.colorScheme.onSurface,
                        shadowElevation = if (state.isPowerOn) 4.dp else 0.dp
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 22.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.PowerSettingsNew,
                                contentDescription = stringResource(R.string.power_toggle),
                                modifier = Modifier.size(22.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = powerLabel,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    FilledIconButton(
                        onClick = { onAdjustTemperature(1) },
                        enabled = !state.isPowerOn || state.temperatureC < AcState.MAX_TEMP_C,
                        modifier = Modifier
                            .size(56.dp)
                            .testTag("temp_up_button"),
                        colors = IconButtonDefaults.filledIconButtonColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant,
                            contentColor = MaterialTheme.colorScheme.onSurface
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Add,
                            contentDescription = stringResource(R.string.temp_increase),
                            modifier = Modifier.size(26.dp)
                        )
                    }
                }
            }
        }
    }
}

private fun touchOffsetToTemp(offset: Offset, width: Float, height: Float): Int? {
    val cx = width / 2f
    val cy = height / 2f
    val dx = offset.x - cx
    val dy = offset.y - cy
    val dist = kotlin.math.hypot(dx, dy)
    val minR = (minOf(width, height) / 2f) * 0.45f
    if (dist < minR) return null

    var angle = (atan2(dy, dx) * 180.0 / PI).toFloat()
    if (angle < 0f) angle += 360f
    // Arc starts at 135 deg and sweeps 270 deg clockwise through 270 (top) to 45 deg
    val relative = (angle - 135f + 360f) % 360f
    if (relative > 285f) {
        return if (relative < 322.5f) AcState.MAX_TEMP_C else AcState.MIN_TEMP_C
    }
    val fraction = (relative / 270f).coerceIn(0f, 1f)
    return (AcState.MIN_TEMP_C + (fraction * (AcState.MAX_TEMP_C - AcState.MIN_TEMP_C)).roundToInt())
        .coerceIn(AcState.MIN_TEMP_C, AcState.MAX_TEMP_C)
}
