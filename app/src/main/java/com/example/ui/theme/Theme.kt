package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.dp

val LocalSscColors = staticCompositionLocalOf { DarkSscColors }

object SscTheme {
    val colors: SscColors
        @Composable
        @ReadOnlyComposable
        get() = LocalSscColors.current
}

private val SscLightMaterialScheme = lightColorScheme(
    primary = LightSscColors.accent,
    onPrimary = LightSscColors.onAccent,
    primaryContainer = LightSscColors.accentSoft,
    onPrimaryContainer = LightSscColors.accentBright,
    secondary = LightSscColors.emerald,
    onSecondary = LightSscColors.onAccent,
    secondaryContainer = LightSscColors.emeraldSoft,
    onSecondaryContainer = LightSscColors.emerald,
    tertiary = LightSscColors.gold,
    onTertiary = LightSscColors.onAccent,
    tertiaryContainer = LightSscColors.goldSoft,
    onTertiaryContainer = LightSscColors.gold,
    error = LightSscColors.rose,
    onError = LightSscColors.onAccent,
    errorContainer = LightSscColors.roseSoft,
    onErrorContainer = LightSscColors.rose,
    background = LightSscColors.bg,
    onBackground = LightSscColors.textPrimary,
    surface = LightSscColors.surface,
    onSurface = LightSscColors.textPrimary,
    surfaceVariant = LightSscColors.surfaceElevated,
    onSurfaceVariant = LightSscColors.textMuted,
    outline = LightSscColors.border,
    outlineVariant = LightSscColors.borderStrong
)

private val SscDarkMaterialScheme = darkColorScheme(
    primary = DarkSscColors.accent,
    onPrimary = DarkSscColors.onAccent,
    primaryContainer = DarkSscColors.accentSoft,
    onPrimaryContainer = DarkSscColors.accentBright,
    secondary = DarkSscColors.emerald,
    onSecondary = DarkSscColors.bg,
    secondaryContainer = DarkSscColors.emeraldSoft,
    onSecondaryContainer = DarkSscColors.emerald,
    tertiary = DarkSscColors.gold,
    onTertiary = DarkSscColors.bg,
    tertiaryContainer = DarkSscColors.goldSoft,
    onTertiaryContainer = DarkSscColors.gold,
    error = DarkSscColors.rose,
    onError = DarkSscColors.onAccent,
    errorContainer = DarkSscColors.roseSoft,
    onErrorContainer = DarkSscColors.rose,
    background = DarkSscColors.bg,
    onBackground = DarkSscColors.textPrimary,
    surface = DarkSscColors.surface,
    onSurface = DarkSscColors.textPrimary,
    surfaceVariant = DarkSscColors.surfaceElevated,
    onSurfaceVariant = DarkSscColors.textMuted,
    outline = DarkSscColors.border,
    outlineVariant = DarkSscColors.borderStrong
)

val SscShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun SscSprintTheme(
    darkTheme: Boolean,
    content: @Composable () -> Unit
) {
    val palette = if (darkTheme) DarkSscColors else LightSscColors
    val m3Scheme = if (darkTheme) SscDarkMaterialScheme else SscLightMaterialScheme

    CompositionLocalProvider(LocalSscColors provides palette) {
        MaterialTheme(
            colorScheme = m3Scheme,
            typography = AppTypography,
            shapes = SscShapes,
            content = content
        )
    }
}
