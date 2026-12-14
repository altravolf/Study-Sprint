package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Backspace
import androidx.compose.material.icons.automirrored.filled.KeyboardReturn
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import com.example.ui.theme.AmberAccent
import com.example.ui.theme.AmberMutedBg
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
import com.example.ui.theme.RoseMutedBg
import com.example.ui.theme.SubtleBorder
import com.example.ui.theme.SurfaceCard
import java.util.Locale

@Composable
fun DrillTopHeader(
    title: String,
    speedTimer: SpeedTimer?,
    onTimerChange: ((SpeedTimer) -> Unit)? = null,
    canFinish: Boolean = false,
    onFinishSession: (() -> Unit)? = null,
    onBack: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(
            onClick = onBack,
            modifier = Modifier
                .minimumInteractiveComponentSize()
                .testTag("drill_back_button")
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back to dashboard",
                tint = PrimaryText
            )
        }

        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = PrimaryText,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f)
        )

        if (speedTimer != null && onTimerChange != null) {
            SpeedTimerSegmentedToggle(
                selected = speedTimer,
                onSelect = onTimerChange
            )
        }

        if (canFinish && onFinishSession != null) {
            Spacer(modifier = Modifier.width(6.dp))
            Surface(
                onClick = onFinishSession,
                shape = RoundedCornerShape(8.dp),
                color = ElevatedSurface,
                border = BorderStroke(1.dp, SubtleBorder),
                modifier = Modifier.testTag("finish_session_button")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Flag,
                        contentDescription = "End session and review missed items",
                        tint = AmberAccent,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "End",
                        style = MaterialTheme.typography.labelMedium,
                        color = PrimaryText
                    )
                }
            }
        }
    }
}

