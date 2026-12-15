package com.example.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

enum class AppThemeMode(val label: String) {
    SYSTEM("Auto"),
    LIGHT("Light"),
    DARK("Dark")
}

@Immutable
data class SscColors(
    val isDark: Boolean,
    val bg: Color,
    val surface: Color,
    val surfaceElevated: Color,
    val surfaceGlass: Color,
    val border: Color,
    val borderStrong: Color,
    val cardSheen: Color,
    val textPrimary: Color,
    val textMuted: Color,
    val textDim: Color,
    val accent: Color,
    val accentBright: Color,
    val accentSoft: Color,
    val onAccent: Color,
    val gold: Color,
    val goldSoft: Color,
    val goldBorder: Color,
    val emerald: Color,
    val emeraldSoft: Color,
    val rose: Color,
    val roseSoft: Color,
    val subjectQuant: Color,
    val subjectReasoning: Color,
    val subjectEnglish: Color,
    val subjectGa: Color,
    val subjectFlashcards: Color
)

/**
 * Rich Editorial Light Mode — Warm Alabaster Ivory, Royal Sapphire & Burnished Gold
 */
val LightSscColors = SscColors(
    isDark = false,
    bg = Color(0xFFF6F3EC),
    surface = Color(0xFFFFFFFF),
    surfaceElevated = Color(0xFFEEEAE0),
    surfaceGlass = Color(0xCCFFFFFF),
    border = Color(0xFFE5DFD2),
    borderStrong = Color(0xFFD0C7B6),
    cardSheen = Color(0xFFFFFFFF),
    textPrimary = Color(0xFF141824),
    textMuted = Color(0xFF535A6E),
    textDim = Color(0xFF838A9E),
    accent = Color(0xFF2643D9),
    accentBright = Color(0xFF1C35B8),
    accentSoft = Color(0xFFE9EEFF),
    onAccent = Color(0xFFFFFFFF),
    gold = Color(0xFFA86F0C),
    goldSoft = Color(0xFFFBF2DC),
    goldBorder = Color(0xFFE6C885),
    emerald = Color(0xFF0B855C),
    emeraldSoft = Color(0xFFE2F6EE),
    rose = Color(0xFFCC2949),
    roseSoft = Color(0xFFFCE9EE),
    subjectQuant = Color(0xFF2643D9),
    subjectReasoning = Color(0xFF0A7E91),
    subjectEnglish = Color(0xFFA86F0C),
    subjectGa = Color(0xFF0B855C),
    subjectFlashcards = Color(0xFF743AD5)
)

/**
 * Rich Velvet Dark Mode — Deep Midnight Navy, Luminous Sapphire & Champagne Gold
 */
val DarkSscColors = SscColors(
    isDark = true,
    bg = Color(0xFF0B0E17),
    surface = Color(0xFF131826),
    surfaceElevated = Color(0xFF1B2236),
    surfaceGlass = Color(0xB8131826),
    border = Color(0xFF252D44),
    borderStrong = Color(0xFF394466),
    cardSheen = Color(0x1AFFFFFF),
    textPrimary = Color(0xFFF6F4EE),
    textMuted = Color(0xFFA2A9C2),
    textDim = Color(0xFF6B7390),
    accent = Color(0xFF5B7BFF),
    accentBright = Color(0xFF93AAFF),
    accentSoft = Color(0x2E5B7BFF),
    onAccent = Color(0xFFFFFFFF),
    gold = Color(0xFFEBB652),
    goldSoft = Color(0x28EBB652),
    goldBorder = Color(0x66EBB652),
    emerald = Color(0xFF2ED39F),
    emeraldSoft = Color(0x242ED39F),
    rose = Color(0xFFFB647D),
    roseSoft = Color(0x26FB647D),
    subjectQuant = Color(0xFF6986FF),
    subjectReasoning = Color(0xFF2AD2E8),
    subjectEnglish = Color(0xFFEBB652),
    subjectGa = Color(0xFF2ED39F),
    subjectFlashcards = Color(0xFFB380FF)
)
