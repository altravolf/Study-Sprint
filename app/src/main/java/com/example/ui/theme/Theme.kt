package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val SscDarkColorScheme = darkColorScheme(
    primary = ElectricIndigo,
    onPrimary = PrimaryText,
    primaryContainer = IndigoMutedBg,
    onPrimaryContainer = IndigoBright,
    secondary = EmeraldAccent,
    onSecondary = ObsidianBg,
    secondaryContainer = EmeraldMutedBg,
    onSecondaryContainer = EmeraldAccent,
    tertiary = AmberAccent,
    onTertiary = ObsidianBg,
    tertiaryContainer = AmberMutedBg,
    onTertiaryContainer = AmberAccent,
    error = RoseAccent,
    onError = PrimaryText,
    errorContainer = RoseMutedBg,
    onErrorContainer = RoseAccent,
    background = ObsidianBg,
    onBackground = PrimaryText,
    surface = SurfaceCard,
    onSurface = PrimaryText,
    surfaceVariant = ElevatedSurface,
    onSurfaceVariant = MutedText,
    outline = SubtleBorder,
    outlineVariant = StrongBorder
)

val SscShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(20.dp)
)

@Composable
fun SscSprintTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = SscDarkColorScheme,
        typography = AppTypography,
        shapes = SscShapes,
        content = content
    )
}
