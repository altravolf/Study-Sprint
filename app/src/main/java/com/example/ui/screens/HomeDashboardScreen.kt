package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Abc
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Functions
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.HistoryEdu
import androidx.compose.material.icons.filled.Percent
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Spellcheck
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.filled.Tag
import androidx.compose.material.icons.filled.ViewInAr
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.DrillId
import com.example.data.NavSection
import com.example.data.Subject
import com.example.ui.theme.AmberAccent
import com.example.ui.theme.AmberMutedBg
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.DimText
import com.example.ui.theme.ElectricIndigo
import com.example.ui.theme.ElevatedSurface
import com.example.ui.theme.EmeraldAccent
import com.example.ui.theme.EmeraldMutedBg
import com.example.ui.theme.IndigoBright
import com.example.ui.theme.IndigoMutedBg
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.MutedText
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.PrimaryText
import com.example.ui.theme.RoseAccent
import com.example.ui.theme.SubtleBorder
import com.example.ui.theme.SurfaceCard
import com.example.ui.theme.VioletAccent
import java.util.Locale

@Composable
fun HomeDashboardScreen(
    selectedSection: NavSection,
    bestTimes: Map<DrillId, Double>,
    totalFlashcardsCount: Int,
    onLaunchDrill: (DrillId) -> Unit,
    modifier: Modifier = Modifier
) {
    val visibleSubjects = when (selectedSection) {
        NavSection.HOME -> Subject.entries
        NavSection.QUANT -> listOf(Subject.QUANT)
        NavSection.REASONING -> listOf(Subject.REASONING)
        NavSection.ENGLISH -> listOf(Subject.ENGLISH)
        NavSection.GA -> listOf(Subject.GA)
        NavSection.FLASHCARDS -> listOf(Subject.FLASHCARDS)
    }

    BoxWithConstraints(modifier = modifier.fillMaxSize().background(ObsidianBg)) {
        val isWide = maxWidth >= 620.dp

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            item(key = "hero_banner") {
                DashboardHeroHeader(
                    selectedSection = selectedSection,
                    recordedDrills = bestTimes.size,
                    totalDrills = DrillId.entries.size,
                    totalFlashcardsCount = totalFlashcardsCount
                )
            }

            visibleSubjects.forEach { subject ->
                val drills = DrillId.entries.filter { it.subject == subject }
                item(key = "section_${subject.name}") {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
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
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun DashboardHeroHeader(
    selectedSection: NavSection,
    recordedDrills: Int,
    totalDrills: Int,
    totalFlashcardsCount: Int
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = SurfaceCard,
        border = BorderStroke(1.dp, SubtleBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            ElectricIndigo.copy(alpha = 0.14f),
                            Color.Transparent
                        )
                    )
                )
                .padding(16.dp)
        ) {
            Column {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = ElectricIndigo,
                            modifier = Modifier.size(30.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Default.Bolt,
                                    contentDescription = "SSC Sprint",
                                    tint = PrimaryText,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = if (selectedSection == NavSection.HOME) "SSC Sprint" else selectedSection.label,
                                style = MaterialTheme.typography.titleLarge,
                                color = PrimaryText
                            )
                            Text(
                                text = "CGL • CHSL • CPO Active Recall Engine",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 11.sp,
                                color = MutedText
                            )
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = ElevatedSurface,
                        border = BorderStroke(1.dp, SubtleBorder)
                    ) {
                        Text(
                            text = "$recordedDrills/$totalDrills TIMED",
                            fontFamily = JetBrainsMonoFontFamily,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = if (recordedDrills > 0) EmeraldAccent else MutedText,
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    HeroPill(text = "350ms Auto-Next", color = IndigoBright)
                    HeroPill(text = "3s / 5s Timers", color = AmberAccent)
                    HeroPill(text = "$totalFlashcardsCount Cards", color = EmeraldAccent)
                }
            }
        }
    }
}

