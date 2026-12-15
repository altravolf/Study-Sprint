package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Abc
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.FindInPage
import androidx.compose.material.icons.filled.Functions
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.HistoryEdu
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Percent
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Spellcheck
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.filled.Tag
import androidx.compose.material.icons.filled.ViewInAr
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.DrillId
import com.example.data.NavSection
import com.example.data.Subject
import com.example.ui.components.CheatSheetHubModal
import com.example.ui.theme.FrauncesFontFamily
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.SscColors
import com.example.ui.theme.SscTheme
import java.util.Locale

@Composable
fun HomeDashboardScreen(
    selectedSection: NavSection,
    bestTimes: Map<DrillId, Double>,
    totalFlashcardsCount: Int,
    masteredFlashcardsCount: Int,
    isDark: Boolean,
    onToggleTheme: () -> Unit,
    onLaunchDrill: (DrillId) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = SscTheme.colors
    var showCheatSheetHub by remember { mutableStateOf(false) }

    val visibleSubjects = when (selectedSection) {
        NavSection.HOME -> Subject.entries
        NavSection.QUANT -> listOf(Subject.QUANT)
        NavSection.REASONING -> listOf(Subject.REASONING)
        NavSection.ENGLISH -> listOf(Subject.ENGLISH)
        NavSection.GA -> listOf(Subject.GA)
        NavSection.FLASHCARDS -> listOf(Subject.FLASHCARDS)
    }

    val initialCheatSubject = when (selectedSection) {
        NavSection.REASONING -> Subject.REASONING
        NavSection.ENGLISH -> Subject.ENGLISH
        NavSection.GA -> Subject.GA
        else -> Subject.QUANT
    }

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(colors.bg)
    ) {
        val isWide = maxWidth >= 620.dp

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 18.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(22.dp)
        ) {
            item(key = "top_brand_bar") {
                DashboardTopBar(
                    isDark = isDark,
                    onToggleTheme = onToggleTheme,
                    onOpenCheatSheets = { showCheatSheetHub = true }
                )
            }

            item(key = "hero_banner") {
                EditorialHeroCard(
                    selectedSection = selectedSection,
                    recordedDrills = bestTimes.size,
                    totalDrills = DrillId.entries.size,
                    masteredFlashcardsCount = masteredFlashcardsCount,
                    totalFlashcardsCount = totalFlashcardsCount,
                    isDark = isDark
                )
            }

            visibleSubjects.forEach { subject ->
                val drills = DrillId.entries.filter { it.subject == subject }
                item(key = "section_${subject.name}") {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        SubjectSectionHeader(subject = subject, count = drills.size)

                        if (isWide) {
                            drills.chunked(2).forEach { pair ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    pair.forEach { drill ->
                                        DrillLaunchCard(
                                            drill = drill,
                                            bestAvgSec = bestTimes[drill],
                                            onLaunch = { onLaunchDrill(drill) },
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                    if (pair.size == 1) {
                                        Spacer(modifier = Modifier.weight(1f))
                                    }
                                }
                            }
                        } else {
                            drills.forEach { drill ->
                                DrillLaunchCard(
                                    drill = drill,
                                    bestAvgSec = bestTimes[drill],
                                    onLaunch = { onLaunchDrill(drill) },
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                    }
                }
            }

            item(key = "bottom_spacer") {
                Spacer(modifier = Modifier.height(14.dp))
            }
        }
    }

    if (showCheatSheetHub) {
        CheatSheetHubModal(
            initialSubject = initialCheatSubject,
            onDismiss = { showCheatSheetHub = false }
        )
    }
}

@Composable
private fun DashboardTopBar(
    isDark: Boolean,
    onToggleTheme: () -> Unit,
    onOpenCheatSheets: () -> Unit
) {
    val colors = SscTheme.colors
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(11.dp))
                    .background(
                        Brush.linearGradient(
                            colors = listOf(colors.accent, colors.subjectFlashcards)
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Bolt,
                    contentDescription = "SSC Sprint",
                    tint = Color.White,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text(
                    text = "SSC Sprint",
                    fontFamily = FrauncesFontFamily,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = colors.textPrimary,
                    letterSpacing = (-0.3).sp
                )
                Text(
                    text = "CGL · CHSL · CPO",
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.textDim,
                    fontSize = 10.sp
                )
            }
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Instant Light / Dark Mode Switcher
            Surface(
                onClick = onToggleTheme,
                shape = CircleShape,
                color = colors.surface,
                border = BorderStroke(1.dp, colors.border),
                shadowElevation = if (isDark) 0.dp else 2.dp,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .size(42.dp)
                    .testTag("theme_toggle_button")
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = if (isDark) Icons.Default.LightMode else Icons.Default.DarkMode,
                        contentDescription = if (isDark) "Switch to light mode" else "Switch to dark mode",
                        tint = colors.gold,
                        modifier = Modifier.size(19.dp)
                    )
                }
            }

            // Gold-tinted Cheat Sheets pill
            Surface(
                onClick = onOpenCheatSheets,
                shape = RoundedCornerShape(12.dp),
                color = colors.goldSoft,
                border = BorderStroke(1.dp, colors.goldBorder),
                shadowElevation = if (isDark) 0.dp else 1.dp,
                modifier = Modifier
                    .height(42.dp)
                    .testTag("dashboard_cheat_sheets_button")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 13.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.MenuBook,
                        contentDescription = "Open Cheat Sheets Hub",
                        tint = colors.gold,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Cheat Sheets",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = colors.gold
                    )
                }
            }
        }
    }
}

