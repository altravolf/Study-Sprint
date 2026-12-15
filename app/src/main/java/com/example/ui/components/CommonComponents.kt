package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.Backspace
import androidx.compose.material.icons.automirrored.filled.KeyboardReturn
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.MissedItem
import com.example.data.SpeedTimer
import com.example.ui.HinglishUiState
import com.example.ui.theme.FrauncesFontFamily
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.SscTheme
import java.util.Locale

@Composable
fun DrillTopHeader(
    title: String,
    speedTimer: SpeedTimer?,
    onTimerChange: ((SpeedTimer) -> Unit)? = null,
    onOpenCheatSheet: (() -> Unit)? = null,
    canFinish: Boolean = false,
    onFinishSession: (() -> Unit)? = null,
    onBack: () -> Unit
) {
    val colors = SscTheme.colors
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                onClick = onBack,
                shape = CircleShape,
                color = colors.surface,
                border = BorderStroke(1.dp, colors.border),
                shadowElevation = if (colors.isDark) 0.dp else 2.dp,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .size(40.dp)
                    .testTag("drill_back_button")
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back to dashboard",
                        tint = colors.textPrimary,
                        modifier = Modifier.size(19.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(10.dp))

            Text(
                text = title,
                fontFamily = FrauncesFontFamily,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = colors.textPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )

            if (onOpenCheatSheet != null) {
                Spacer(modifier = Modifier.width(6.dp))
                Surface(
                    onClick = onOpenCheatSheet,
                    shape = RoundedCornerShape(10.dp),
                    color = colors.goldSoft,
                    border = BorderStroke(1.dp, colors.goldBorder),
                    modifier = Modifier.testTag("open_cheat_sheet_button")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.MenuBook,
                            contentDescription = "Open quick reference cheat sheet",
                            tint = colors.gold,
                            modifier = Modifier.size(15.dp)
                        )
                        Spacer(modifier = Modifier.width(5.dp))
                        Text(
                            text = "Notes",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = colors.gold
                        )
                    }
                }
            }

            if (canFinish && onFinishSession != null) {
                Spacer(modifier = Modifier.width(6.dp))
                Surface(
                    onClick = onFinishSession,
                    shape = RoundedCornerShape(10.dp),
                    color = colors.surface,
                    border = BorderStroke(1.dp, colors.border),
                    shadowElevation = if (colors.isDark) 0.dp else 1.dp,
                    modifier = Modifier.testTag("finish_session_button")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Flag,
                            contentDescription = "End session and review missed items",
                            tint = colors.accent,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(5.dp))
                        Text(
                            text = "Review",
                            style = MaterialTheme.typography.labelMedium,
                            color = colors.textPrimary
                        )
                    }
                }
            }
        }

        if (speedTimer != null && onTimerChange != null) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp)
                    .padding(bottom = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (speedTimer == SpeedTimer.OFF) "Calm Stopwatch" else "Relaxed Timer",
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Medium,
                    color = colors.textMuted
                )
                SpeedTimerSegmentedToggle(
                    selected = speedTimer,
                    onSelect = onTimerChange
                )
            }
        }
    }
}

@Composable
fun SpeedTimerSegmentedToggle(
    selected: SpeedTimer,
    onSelect: (SpeedTimer) -> Unit
) {
    val colors = SscTheme.colors
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = colors.surface,
        border = BorderStroke(1.dp, colors.border),
        shadowElevation = if (colors.isDark) 0.dp else 1.dp
    ) {
        Row(
            modifier = Modifier.padding(3.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            SpeedTimer.entries.forEach { option ->
                val isSelected = option == selected
                val bg by animateColorAsState(
                    targetValue = if (isSelected) colors.accent else Color.Transparent,
                    label = "timerBg"
                )
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(7.dp))
                        .background(bg)
                        .clickable { onSelect(option) }
                        .padding(horizontal = 9.dp, vertical = 5.dp)
                        .testTag("timer_toggle_${option.name.lowercase()}"),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = option.label,
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 11.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = if (isSelected) colors.onAccent else colors.textMuted
                    )
                }
            }
        }
    }
}