@Composable
private fun HeroPill(text: String, color: Color) {
    Surface(
        shape = RoundedCornerShape(6.dp),
        color = ElevatedSurface,
        border = BorderStroke(1.dp, SubtleBorder)
    ) {
        Text(
            text = text,
            fontFamily = JetBrainsMonoFontFamily,
            fontSize = 10.sp,
            color = color,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}

@Composable
private fun SubjectSectionHeader(subject: Subject, count: Int) {
    val accent = subjectAccent(subject)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 2.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .background(accent, RoundedCornerShape(2.dp))
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = subject.label.uppercase(),
                fontFamily = JetBrainsMonoFontFamily,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryText,
                letterSpacing = 0.8.sp
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "· ${subject.tagline}",
                style = MaterialTheme.typography.bodySmall,
                color = DimText,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        Text(
            text = "$count",
            fontFamily = JetBrainsMonoFontFamily,
            fontSize = 11.sp,
            color = DimText
        )
    }
}

@Composable
private fun DrillLaunchCard(
    drill: DrillId,
    bestAvgSec: Double?,
    onLaunch: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accent = subjectAccent(drill.subject)
    Surface(
        onClick = onLaunch,
        shape = RoundedCornerShape(14.dp),
        color = SurfaceCard,
        border = BorderStroke(1.dp, SubtleBorder),
        modifier = modifier.testTag("launch_${drill.name.lowercase()}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = accent.copy(alpha = 0.14f),
                border = BorderStroke(1.dp, accent.copy(alpha = 0.35f)),
                modifier = Modifier.size(44.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = drillIcon(drill),
                        contentDescription = drill.title,
                        tint = accent,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = drill.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = PrimaryText,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f, fill = false)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Surface(
                        shape = RoundedCornerShape(4.dp),
                        color = ElevatedSurface,
                        border = BorderStroke(1.dp, SubtleBorder)
                    ) {
                        Text(
                            text = drill.badge,
                            fontFamily = JetBrainsMonoFontFamily,
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            color = MutedText,
                            modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(3.dp))

                Text(
                    text = drill.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MutedText,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(6.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    val bestText = when {
                        bestAvgSec == null -> "No best time yet"
                        drill == DrillId.MATCH_PAIR_BOARD ->
                            String.format(Locale.US, "Best board: %.1fs", bestAvgSec)
                        drill == DrillId.FLASHCARD_DECK ->
                            String.format(Locale.US, "Best pace: %.2fs/card", bestAvgSec)
                        else ->
                            String.format(Locale.US, "Best avg: %.2fs", bestAvgSec)
                    }
                    Surface(
                        shape = RoundedCornerShape(5.dp),
                        color = if (bestAvgSec != null) EmeraldMutedBg else ElevatedSurface
                    ) {
                        Text(
                            text = bestText,
                            fontFamily = JetBrainsMonoFontFamily,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Medium,
                            color = if (bestAvgSec != null) EmeraldAccent else DimText,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.width(10.dp))

            Surface(
                shape = RoundedCornerShape(9.dp),
                color = IndigoMutedBg,
                border = BorderStroke(1.dp, ElectricIndigo.copy(alpha = 0.5f))
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Launch",
                        style = MaterialTheme.typography.labelMedium,
                        color = IndigoBright,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.width(3.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "Launch ${drill.title}",
                        tint = IndigoBright,
                        modifier = Modifier.size(14.dp)
                    )
                }
            }
        }
    }
}

private fun subjectAccent(subject: Subject): Color = when (subject) {
    Subject.QUANT -> ElectricIndigo
    Subject.REASONING -> CyanAccent
    Subject.ENGLISH -> AmberAccent
    Subject.GA -> EmeraldAccent
    Subject.FLASHCARDS -> VioletAccent
}

private fun drillIcon(drill: DrillId): ImageVector = when (drill) {
    DrillId.CALC_CORE -> Icons.Default.Calculate
    DrillId.FRACTION_PERCENT -> Icons.Default.Percent
    DrillId.ALGEBRA_TRIG -> Icons.Default.Functions
    DrillId.DIVISIBILITY_BLITZ -> Icons.Default.Tag
    DrillId.ALPHABET_RANK -> Icons.Default.Abc
    DrillId.OPEN_DICE -> Icons.Default.ViewInAr
    DrillId.SPELLING_TRAP -> Icons.Default.Spellcheck
    DrillId.PREPOSITION_CLOZE -> Icons.Default.SwapHoriz
    DrillId.VOICE_NARRATION -> Icons.Default.RecordVoiceOver
    DrillId.MATCH_PAIR_BOARD -> Icons.Default.GridView
    DrillId.HISTORY_CHRONOLOGY -> Icons.Default.HistoryEdu
    DrillId.FLASHCARD_DECK -> Icons.Default.Style
}