@Composable
private fun EditorialHeroCard(
    selectedSection: NavSection,
    recordedDrills: Int,
    totalDrills: Int,
    masteredFlashcardsCount: Int,
    totalFlashcardsCount: Int,
    isDark: Boolean
) {
    val colors = SscTheme.colors
    val heroTitle = when (selectedSection) {
        NavSection.HOME -> "Sharpen your exam edge."
        NavSection.QUANT -> "Quantitative Aptitude"
        NavSection.REASONING -> "General Intelligence"
        NavSection.ENGLISH -> "English Comprehension"
        NavSection.GA -> "General Awareness"
        NavSection.FLASHCARDS -> "Active Recall Decks"
    }
    val heroSubtitle = when (selectedSection) {
        NavSection.HOME -> "Authentic Tier-1 & Tier-2 PYQs paired with instant shortcuts and calm pacing."
        NavSection.QUANT -> "Arithmetic, Geometry & high-yield formulas without trivial drills."
        NavSection.REASONING -> "Series, Coding-Decoding, Analogy & interactive 2D cube nets."
        NavSection.ENGLISH -> "Repeated error-spotting rules, cloze traps, voice & spellings."
        NavSection.GA -> "Polity, History chronology, Science & rapid 5×5 pair matching."
        NavSection.FLASHCARDS -> "3-tier spaced mastery with quick-skim revision lists."
    }

    Surface(
        shape = RoundedCornerShape(24.dp),
        color = colors.surface,
        border = BorderStroke(1.dp, colors.border),
        shadowElevation = if (isDark) 0.dp else 6.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
        ) {
            // Luxury silk & glass abstract artwork
            Image(
                painter = painterResource(
                    id = if (isDark) {
                        R.drawable.img_hero_dark_1797349837937
                    } else {
                        R.drawable.img_hero_light_1797349839196
                    }
                ),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.matchParentSize()
            )

            // Smooth readability scrim leaving sculptural art vivid on the right
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(
                        Brush.horizontalGradient(
                            0.0f to colors.surface.copy(alpha = if (isDark) 0.94f else 0.95f),
                            0.58f to colors.surface.copy(alpha = if (isDark) 0.80f else 0.82f),
                            1.0f to colors.surface.copy(alpha = if (isDark) 0.22f else 0.12f)
                        )
                    )
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 22.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = colors.accentSoft,
                    border = BorderStroke(1.dp, colors.accent.copy(alpha = 0.28f))
                ) {
                    Text(
                        text = if (selectedSection == NavSection.HOME) "CALM STOPWATCH · ZERO RUSH" else selectedSection.label.uppercase(),
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = colors.accentBright,
                        letterSpacing = 0.7.sp,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = heroTitle,
                    style = MaterialTheme.typography.headlineMedium,
                    color = colors.textPrimary,
                    modifier = Modifier.fillMaxWidth(0.84f)
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = heroSubtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.textMuted,
                    lineHeight = 19.sp,
                    modifier = Modifier.fillMaxWidth(0.82f)
                )

                Spacer(modifier = Modifier.height(18.dp))

                // 3 Glass Metric Tiles
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    HeroMetricTile(
                        value = "$recordedDrills/$totalDrills",
                        label = "Modules",
                        accent = colors.accentBright,
                        modifier = Modifier.weight(1f)
                    )
                    HeroMetricTile(
                        value = "$masteredFlashcardsCount/$totalFlashcardsCount",
                        label = "Mastered",
                        accent = colors.emerald,
                        modifier = Modifier.weight(1f)
                    )
                    HeroMetricTile(
                        value = "16",
                        label = "PYQ Banks",
                        accent = colors.gold,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
private fun HeroMetricTile(
    value: String,
    label: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    val colors = SscTheme.colors
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = colors.surfaceGlass,
        border = BorderStroke(1.dp, colors.border.copy(alpha = 0.9f)),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 11.dp, vertical = 10.dp)
        ) {
            Text(
                text = value,
                fontFamily = JetBrainsMonoFontFamily,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = accent,
                maxLines = 1
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                fontSize = 11.sp,
                color = colors.textMuted,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun SubjectSectionHeader(subject: Subject, count: Int) {
    val colors = SscTheme.colors
    val accent = subjectAccent(subject, colors)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 2.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(width = 4.dp, height = 18.dp)
                        .clip(RoundedCornerShape(99.dp))
                        .background(accent)
                )
                Spacer(modifier = Modifier.width(9.dp))
                Text(
                    text = subject.label,
                    fontFamily = FrauncesFontFamily,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.textPrimary
                )
            }
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subject.tagline,
                style = MaterialTheme.typography.bodySmall,
                color = colors.textMuted,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(start = 13.dp)
            )
        }

        Spacer(modifier = Modifier.width(8.dp))

        Surface(
            shape = RoundedCornerShape(999.dp),
            color = accent.copy(alpha = if (colors.isDark) 0.16f else 0.10f)
        ) {
            Text(
                text = "$count",
                fontFamily = JetBrainsMonoFontFamily,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = accent,
                modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
            )
        }
    }
}