@Composable
fun LiveMetricsStrip(
    attempted: Int,
    correct: Int,
    streak: Int,
    avgSeconds: Double?,
    elapsedSec: Double,
    timerFraction: Float?,
    timerRemainingSec: Double?
) {
    val colors = SscTheme.colors
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 18.dp)
    ) {
        Surface(
            shape = RoundedCornerShape(12.dp),
            color = colors.surface,
            border = BorderStroke(1.dp, colors.border),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 9.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Timer,
                        contentDescription = "Elapsed or remaining time",
                        tint = when {
                            timerRemainingSec != null && timerRemainingSec <= 4.0 -> colors.rose
                            timerRemainingSec != null -> colors.gold
                            else -> colors.textMuted
                        },
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(5.dp))
                    Text(
                        text = if (timerRemainingSec != null) {
                            String.format(Locale.US, "%.1fs left", timerRemainingSec.coerceAtLeast(0.0))
                        } else {
                            String.format(Locale.US, "%.1fs", elapsedSec.coerceAtLeast(0.0))
                        },
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = when {
                            timerRemainingSec != null && timerRemainingSec <= 4.0 -> colors.rose
                            timerRemainingSec != null -> colors.gold
                            else -> colors.textPrimary
                        }
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Speed,
                        contentDescription = "Average pace",
                        tint = colors.accent,
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = avgSeconds?.let { String.format(Locale.US, "%.1fs avg", it) } ?: "— avg",
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 12.sp,
                        color = colors.textPrimary
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "$correct/$attempted",
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = colors.textMuted
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.LocalFireDepartment,
                        contentDescription = "Current streak",
                        tint = if (streak >= 3) colors.gold else colors.textDim,
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(3.dp))
                    Text(
                        text = "$streak",
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (streak >= 3) colors.gold else colors.textMuted
                    )
                }
            }
        }

        if (timerFraction != null) {
            Spacer(modifier = Modifier.height(6.dp))
            val animFrac by animateFloatAsState(
                targetValue = timerFraction.coerceIn(0f, 1f),
                animationSpec = tween(durationMillis = 80),
                label = "timerBar"
            )
            val barColor = when {
                animFrac < 0.2f -> colors.rose
                animFrac < 0.45f -> colors.gold
                else -> colors.accent
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
                    .clip(RoundedCornerShape(99.dp))
                    .background(colors.border)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(animFrac)
                        .height(4.dp)
                        .clip(RoundedCornerShape(99.dp))
                        .background(barColor)
                )
            }
        }
    }
}

@Composable
fun ShortcutFeedbackCard(
    isCorrect: Boolean,
    isTimedOut: Boolean,
    isHeld: Boolean,
    autoNextProgress: Float,
    correctAnswer: String,
    shortcut: String,
    solutionSteps: String,
    aiKey: String,
    aiPayload: String,
    hinglishState: HinglishUiState,
    cachedAiText: String?,
    onHold: () -> Unit,
    onRequestHinglish: (String, String) -> Unit,
    onNext: () -> Unit
) {
    val colors = SscTheme.colors
    val showFullDetails = !isCorrect || isHeld
    val cardBg = if (isCorrect) colors.emeraldSoft else colors.roseSoft
    val cardBorder = if (isCorrect) colors.emerald.copy(alpha = 0.5f) else colors.rose.copy(alpha = 0.5f)

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Surface(
            shape = RoundedCornerShape(18.dp),
            color = cardBg,
            border = BorderStroke(1.dp, cardBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = when {
                            isCorrect && isHeld -> "CORRECT · HELD TO READ"
                            isCorrect -> "CORRECT · EXAM SHORTCUT"
                            isTimedOut -> "TIME UP"
                            else -> "EXAM SHORTCUT"
                        },
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isCorrect) colors.emerald else colors.rose
                    )
                    if (!isCorrect) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = colors.emeraldSoft
                        ) {
                            Text(
                                text = "Ans: $correctAnswer",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = colors.emerald,
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(7.dp))

                Text(
                    text = shortcut,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.textPrimary,
                    lineHeight = 21.sp
                )

                if (isCorrect && !isHeld) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(4.dp)
                            .clip(RoundedCornerShape(99.dp))
                            .background(colors.border)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(autoNextProgress.coerceIn(0f, 1f))
                                .height(4.dp)
                                .clip(RoundedCornerShape(99.dp))
                                .background(colors.emerald)
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = onHold,
                            shape = RoundedCornerShape(11.dp),
                            border = BorderStroke(1.dp, colors.emerald.copy(alpha = 0.55f)),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
                            modifier = Modifier.weight(1f).testTag("hold_solution_button")
                        ) {
                            Icon(Icons.Default.Pause, contentDescription = null, tint = colors.emerald, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Hold & Read Steps", style = MaterialTheme.typography.labelMedium, color = colors.textPrimary)
                        }
                        Button(
                            onClick = onNext,
                            shape = RoundedCornerShape(11.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = colors.accent, contentColor = colors.onAccent),
                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                            modifier = Modifier.testTag("skip_next_button")
                        ) {
                            Text("Next", style = MaterialTheme.typography.labelMedium)
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(15.dp))
                        }
                    }
                }

                AnimatedVisibility(visible = showFullDetails) {
                    Column {
                        Spacer(modifier = Modifier.height(12.dp))
                        HorizontalDivider(color = colors.border)
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "STEP-BY-STEP SOLUTION",
                            fontFamily = JetBrainsMonoFontFamily,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = colors.accentBright
                        )
                        Spacer(modifier = Modifier.height(5.dp))
                        Text(
                            text = solutionSteps,
                            style = MaterialTheme.typography.bodyMedium,
                            color = colors.textPrimary,
                            lineHeight = 21.sp
                        )
                    }
                }
            }
        }

        if (showFullDetails) {
            HinglishTrickSection(
                itemKey = aiKey,
                itemPrompt = aiPayload,
                hinglishState = hinglishState,
                cachedText = cachedAiText,
                onRequestTrick = onRequestHinglish
            )

            Button(
                onClick = onNext,
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colors.accent,
                    contentColor = colors.onAccent
                ),
                contentPadding = PaddingValues(vertical = 15.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("drill_next_button")
            ) {
                Text("Next Question", style = MaterialTheme.typography.labelLarge)
                Spacer(modifier = Modifier.width(6.dp))
                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
            }
        }
    }
}

