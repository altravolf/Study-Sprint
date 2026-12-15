package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Undo
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.CheatSheetData
import com.example.data.DrillId
import com.example.data.GaData
import com.example.data.HistoryEvent
import com.example.data.MissedItem
import com.example.data.SpeedTimer
import com.example.ui.HinglishUiState
import com.example.ui.components.DrillCheatSheetModal
import com.example.ui.components.DrillTopHeader
import com.example.ui.components.LiveMetricsStrip
import com.example.ui.components.SessionMissedReview
import com.example.ui.components.ShortcutFeedbackCard
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.SscTheme
import kotlinx.coroutines.delay

private const val CHRONO_AUTO_NEXT_MS = 1600L

@Composable
fun ChronologyScreen(
    hinglishState: HinglishUiState,
    aiCache: Map<String, String>,
    onRequestHinglish: (String, String) -> Unit,
    onResetHinglish: () -> Unit,
    onRecordBestAvg: (DrillId, Double) -> Unit,
    onExit: () -> Unit
) {
    val colors = SscTheme.colors
    var showCheatSheet by remember { mutableStateOf(false) }

    BackHandler {
        if (showCheatSheet) showCheatSheet = false else onExit()
    }

    var speedTimer by remember { mutableStateOf(SpeedTimer.OFF) }
    var events by remember { mutableStateOf(GaData.dealChronologyRound()) }
    var roundIdx by remember { mutableIntStateOf(0) }
    val pickedOrder = remember { mutableStateListOf<String>() }

    var submitted by remember { mutableStateOf(false) }
    var isRoundCorrect by remember { mutableStateOf(false) }
    var isTimedOut by remember { mutableStateOf(false) }
    var isHeld by remember { mutableStateOf(false) }
    var autoNextProgress by remember { mutableFloatStateOf(1f) }
    var activeElapsedMs by remember { mutableLongStateOf(0L) }

    var attempted by remember { mutableIntStateOf(0) }
    var correctCount by remember { mutableIntStateOf(0) }
    var streak by remember { mutableIntStateOf(0) }
    var totalResponseMs by remember { mutableLongStateOf(0L) }
    val missedItems = remember { mutableStateListOf<MissedItem>() }
    var showReview by remember { mutableStateOf(false) }

    val expectedOrder = remember(events) { events.sortedBy { it.year } }

    fun nextRound() {
        onResetHinglish()
        events = GaData.dealChronologyRound()
        roundIdx++
        pickedOrder.clear()
        submitted = false
        isRoundCorrect = false
        isTimedOut = false
        isHeld = false
        autoNextProgress = 1f
        activeElapsedMs = 0L
    }

    fun evaluateOrder(timedOut: Boolean = false) {
        if (submitted) return
        val elapsed = activeElapsedMs.coerceAtLeast(100L)
        submitted = true
        isTimedOut = timedOut
        isHeld = false
        autoNextProgress = 1f
        attempted++
        totalResponseMs += elapsed

        val expectedIds = expectedOrder.map { it.id }
        val ok = !timedOut && pickedOrder.toList() == expectedIds
        isRoundCorrect = ok
        if (ok) {
            correctCount++
            streak++
        } else {
            streak = 0
            val correctTimeline = expectedOrder.joinToString("\n") { "[${it.year}] ${it.title} — ${it.detail}" }
            val shortOrder = expectedOrder.joinToString(" → ") { "${it.year} (${it.title})" }
            val userTimeline = if (timedOut) {
                "Timeout"
            } else {
                pickedOrder.mapNotNull { id -> events.firstOrNull { it.id == id }?.year?.toString() }
                    .joinToString(" → ")
            }
            val aiKey = "hist_${expectedOrder.joinToString("_") { it.year.toString() }}"
            missedItems.add(
                MissedItem(
                    prompt = expectedOrder.joinToString(" / ") { it.title },
                    userAnswer = userTimeline,
                    correctAnswer = expectedOrder.joinToString(" → ") { it.year.toString() },
                    shortcut = shortOrder,
                    solutionSteps = correctTimeline,
                    aiKey = aiKey,
                    aiPayload = "Hinglish chronological memory story to order Indian History events: $shortOrder"
                )
            )
        }
        if (attempted >= 3) {
            onRecordBestAvg(DrillId.HISTORY_CHRONOLOGY, (totalResponseMs.toDouble() / attempted) / 1000.0)
        }
    }

    fun onTapEvent(ev: HistoryEvent) {
        if (submitted) return
        if (ev.id in pickedOrder) {
            pickedOrder.remove(ev.id)
        } else if (pickedOrder.size < 4) {
            pickedOrder.add(ev.id)
            if (pickedOrder.size == 4) {
                evaluateOrder(timedOut = false)
            }
        }
    }

    LaunchedEffect(roundIdx, speedTimer, submitted, showReview, showCheatSheet) {
        if (submitted || showReview || showCheatSheet) return@LaunchedEffect
        val limitMs = speedTimer.seconds?.times(1000L)
        var lastTick = System.currentTimeMillis()
        while (!submitted && !showReview && !showCheatSheet) {
            delay(50L)
            val now = System.currentTimeMillis()
            activeElapsedMs += (now - lastTick).coerceAtLeast(0L)
            lastTick = now
            if (limitMs != null && activeElapsedMs >= limitMs) {
                activeElapsedMs = limitMs
                evaluateOrder(timedOut = true)
                break
            }
        }
    }

    LaunchedEffect(roundIdx, submitted, isRoundCorrect, isHeld, showCheatSheet) {
        if (!submitted || !isRoundCorrect || isHeld || showCheatSheet) return@LaunchedEffect
        val startMs = System.currentTimeMillis()
        while (!isHeld && !showCheatSheet) {
            val passed = System.currentTimeMillis() - startMs
            autoNextProgress = (1f - passed.toFloat() / CHRONO_AUTO_NEXT_MS).coerceIn(0f, 1f)
            if (passed >= CHRONO_AUTO_NEXT_MS) {
                nextRound()
                break
            }
            delay(30L)
        }
    }

    val focusRequester = remember { FocusRequester() }
    LaunchedEffect(showReview, showCheatSheet) {
        if (!showReview && !showCheatSheet) runCatching { focusRequester.requestFocus() }
    }

    val avgSeconds = if (attempted > 0) (totalResponseMs.toDouble() / attempted) / 1000.0 else null

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.bg)
            .focusRequester(focusRequester)
            .focusable()
            .onPreviewKeyEvent { ev ->
                if (ev.type != KeyEventType.KeyDown || showReview || showCheatSheet) return@onPreviewKeyEvent false
                if (submitted) {
                    when (ev.key) {
                        Key.Enter, Key.Spacebar -> { nextRound(); true }
                        Key.H -> { if (isRoundCorrect) isHeld = true; true }
                        else -> false
                    }
                } else {
                    when (ev.key) {
                        Key.One, Key.NumPad1 -> { events.getOrNull(0)?.let { onTapEvent(it) }; true }
                        Key.Two, Key.NumPad2 -> { events.getOrNull(1)?.let { onTapEvent(it) }; true }
                        Key.Three, Key.NumPad3 -> { events.getOrNull(2)?.let { onTapEvent(it) }; true }
                        Key.Four, Key.NumPad4 -> { events.getOrNull(3)?.let { onTapEvent(it) }; true }
                        Key.Backspace -> { if (pickedOrder.isNotEmpty()) pickedOrder.removeAt(pickedOrder.lastIndex); true }
                        else -> false
                    }
                }
            },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        DrillTopHeader(
            title = DrillId.HISTORY_CHRONOLOGY.title,
            speedTimer = if (showReview) null else speedTimer,
            onTimerChange = {
                speedTimer = it
                if (!submitted) {
                    activeElapsedMs = 0L
                }
            },
            onOpenCheatSheet = if (showReview) null else ({ showCheatSheet = true }),
            canFinish = !showReview && attempted > 0,
            onFinishSession = {
                if (attempted > 0) {
                    onRecordBestAvg(DrillId.HISTORY_CHRONOLOGY, (totalResponseMs.toDouble() / attempted) / 1000.0)
                }
                showReview = true
            },
            onBack = onExit
        )

        if (showReview) {
            Box(modifier = Modifier.weight(1f).widthIn(max = 640.dp)) {
                SessionMissedReview(
                    drillTitle = DrillId.HISTORY_CHRONOLOGY.title,
                    attempted = attempted,
                    correct = correctCount,
                    avgSeconds = avgSeconds,
                    missedItems = missedItems,
                    hinglishState = hinglishState,
                    aiCache = aiCache,
                    onRequestTrick = onRequestHinglish,
                    onRestart = {
                        attempted = 0; correctCount = 0; streak = 0; totalResponseMs = 0L
                        missedItems.clear(); showReview = false; nextRound()
                    },
                    onExit = onExit
                )
            }
            return@Column
        }

        val limitMs = speedTimer.seconds?.times(1000L)
        val remainingMs = limitMs?.let { (it - activeElapsedMs).coerceAtLeast(0L) }
        LiveMetricsStrip(
            attempted = attempted,
            correct = correctCount,
            streak = streak,
            avgSeconds = avgSeconds,
            elapsedSec = activeElapsedMs / 1000.0,
            timerFraction = if (limitMs != null && remainingMs != null) remainingMs.toFloat() / limitMs else null,
            timerRemainingSec = remainingMs?.let { it / 1000.0 }
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .widthIn(max = 620.dp)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 18.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(11.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "TAP EARLIEST → LATEST (1 → 2 → 3 → 4)",
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = colors.accentBright
                    )
                    Text(
                        text = "Modern Indian History (1857–1947)",
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.textMuted
                    )
                }
                if (!submitted && pickedOrder.isNotEmpty()) {
                    TextButton(
                        onClick = { pickedOrder.clear() },
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Icon(Icons.Default.Undo, contentDescription = "Reset order", tint = colors.textMuted, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Reset", style = MaterialTheme.typography.labelMedium, color = colors.textMuted)
                    }
                }
            }

            events.forEachIndexed { idx, ev ->
                val pickedRank = pickedOrder.indexOf(ev.id).takeIf { it >= 0 }?.plus(1)
                val trueRank = expectedOrder.indexOfFirst { it.id == ev.id } + 1
                val slotMatch = submitted && pickedRank == trueRank

                val bg = when {
                    !submitted && pickedRank != null -> colors.accentSoft
                    !submitted -> colors.surface
                    slotMatch -> colors.emeraldSoft
                    else -> colors.roseSoft
                }
                val border = when {
                    !submitted && pickedRank != null -> colors.accent
                    !submitted -> colors.border
                    slotMatch -> colors.emerald
                    else -> colors.rose
                }

                Surface(
                    onClick = { onTapEvent(ev) },
                    shape = RoundedCornerShape(16.dp),
                    color = bg,
                    border = BorderStroke(if (pickedRank != null || submitted) 1.5.dp else 1.dp, border),
                    shadowElevation = if (!colors.isDark && !submitted && pickedRank == null) 2.dp else 0.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("chronology_event_${idx + 1}")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 15.dp, vertical = 15.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = when {
                                submitted && slotMatch -> colors.emerald
                                submitted -> colors.rose
                                pickedRank != null -> colors.accent
                                else -> colors.surfaceElevated
                            },
                            modifier = Modifier.size(34.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = pickedRank?.toString() ?: "·",
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (pickedRank != null) colors.onAccent else colors.textDim
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(13.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = ev.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = colors.textPrimary
                            )
                            if (submitted) {
                                Spacer(modifier = Modifier.height(3.dp))
                                Text(
                                    text = ev.detail,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = colors.textMuted
                                )
                            }
                        }

                        if (submitted) {
                            Spacer(modifier = Modifier.width(8.dp))
                            Column(horizontalAlignment = Alignment.End) {
                                Surface(
                                    shape = RoundedCornerShape(7.dp),
                                    color = colors.surface,
                                    border = BorderStroke(1.dp, if (slotMatch) colors.emerald else colors.gold)
                                ) {
                                    Text(
                                        text = "${ev.year}",
                                        fontFamily = JetBrainsMonoFontFamily,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (slotMatch) colors.emerald else colors.gold,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.height(3.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = if (slotMatch) Icons.Default.Check else Icons.Default.Close,
                                        contentDescription = null,
                                        tint = if (slotMatch) colors.emerald else colors.rose,
                                        modifier = Modifier.size(12.dp)
                                    )
                                    Spacer(modifier = Modifier.width(2.dp))
                                    Text(
                                        text = "#$trueRank",
                                        fontFamily = JetBrainsMonoFontFamily,
                                        fontSize = 10.sp,
                                        color = if (slotMatch) colors.emerald else colors.rose
                                    )
                                }
                            }
                        }
                    }
                }
            }

            if (submitted) {
                val shortTimeline = expectedOrder.joinToString(" → ") { "${it.year} (${it.title})" }
                val stepTimeline = expectedOrder.mapIndexed { idx, ev ->
                    "${idx + 1}. [${ev.year}] ${ev.title}: ${ev.detail}"
                }.joinToString("\n")
                val aiKey = "hist_${expectedOrder.joinToString("_") { it.year.toString() }}"

                ShortcutFeedbackCard(
                    isCorrect = isRoundCorrect,
                    isTimedOut = isTimedOut,
                    isHeld = isHeld,
                    autoNextProgress = autoNextProgress,
                    correctAnswer = expectedOrder.joinToString(" → ") { it.year.toString() },
                    shortcut = shortTimeline,
                    solutionSteps = stepTimeline,
                    aiKey = aiKey,
                    aiPayload = "Hinglish chronological memory story to lock these Indian History dates in order: $shortTimeline",
                    hinglishState = hinglishState,
                    cachedAiText = aiCache[aiKey],
                    onHold = { isHeld = true },
                    onRequestHinglish = onRequestHinglish,
                    onNext = { nextRound() }
                )
            }
        }
    }

    if (showCheatSheet) {
        DrillCheatSheetModal(
            cheatSheet = CheatSheetData.forDrill(DrillId.HISTORY_CHRONOLOGY),
            onDismiss = { showCheatSheet = false }
        )
    }
}