@Composable
fun SpeedTimerSegmentedToggle(
    selected: SpeedTimer,
    onSelect: (SpeedTimer) -> Unit
) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = SurfaceCard,
        border = BorderStroke(1.dp, SubtleBorder)
    ) {
        Row(
            modifier = Modifier.padding(2.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            SpeedTimer.entries.forEach { option ->
                val isSelected = option == selected
                val bg by animateColorAsState(
                    targetValue = if (isSelected) ElectricIndigo else Color.Transparent,
                    label = "timerBg"
                )
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(bg)
                        .clickable { onSelect(option) }
                        .padding(horizontal = 8.dp, vertical = 6.dp)
                        .testTag("timer_toggle_${option.name.lowercase()}"),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = option.label,
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 11.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = if (isSelected) PrimaryText else MutedText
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
    timerFraction: Float?, // null if timer Off
    timerRemainingSec: Double?
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Avg Response Time
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Speed,
                    contentDescription = "Average response time",
                    tint = IndigoBright,
                    modifier = Modifier.size(15.dp)
                )
                Spacer(modifier = Modifier.width(5.dp))
                Text(
                    text = avgSeconds?.let { String.format(Locale.US, "%.2fs avg", it) } ?: "— avg",
                    fontFamily = JetBrainsMonoFontFamily,
                    fontSize = 12.sp,
                    color = PrimaryText,
                    fontWeight = FontWeight.SemiBold
                )
            }

            // Accuracy
            Text(
                text = "$correct/$attempted",
                fontFamily = JetBrainsMonoFontFamily,
                fontSize = 12.sp,
                color = MutedText
            )

            // Streak or Countdown
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (timerRemainingSec != null) {
                    Icon(
                        imageVector = Icons.Default.Timer,
                        contentDescription = "Remaining time",
                        tint = if (timerRemainingSec <= 1.2) RoseAccent else AmberAccent,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(3.dp))
                    Text(
                        text = String.format(Locale.US, "%.1fs", timerRemainingSec.coerceAtLeast(0.0)),
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (timerRemainingSec <= 1.2) RoseAccent else AmberAccent
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                }
                Icon(
                    imageVector = Icons.Default.LocalFireDepartment,
                    contentDescription = "Current streak",
                    tint = if (streak >= 3) AmberAccent else DimText,
                    modifier = Modifier.size(15.dp)
                )
                Spacer(modifier = Modifier.width(2.dp))
                Text(
                    text = "$streak",
                    fontFamily = JetBrainsMonoFontFamily,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (streak >= 3) AmberAccent else MutedText
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        if (timerFraction != null) {
            val animFrac by animateFloatAsState(
                targetValue = timerFraction.coerceIn(0f, 1f),
                animationSpec = tween(durationMillis = 60),
                label = "timerBar"
            )
            val barColor = when {
                animFrac < 0.3f -> RoseAccent
                animFrac < 0.6f -> AmberAccent
                else -> ElectricIndigo
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(3.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(SubtleBorder)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(animFrac)
                        .height(3.dp)
                        .background(barColor)
                )
            }
        } else {
            HorizontalDivider(color = SubtleBorder, thickness = 1.dp)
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
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.dp, ElectricIndigo.copy(alpha = 0.65f)),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = IndigoMutedBg,
                    contentColor = IndigoBright
                ),
                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .testTag("hinglish_trick_button")
            ) {
                Icon(
                    imageVector = Icons.Default.Bolt,
                    contentDescription = "Generate Hinglish trick",
                    tint = AmberAccent,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "⚡ Hinglish Trick / Explain",
                    style = MaterialTheme.typography.labelLarge,
                    color = PrimaryText
                )
            }
        }

        AnimatedVisibility(
            visible = isLoading || activeText != null || errorMsg != null,
            enter = fadeIn() + expandVertically()
        ) {
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = SurfaceCard,
                border = BorderStroke(
                    1.dp,
                    if (errorMsg != null) RoseAccent.copy(alpha = 0.5f) else ElectricIndigo.copy(alpha = 0.5f)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = if (activeText == null && !isLoading) 8.dp else 0.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Bolt,
                                contentDescription = null,
                                tint = AmberAccent,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "HINGLISH TRICK",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = IndigoBright
                            )
                        }
                        if (isFromCache) {
                            Text(
                                text = "CACHED",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 10.sp,
                                color = EmeraldAccent
                            )
                        } else if (isStreaming) {
                            Text(
                                text = "LIVE",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 10.sp,
                                color = AmberAccent
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    when {
                        isLoading -> {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(16.dp),
                                    strokeWidth = 2.dp,
                                    color = ElectricIndigo
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = "Cooking a 2-line exam hook...",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MutedText
                                )
                            }
                        }
                        errorMsg != null -> {
                            Text(
                                text = errorMsg,
                                style = MaterialTheme.typography.bodySmall,
                                color = RoseAccent
                            )
                        }
                        activeText != null -> {
                            Text(
                                text = activeText,
                                style = MaterialTheme.typography.bodyMedium,
                                color = PrimaryText,
                                lineHeight = 20.sp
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
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Input Display Bar
        Surface(
            shape = RoundedCornerShape(10.dp),
            color = SurfaceCard,
            border = BorderStroke(1.dp, if (currentInput.isNotEmpty()) ElectricIndigo else SubtleBorder),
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
                    color = if (currentInput.isNotEmpty()) PrimaryText else DimText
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
                        shape = RoundedCornerShape(10.dp),
                        color = ElevatedSurface,
                        border = BorderStroke(1.dp, SubtleBorder),
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp)
                            .testTag("keypad_$digit")
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = digit,
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = PrimaryText
                            )
                        }
                    }
                }
            }
        }

        // Bottom row: Backspace, 0, Enter
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                onClick = { if (enabled) onBackspace() },
                shape = RoundedCornerShape(10.dp),
                color = SurfaceCard,
                border = BorderStroke(1.dp, SubtleBorder),
                modifier = Modifier
                    .weight(1f)
                    .height(52.dp)
                    .testTag("keypad_backspace")
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Backspace,
                        contentDescription = "Backspace",
                        tint = MutedText
                    )
                }
            }
            Surface(
                onClick = { if (enabled) onDigit("0") },
                shape = RoundedCornerShape(10.dp),
                color = ElevatedSurface,
                border = BorderStroke(1.dp, SubtleBorder),
                modifier = Modifier
                    .weight(1f)
                    .height(52.dp)
                    .testTag("keypad_0")
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = "0",
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = PrimaryText
                    )
                }
            }
            Surface(
                onClick = { if (enabled && currentInput.isNotEmpty()) onSubmit() },
                shape = RoundedCornerShape(10.dp),
                color = if (currentInput.isNotEmpty()) ElectricIndigo else SurfaceCard,
                border = BorderStroke(1.dp, if (currentInput.isNotEmpty()) ElectricIndigo else SubtleBorder),
                modifier = Modifier
                    .weight(1f)
                    .height(52.dp)
                    .testTag("keypad_enter")
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardReturn,
                        contentDescription = "Submit answer",
                        tint = if (currentInput.isNotEmpty()) PrimaryText else DimText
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
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        // Summary Strip
        Surface(
            shape = RoundedCornerShape(14.dp),
            color = SurfaceCard,
            border = BorderStroke(1.dp, SubtleBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "$drillTitle — Session Complete",
                    style = MaterialTheme.typography.titleMedium,
                    color = PrimaryText
                )
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    StatCell(
                        label = "ACCURACY",
                        value = if (attempted > 0) "${(correct * 100) / attempted}%" else "—",
                        accent = EmeraldAccent
                    )
                    StatCell(
                        label = "AVG SPEED",
                        value = avgSeconds?.let { String.format(Locale.US, "%.2fs", it) } ?: "—",
                        accent = IndigoBright
                    )
                    StatCell(
                        label = "MISSED",
                        value = "${missedItems.size}",
                        accent = if (missedItems.isEmpty()) EmeraldAccent else RoseAccent
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (missedItems.isEmpty()) {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = EmeraldMutedBg,
                border = BorderStroke(1.dp, EmeraldAccent.copy(alpha = 0.4f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = null,
                        tint = EmeraldAccent
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "Flawless Run — Zero Misses",
                            style = MaterialTheme.typography.titleMedium,
                            color = EmeraldAccent
                        )
                        Text(
                            text = "Every single item answered cleanly. Crank up the 3s timer next!",
                            style = MaterialTheme.typography.bodySmall,
                            color = PrimaryText
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.weight(1f))
        } else {
            Text(
                text = "MISSED ITEMS ONLY (${missedItems.size})",
                fontFamily = JetBrainsMonoFontFamily,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = RoseAccent,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(bottom = 12.dp)
            ) {
                itemsIndexed(missedItems) { idx, item ->
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = SurfaceCard,
                        border = BorderStroke(1.dp, SubtleBorder),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                text = item.prompt.replace("\n", " · "),
                                style = MaterialTheme.typography.titleSmall,
                                color = PrimaryText
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = RoseMutedBg
                                ) {
                                    Text(
                                        text = "You: ${item.userAnswer}",
                                        fontFamily = JetBrainsMonoFontFamily,
                                        fontSize = 11.sp,
                                        color = RoseAccent,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = EmeraldMutedBg
                                ) {
                                    Text(
                                        text = "Ans: ${item.correctAnswer}",
                                        fontFamily = JetBrainsMonoFontFamily,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = EmeraldAccent,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = item.explanation,
                                style = MaterialTheme.typography.bodySmall,
                                color = MutedText
                            )
                            Spacer(modifier = Modifier.height(8.dp))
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
                .padding(top = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedButton(
                onClick = onExit,
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.dp, SubtleBorder),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = PrimaryText),
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .testTag("review_dashboard_button")
            ) {
                Icon(Icons.Default.Close, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Dashboard")
            }
            Button(
                onClick = onRestart,
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ElectricIndigo,
                    contentColor = PrimaryText
                ),
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .testTag("review_restart_button")
            ) {
                Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("New Sprint")
            }
        }
    }
}

@Composable
private fun StatCell(label: String, value: String, accent: Color) {
    Column {
        Text(
            text = label,
            fontFamily = JetBrainsMonoFontFamily,
            fontSize = 10.sp,
            color = MutedText
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = value,
            fontFamily = JetBrainsMonoFontFamily,
            fontSize = 20.sp,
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
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(8.dp),
        color = if (selected) IndigoMutedBg else SurfaceCard,
        border = BorderStroke(1.dp, if (selected) ElectricIndigo else SubtleBorder),
        modifier = modifier
    ) {
        Text(
            text = label,
            fontFamily = JetBrainsMonoFontFamily,
            fontSize = 11.sp,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
            color = if (selected) IndigoBright else MutedText,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp)
        )
    }
}