@Composable
fun HinglishTrickSection(
    itemKey: String,
    itemPrompt: String,
    hinglishState: HinglishUiState,
    cachedText: String?,
    onRequestTrick: (String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = SscTheme.colors
    val activeText: String?
    val isLoading: Boolean
    val isStreaming: Boolean
    val isFromCache: Boolean
    val errorMsg: String?

    when (hinglishState) {
        is HinglishUiState.Loading -> if (hinglishState.key == itemKey) {
            activeText = null; isLoading = true; isStreaming = false; isFromCache = false; errorMsg = null
        } else {
            activeText = cachedText; isLoading = false; isStreaming = false; isFromCache = cachedText != null; errorMsg = null
        }
        is HinglishUiState.Streaming -> if (hinglishState.key == itemKey) {
            activeText = hinglishState.text; isLoading = false; isStreaming = true; isFromCache = false; errorMsg = null
        } else {
            activeText = cachedText; isLoading = false; isStreaming = false; isFromCache = cachedText != null; errorMsg = null
        }
        is HinglishUiState.Success -> if (hinglishState.key == itemKey) {
            activeText = hinglishState.text; isLoading = false; isStreaming = false; isFromCache = hinglishState.fromCache; errorMsg = null
        } else {
            activeText = cachedText; isLoading = false; isStreaming = false; isFromCache = cachedText != null; errorMsg = null
        }
        is HinglishUiState.Error -> if (hinglishState.key == itemKey) {
            activeText = null; isLoading = false; isStreaming = false; isFromCache = false; errorMsg = hinglishState.message
        } else {
            activeText = cachedText; isLoading = false; isStreaming = false; isFromCache = cachedText != null; errorMsg = null
        }
        HinglishUiState.Idle -> {
            activeText = cachedText; isLoading = false; isStreaming = false; isFromCache = cachedText != null; errorMsg = null
        }
    }

    Column(modifier = modifier.fillMaxWidth()) {
        if (activeText == null && !isLoading) {
            OutlinedButton(
                onClick = { onRequestTrick(itemKey, itemPrompt) },
                shape = RoundedCornerShape(13.dp),
                border = BorderStroke(1.dp, colors.goldBorder),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = colors.goldSoft,
                    contentColor = colors.gold
                ),
                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .testTag("hinglish_trick_button")
            ) {
                Icon(
                    imageVector = Icons.Default.Bolt,
                    contentDescription = "Generate Hinglish trick",
                    tint = colors.gold,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Hinglish Memory Trick / Explain",
                    style = MaterialTheme.typography.labelLarge,
                    color = colors.textPrimary
                )
            }
        }

        AnimatedVisibility(
            visible = isLoading || activeText != null || errorMsg != null,
            enter = fadeIn() + expandVertically()
        ) {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = colors.surface,
                border = BorderStroke(
                    1.dp,
                    if (errorMsg != null) colors.rose.copy(alpha = 0.5f) else colors.goldBorder
                ),
                shadowElevation = if (colors.isDark) 0.dp else 2.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = if (activeText == null && !isLoading) 8.dp else 0.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Bolt,
                                contentDescription = null,
                                tint = colors.gold,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(modifier = Modifier.width(5.dp))
                            Text(
                                text = "HINGLISH TRICK",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = colors.gold
                            )
                        }
                        if (isFromCache) {
                            Text(
                                text = "CACHED",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 10.sp,
                                color = colors.emerald
                            )
                        } else if (isStreaming) {
                            Text(
                                text = "LIVE",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 10.sp,
                                color = colors.gold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(7.dp))

                    when {
                        isLoading -> {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(16.dp),
                                    strokeWidth = 2.dp,
                                    color = colors.accent
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = "Crafting a concise Hinglish memory hook...",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = colors.textMuted
                                )
                            }
                        }
                        errorMsg != null -> {
                            Text(
                                text = errorMsg,
                                style = MaterialTheme.typography.bodySmall,
                                color = colors.rose
                            )
                        }
                        activeText != null -> {
                            Text(
                                text = activeText,
                                style = MaterialTheme.typography.bodyMedium,
                                color = colors.textPrimary,
                                lineHeight = 21.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun NumericKeypad(
    currentInput: String,
    enabled: Boolean,
    onDigit: (String) -> Unit,
    onBackspace: () -> Unit,
    onSubmit: () -> Unit
) {
    val colors = SscTheme.colors
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Surface(
            shape = RoundedCornerShape(14.dp),
            color = colors.surface,
            border = BorderStroke(1.2.dp, if (currentInput.isNotEmpty()) colors.accent else colors.border),
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = currentInput.ifEmpty { "Type answer..." },
                    fontFamily = JetBrainsMonoFontFamily,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (currentInput.isNotEmpty()) colors.textPrimary else colors.textDim
                )
            }
        }

        val rows = listOf(
            listOf("1", "2", "3"),
            listOf("4", "5", "6"),
            listOf("7", "8", "9")
        )
        rows.forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                row.forEach { digit ->
                    Surface(
                        onClick = { if (enabled) onDigit(digit) },
                        shape = RoundedCornerShape(13.dp),
                        color = colors.surface,
                        border = BorderStroke(1.dp, colors.border),
                        shadowElevation = if (colors.isDark) 0.dp else 2.dp,
                        modifier = Modifier
                            .weight(1f)
                            .height(54.dp)
                            .testTag("keypad_$digit")
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = digit,
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = colors.textPrimary
                            )
                        }
                    }
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                onClick = { if (enabled) onBackspace() },
                shape = RoundedCornerShape(13.dp),
                color = colors.surfaceElevated,
                border = BorderStroke(1.dp, colors.border),
                modifier = Modifier
                    .weight(1f)
                    .height(54.dp)
                    .testTag("keypad_backspace")
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Backspace,
                        contentDescription = "Backspace",
                        tint = colors.textMuted
                    )
                }
            }
            Surface(
                onClick = { if (enabled) onDigit("0") },
                shape = RoundedCornerShape(13.dp),
                color = colors.surface,
                border = BorderStroke(1.dp, colors.border),
                shadowElevation = if (colors.isDark) 0.dp else 2.dp,
                modifier = Modifier
                    .weight(1f)
                    .height(54.dp)
                    .testTag("keypad_0")
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = "0",
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = colors.textPrimary
                    )
                }
            }
            Surface(
                onClick = { if (enabled && currentInput.isNotEmpty()) onSubmit() },
                shape = RoundedCornerShape(13.dp),
                color = if (currentInput.isNotEmpty()) colors.accent else colors.surfaceElevated,
                border = BorderStroke(1.dp, if (currentInput.isNotEmpty()) colors.accent else colors.border),
                modifier = Modifier
                    .weight(1f)
                    .height(54.dp)
                    .testTag("keypad_enter")
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardReturn,
                        contentDescription = "Submit answer",
                        tint = if (currentInput.isNotEmpty()) colors.onAccent else colors.textDim
                    )
                }
            }
        }
    }
}

