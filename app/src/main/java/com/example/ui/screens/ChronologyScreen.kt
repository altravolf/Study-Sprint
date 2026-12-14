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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Undo
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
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
import com.example.data.DrillId
import com.example.data.GaData
import com.example.data.HistoryEvent
import com.example.data.MissedItem
import com.example.data.SpeedTimer
import com.example.ui.HinglishUiState
import com.example.ui.components.DrillTopHeader
import com.example.ui.components.HinglishTrickSection
import com.example.ui.components.LiveMetricsStrip
import com.example.ui.components.SessionMissedReview
import com.example.ui.theme.AmberAccent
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
import kotlinx.coroutines.delay

@Composable
fun ChronologyScreen(
    hinglishState: HinglishUiState,
    aiCache: Map<String, String>,
    onRequestHinglish: (String, String) -> Unit,
    onResetHinglish: () -> Unit,
    onRecordBestAvg: (DrillId, Double) -> Unit,
    onExit: () -> Unit
) {
    BackHandler { onExit() }

    var speedTimer by remember { mutableStateOf(SpeedTimer.OFF) }
    var events by remember { mutableStateOf(GaData.dealChronologyRound()) }
    var roundIdx by remember { mutableIntStateOf(0) }
    val pickedOrder = remember { mutableStateListOf<String>() }

    var submitted by remember { mutableStateOf(false) }
    var isRoundCorrect by remember { mutableStateOf(false) }
    var isTimedOut by remember { mutableStateOf(false) }
    var roundStartMs by remember { mutableLongStateOf(System.currentTimeMillis()) }
    var remainingMs by remember { mutableLongStateOf(0L) }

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
        roundStartMs = System.currentTimeMillis()
        remainingMs = (speedTimer.seconds ?: 0) * 1000L
    }

    fun evaluateOrder(timedOut: Boolean = false) {
        if (submitted) return
        val elapsed = (System.currentTimeMillis() - roundStartMs).coerceAtLeast(100L)
        submitted = true
        isTimedOut = timedOut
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
            val correctTimeline = expectedOrder.joinToString(" → ") { "${it.year} ${it.title}" }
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
                    explanation = correctTimeline,
                    aiKey = aiKey,
                    aiPayload = "Hinglish chronological memory story to order Indian History events: $correctTimeline"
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

    // Auto-advance smoothly after 950ms on perfect round so user briefly sees all 4 exact years
    LaunchedEffect(roundIdx, submitted, isRoundCorrect) {
        if (submitted && isRoundCorrect) {
            delay(950L)
            nextRound()
        }
    }

    // Optional speed timer
    LaunchedEffect(roundIdx, speedTimer, submitted, showReview) {
        val totalSec = speedTimer.seconds
        if (totalSec == null || submitted || showReview) {
            remainingMs = (totalSec ?: 0) * 1000L
            return@LaunchedEffect
        }
        val totalMs = totalSec * 1000L
        remainingMs = totalMs
        val start = System.currentTimeMillis()
        while (!submitted && !showReview) {
            val left = (totalMs - (System.currentTimeMillis() - start)).coerceAtLeast(0L)
            remainingMs = left
            if (left == 0L) {
                evaluateOrder(timedOut = true)
                break
            }
            delay(40L)
        }
    }

    val focusRequester = remember { FocusRequester() }
    LaunchedEffect(showReview) {
        if (!showReview) runCatching { focusRequester.requestFocus() }
    }

    val avgSeconds = if (attempted > 0) (totalResponseMs.toDouble() / attempted) / 1000.0 else null

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBg)
            .focusRequester(focusRequester)
            .focusable()
            .onPreviewKeyEvent { ev ->
                if (ev.type != KeyEventType.KeyDown || showReview) return@onPreviewKeyEvent false
                if (submitted) {
                    if (ev.key == Key.Enter || ev.key == Key.Spacebar) {
                        nextRound(); true
                    } else false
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
                    remainingMs = (it.seconds ?: 0) * 1000L
                    roundStartMs = System.currentTimeMillis()
                }
            },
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

        val timerTotalMs = speedTimer.seconds?.times(1000f)
        LiveMetricsStrip(
            attempted = attempted,
            correct = correctCount,
            streak = streak,
            avgSeconds = avgSeconds,
            timerFraction = timerTotalMs?.let { remainingMs / it },
            timerRemainingSec = speedTimer.seconds?.let { remainingMs / 1000.0 }
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .widthIn(max = 620.dp)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Instruction strip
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
                        color = IndigoBright
                    )
                    Text(
                        text = "Modern Indian History (1857–1947)",
                        style = MaterialTheme.typography.bodySmall,
                        color = MutedText
                    )
                }
                if (!submitted && pickedOrder.isNotEmpty()) {
                    TextButton(
                        onClick = { pickedOrder.clear() },
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Icon(Icons.Default.Undo, contentDescription = "Reset order", tint = MutedText, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Reset", style = MaterialTheme.typography.labelMedium, color = MutedText)
                    }
                }
            }

            // 4 Event Cards
            events.forEachIndexed { idx, ev ->
                val pickedRank = pickedOrder.indexOf(ev.id).takeIf { it >= 0 }?.plus(1)
                val trueRank = expectedOrder.indexOfFirst { it.id == ev.id } + 1
                val slotMatch = submitted && pickedRank == trueRank

                val bg = when {
                    !submitted && pickedRank != null -> IndigoMutedBg
                    !submitted -> ElevatedSurface
                    slotMatch -> EmeraldMutedBg
                    else -> RoseMutedBg
                }
                val border = when {
                    !submitted && pickedRank != null -> ElectricIndigo
                    !submitted -> SubtleBorder
                    slotMatch -> EmeraldAccent
                    else -> RoseAccent
                }

                Surface(
                    onClick = { onTapEvent(ev) },
                    shape = RoundedCornerShape(13.dp),
                    color = bg,
                    border = BorderStroke(if (pickedRank != null || submitted) 1.5.dp else 1.dp, border),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("chronology_event_${idx + 1}")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Rank circle / key hint
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = when {
                                submitted && slotMatch -> EmeraldAccent
                                submitted -> RoseAccent
                                pickedRank != null -> ElectricIndigo
                                else -> ObsidianBg
                            },
                            border = BorderStroke(1.dp, SubtleBorder),
                            modifier = Modifier.size(34.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = pickedRank?.toString() ?: "·",
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (pickedRank != null) PrimaryText else DimText
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = ev.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = PrimaryText
                            )
                            if (submitted) {
                                Spacer(modifier = Modifier.height(3.dp))
                                Text(
                                    text = ev.detail,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MutedText
                                )
                            }
                        }

                        if (submitted) {
                            Spacer(modifier = Modifier.width(8.dp))
                            Column(horizontalAlignment = Alignment.End) {
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = ObsidianBg,
                                    border = BorderStroke(1.dp, if (slotMatch) EmeraldAccent else AmberAccent)
                                ) {
                                    Text(
                                        text = "${ev.year}",
                                        fontFamily = JetBrainsMonoFontFamily,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (slotMatch) EmeraldAccent else AmberAccent,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.height(3.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = if (slotMatch) Icons.Default.Check else Icons.Default.Close,
                                        contentDescription = null,
                                        tint = if (slotMatch) EmeraldAccent else RoseAccent,
                                        modifier = Modifier.size(12.dp)
                                    )
                                    Spacer(modifier = Modifier.width(2.dp))
                                    Text(
                                        text = "#$trueRank",
                                        fontFamily = JetBrainsMonoFontFamily,
                                        fontSize = 10.sp,
                                        color = if (slotMatch) EmeraldAccent else RoseAccent
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Post-submit correction + Hinglish Trick on miss
            if (submitted && !isRoundCorrect) {
                val correctTimeline = expectedOrder.joinToString(" → ") { "${it.year} (${it.title})" }
                val aiKey = "hist_${expectedOrder.joinToString("_") { it.year.toString() }}"

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = SurfaceCard,
                    border = BorderStroke(1.dp, SubtleBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = if (isTimedOut) "TIME UP — CORRECT TIMELINE" else "EXACT CHRONOLOGICAL ORDER",
                            fontFamily = JetBrainsMonoFontFamily,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = AmberAccent
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        expectedOrder.forEachIndexed { idx, ev ->
                            Text(
                                text = "${idx + 1}. [${ev.year}]  ${ev.title}",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 12.sp,
                                color = PrimaryText,
                                modifier = Modifier.padding(vertical = 2.dp)
                            )
                        }
                    }
                }

                HinglishTrickSection(
                    itemKey = aiKey,
                    itemPrompt = "Hinglish chronological memory story to lock these Indian History dates in order: $correctTimeline",
                    hinglishState = hinglishState,
                    cachedText = aiCache[aiKey],
                    onRequestTrick = onRequestHinglish
                )

                Button(
                    onClick = { nextRound() },
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ElectricIndigo,
                        contentColor = PrimaryText
                    ),
                    contentPadding = PaddingValues(vertical = 14.dp),
                    modifier = Modifier.fillMaxWidth().testTag("chronology_next_button")
                ) {
                    Text("Next 4 Events")
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                }
            }
        }
    }
}
