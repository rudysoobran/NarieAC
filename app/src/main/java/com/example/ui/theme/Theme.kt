package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import com.example.model.AcMode

private val DarkColorScheme = darkColorScheme(
    primary = ArcticPrimaryDark,
    onPrimary = ObsidianBackground,
    primaryContainer = ArcticPrimaryContainerDark,
    onPrimaryContainer = ArcticOnPrimaryContainerDark,
    secondary = DryAccentDark,
    onSecondary = ObsidianBackground,
    tertiary = HeatAccentDark,
    background = ObsidianBackground,
    onBackground = SnowInk,
    surface = CharcoalSurface,
    onSurface = SnowInk,
    surfaceVariant = DeepSlateVariant,
    onSurfaceVariant = CoolSilverInk,
    outline = NightOutline,
    outlineVariant = NightOutline,
    error = StatusDangerRed
)

private val LightColorScheme = lightColorScheme(
    primary = ArcticPrimaryLight,
    onPrimary = Color.White,
    primaryContainer = ArcticPrimaryContainerLight,
    onPrimaryContainer = ArcticOnPrimaryContainerLight,
    secondary = DryAccentLight,
    onSecondary = Color.White,
    tertiary = HeatAccentLight,
    background = FrostBackground,
    onBackground = SlateInk,
    surface = CeramicSurface,
    onSurface = SlateInk,
    surfaceVariant = MistSurfaceVariant,
    onSurfaceVariant = SlateSecondary,
    outline = HairlineOutline,
    outlineVariant = HairlineOutline,
    error = StatusDangerRed
)

@Immutable
data class ClimateAccentPalette(
    val isDark: Boolean,
    val coolAccent: Color,
    val coolContainer: Color,
    val heatAccent: Color,
    val heatContainer: Color,
    val dryAccent: Color,
    val dryContainer: Color,
    val fanAccent: Color,
    val fanContainer: Color,
    val autoAccent: Color,
    val autoContainer: Color,
    val standbyAccent: Color,
    val standbyContainer: Color,
    val activeGreen: Color,
    val warningAmber: Color
) {
    fun accentFor(mode: AcMode, isPowerOn: Boolean): Color {
        if (!isPowerOn) return standbyAccent
        return when (mode) {
            AcMode.COOL -> coolAccent
            AcMode.HEAT -> heatAccent
            AcMode.DRY -> dryAccent
            AcMode.FAN -> fanAccent
            AcMode.AUTO -> autoAccent
        }
    }

    fun containerFor(mode: AcMode, isPowerOn: Boolean): Color {
        if (!isPowerOn) return standbyContainer
        return when (mode) {
            AcMode.COOL -> coolContainer
            AcMode.HEAT -> heatContainer
            AcMode.DRY -> dryContainer
            AcMode.FAN -> fanContainer
            AcMode.AUTO -> autoContainer
        }
    }
}

private val LightClimatePalette = ClimateAccentPalette(
    isDark = false,
    coolAccent = CoolAccentLight,
    coolContainer = CoolTintLight,
    heatAccent = HeatAccentLight,
    heatContainer = HeatTintLight,
    dryAccent = DryAccentLight,
    dryContainer = DryTintLight,
    fanAccent = FanAccentLight,
    fanContainer = FanTintLight,
    autoAccent = AutoAccentLight,
    autoContainer = AutoTintLight,
    standbyAccent = StandbyAccentLight,
    standbyContainer = StandbyTintLight,
    activeGreen = StatusActiveGreen,
    warningAmber = StatusWarningAmber
)

private val DarkClimatePalette = ClimateAccentPalette(
    isDark = true,
    coolAccent = CoolAccentDark,
    coolContainer = CoolTintDark,
    heatAccent = HeatAccentDark,
    heatContainer = HeatTintDark,
    dryAccent = DryAccentDark,
    dryContainer = DryTintDark,
    fanAccent = FanAccentDark,
    fanContainer = FanTintDark,
    autoAccent = AutoAccentDark,
    autoContainer = AutoTintDark,
    standbyAccent = StandbyAccentDark,
    standbyContainer = StandbyTintDark,
    activeGreen = StatusActiveGreen,
    warningAmber = StatusWarningAmber
)

val LocalClimatePalette = staticCompositionLocalOf { LightClimatePalette }

@Composable
fun NarieAcTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    val climatePalette = if (darkTheme) DarkClimatePalette else LightClimatePalette

    CompositionLocalProvider(LocalClimatePalette provides climatePalette) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = NarieTypography,
            content = content
        )
    }
}