@Composable
fun SessionMissedReview(
    drillTitle: String,
    attempted: Int,
    correct: Int,
    avgSeconds: Double?,
    missedItems: List<MissedItem>,
    hinglishState: HinglishUiState,
    aiCache: Map<String, String>,
    onRequestTrick: (String, String) -> Unit,
    onRestart: () -> Unit,
    onExit: () -> Unit
) {
    val colors = SscTheme.colors
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 18.dp, vertical = 12.dp)
    ) {
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = colors.surface,
            border = BorderStroke(1.dp, colors.border),
            shadowElevation = if (colors.isDark) 0.dp else 4.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "$drillTitle — Review",
                    fontFamily = FrauncesFontFamily,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.textPrimary
                )
                Spacer(modifier = Modifier.height(14.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    StatCell(
                        label = "ACCURACY",
                        value = if (attempted > 0) "${(correct * 100) / attempted}%" else "—",
                        accent = colors.emerald
                    )
                    StatCell(
                        label = "AVG PACE",
                        value = avgSeconds?.let { String.format(Locale.US, "%.1fs", it) } ?: "—",
                        accent = colors.accent
                    )
                    StatCell(
                        label = "MISSED",
                        value = "${missedItems.size}",
                        accent = if (missedItems.isEmpty()) colors.emerald else colors.rose
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (missedItems.isEmpty()) {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = colors.emeraldSoft,
                border = BorderStroke(1.dp, colors.emerald.copy(alpha = 0.45f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = null,
                        tint = colors.emerald,
                        modifier = Modifier.size(26.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "Clean Run — Zero Misses",
                            style = MaterialTheme.typography.titleMedium,
                            color = colors.emerald
                        )
                        Text(
                            text = "Every question solved cleanly. Try a 15s or 30s timed pace when ready.",
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.textPrimary
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.weight(1f))
        } else {
            Text(
                text = "MISSED ITEMS (${missedItems.size})",
                fontFamily = JetBrainsMonoFontFamily,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = colors.rose,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 12.dp)
            ) {
                itemsIndexed(missedItems) { idx, item ->
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = colors.surface,
                        border = BorderStroke(1.dp, colors.border),
                        shadowElevation = if (colors.isDark) 0.dp else 2.dp,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            item.examTag?.let { tag ->
                                Text(
                                    text = tag,
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = colors.gold,
                                    modifier = Modifier.padding(bottom = 4.dp)
                                )
                            }
                            Text(
                                text = item.prompt.replace("\n", " · "),
                                style = MaterialTheme.typography.titleSmall,
                                color = colors.textPrimary
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = colors.roseSoft
                                ) {
                                    Text(
                                        text = "You: ${item.userAnswer}",
                                        fontFamily = JetBrainsMonoFontFamily,
                                        fontSize = 11.sp,
                                        color = colors.rose,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = colors.emeraldSoft
                                ) {
                                    Text(
                                        text = "Ans: ${item.correctAnswer}",
                                        fontFamily = JetBrainsMonoFontFamily,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = colors.emerald,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Shortcut: ${item.shortcut}",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.SemiBold,
                                color = colors.accentBright
                            )
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = item.solutionSteps,
                                style = MaterialTheme.typography.bodySmall,
                                color = colors.textMuted,
                                lineHeight = 18.sp
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            HinglishTrickSection(
                                itemKey = "${item.aiKey}_rev_$idx",
                                itemPrompt = item.aiPayload,
                                hinglishState = hinglishState,
                                cachedText = aiCache[item.aiKey] ?: aiCache["${item.aiKey}_rev_$idx"],
                                onRequestTrick = { _, prompt -> onRequestTrick(item.aiKey, prompt) }
                            )
                        }
                    }
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedButton(
                onClick = onExit,
                shape = RoundedCornerShape(13.dp),
                border = BorderStroke(1.dp, colors.border),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = colors.textPrimary),
                modifier = Modifier
                    .weight(1f)
                    .height(50.dp)
                    .testTag("review_dashboard_button")
            ) {
                Icon(Icons.Default.Close, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Dashboard")
            }
            Button(
                onClick = onRestart,
                shape = RoundedCornerShape(13.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colors.accent,
                    contentColor = colors.onAccent
                ),
                modifier = Modifier
                    .weight(1f)
                    .height(50.dp)
                    .testTag("review_restart_button")
            ) {
                Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Practice Again")
            }
        }
    }
}

@Composable
private fun StatCell(label: String, value: String, accent: Color) {
    val colors = SscTheme.colors
    Column {
        Text(
            text = label,
            fontFamily = JetBrainsMonoFontFamily,
            fontSize = 10.sp,
            color = colors.textMuted
        )
        Spacer(modifier = Modifier.height(3.dp))
        Text(
            text = value,
            fontFamily = JetBrainsMonoFontFamily,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = accent
        )
    }
}

@Composable
fun ModeFilterChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = SscTheme.colors
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(10.dp),
        color = if (selected) colors.accentSoft else colors.surface,
        border = BorderStroke(1.dp, if (selected) colors.accent else colors.border),
        shadowElevation = if (!colors.isDark && !selected) 1.dp else 0.dp,
        modifier = modifier
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
            color = if (selected) colors.accentBright else colors.textMuted,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
        )
    }
}