@Composable
private fun DrillLaunchCard(
    drill: DrillId,
    bestAvgSec: Double?,
    onLaunch: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = SscTheme.colors
    val accent = subjectAccent(drill.subject, colors)
    val isPyq = drill.badge == "PYQ"

    Surface(
        onClick = onLaunch,
        shape = RoundedCornerShape(18.dp),
        color = colors.surface,
        border = BorderStroke(1.dp, colors.border),
        shadowElevation = if (colors.isDark) 0.dp else 3.dp,
        modifier = modifier.testTag("launch_${drill.name.lowercase()}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 15.dp, vertical = 15.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                accent.copy(alpha = if (colors.isDark) 0.24f else 0.16f),
                                accent.copy(alpha = if (colors.isDark) 0.08f else 0.05f)
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = drillIcon(drill),
                    contentDescription = drill.title,
                    tint = accent,
                    modifier = Modifier.size(23.dp)
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = drill.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = colors.textPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f, fill = false)
                    )
                    if (isPyq) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = colors.goldSoft,
                            border = BorderStroke(1.dp, colors.goldBorder)
                        ) {
                            Text(
                                text = "PYQ",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = colors.gold,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(3.dp))

                Text(
                    text = drill.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.textMuted,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    lineHeight = 17.sp
                )

                Spacer(modifier = Modifier.height(7.dp))

                val bestText = when {
                    bestAvgSec == null -> "Tap to practice"
                    drill == DrillId.MATCH_PAIR_BOARD ->
                        String.format(Locale.US, "Best board · %.1fs", bestAvgSec)
                    drill == DrillId.FLASHCARD_DECK ->
                        String.format(Locale.US, "Best pace · %.1fs/card", bestAvgSec)
                    else ->
                        String.format(Locale.US, "Best avg · %.1fs", bestAvgSec)
                }
                Text(
                    text = bestText,
                    fontFamily = if (bestAvgSec != null) JetBrainsMonoFontFamily else MaterialTheme.typography.labelSmall.fontFamily,
                    fontSize = 11.sp,
                    fontWeight = if (bestAvgSec != null) FontWeight.SemiBold else FontWeight.Medium,
                    color = if (bestAvgSec != null) colors.emerald else colors.textDim
                )
            }

            Spacer(modifier = Modifier.width(10.dp))

            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(colors.surfaceElevated),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    contentDescription = "Launch ${drill.title}",
                    tint = colors.textMuted,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

private fun subjectAccent(subject: Subject, colors: SscColors): Color = when (subject) {
    Subject.QUANT -> colors.subjectQuant
    Subject.REASONING -> colors.subjectReasoning
    Subject.ENGLISH -> colors.subjectEnglish
    Subject.GA -> colors.subjectGa
    Subject.FLASHCARDS -> colors.subjectFlashcards
}

private fun drillIcon(drill: DrillId): ImageVector = when (drill) {
    DrillId.QUANT_PYQ -> Icons.Default.School
    DrillId.CALC_CORE -> Icons.Default.Calculate
    DrillId.FRACTION_PERCENT -> Icons.Default.Percent
    DrillId.ALGEBRA_TRIG -> Icons.Default.Functions
    DrillId.DIVISIBILITY_BLITZ -> Icons.Default.Tag
    DrillId.REASONING_PYQ -> Icons.Default.Psychology
    DrillId.ALPHABET_RANK -> Icons.Default.Abc
    DrillId.OPEN_DICE -> Icons.Default.ViewInAr
    DrillId.ERROR_SPOTTING -> Icons.Default.FindInPage
    DrillId.SPELLING_TRAP -> Icons.Default.Spellcheck
    DrillId.PREPOSITION_CLOZE -> Icons.Default.SwapHoriz
    DrillId.VOICE_NARRATION -> Icons.Default.RecordVoiceOver
    DrillId.GA_PYQ -> Icons.Default.Public
    DrillId.MATCH_PAIR_BOARD -> Icons.Default.GridView
    DrillId.HISTORY_CHRONOLOGY -> Icons.Default.HistoryEdu
    DrillId.FLASHCARD_DECK -> Icons.Default.Style
}
