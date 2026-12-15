package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import com.example.data.DiceNets
import com.example.data.DrillId
import com.example.data.MissedItem
import com.example.data.SpeedTimer
import com.example.ui.HinglishUiState
import com.example.ui.components.DiceNetCanvas
import com.example.ui.components.DrillCheatSheetModal
import com.example.ui.components.DrillTopHeader
import com.example.ui.components.LiveMetricsStrip
import com.example.ui.components.SessionMissedReview
import com.example.ui.components.ShortcutFeedbackCard
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.SscTheme
import kotlinx.coroutines.delay

private const val DICE_AUTO_NEXT_MS = 1400L

@Composable
fun OpenDiceDrillScreen(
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
    var round by remember { mutableStateOf(DiceNets.generateRound()) }
    var roundIndex by remember { mutableIntStateOf(0) }
    var activeElapsedMs by remember { mutableLongStateOf(0L) }
    var selectedCellId by remember { mutableStateOf<Int?>(null) }
    var revealed by remember { mutableStateOf(false) }
    var timedOut by remember { mutableStateOf(false) }
    var isHeld by remember { mutableStateOf(false) }
    var autoNextProgress by remember { mutableFloatStateOf(1f) }

    var attempted by remember { mutableIntStateOf(0) }
    var correctCount by remember { mutableIntStateOf(0) }
    var streak by remember { mutableIntStateOf(0) }
    var totalResponseMs by remember { mutableLongStateOf(0L) }
    val missedItems = remember { mutableStateListOf<MissedItem>() }
    var showReview by remember { mutableStateOf(false) }

    val isCurrentCorrect = revealed && !timedOut && selectedCellId == round.oppositeCellId

    fun nextRound() {
        onResetHinglish()
        round = DiceNets.generateRound()
        roundIndex++
        activeElapsedMs = 0L
        selectedCellId = null
        revealed = false
        timedOut = false
        isHeld = false
        autoNextProgress = 1f
    }

    fun submitCellChoice(cellId: Int?, isTimeout: Boolean = false) {
        if (revealed) return
        val elapsed = activeElapsedMs.coerceAtLeast(100L)
        revealed = true
        timedOut = isTimeout
        selectedCellId = cellId
        isHeld = false
        autoNextProgress = 1f
        attempted++
        totalResponseMs += elapsed

        val isRight = !isTimeout && cellId == round.oppositeCellId
        if (isRight) {
            correctCount++
            streak++
        } else {
            streak = 0
            val targetLabel = round.labels[round.targetCellId]
            val userLabel = if (isTimeout || cellId == null) "Timeout" else round.labels[cellId]
            missedItems.add(
                MissedItem(
                    prompt = "${round.template.name}: Opposite of '$targetLabel'",
                    userAnswer = userLabel,
                    correctAnswer = round.correctLabel,
                    shortcut = "$targetLabel ↔ ${round.correctLabel} (${round.template.name})",
                    solutionSteps = round.template.ruleHint,
                    aiKey = "dice_${round.template.name}",
                    aiPayload = "SSC Open Dice shortcut for ${round.template.name} cube net: ${round.template.ruleHint}"
                )
            )
        }
        if (attempted >= 4) {
            onRecordBestAvg(DrillId.OPEN_DICE, (totalResponseMs.toDouble() / attempted) / 1000.0)
        }
    }

    LaunchedEffect(roundIndex, speedTimer, revealed, showReview, showCheatSheet) {
        if (revealed || showReview || showCheatSheet) return@LaunchedEffect
        val limitMs = speedTimer.seconds?.times(1000L)
        var lastTick = System.currentTimeMillis()
        while (!revealed && !showReview && !showCheatSheet) {
            delay(50L)
            val now = System.currentTimeMillis()
            val dt = (now - lastTick).coerceAtLeast(0L)
            lastTick = now
            activeElapsedMs += dt
            if (limitMs != null && activeElapsedMs >= limitMs) {
                activeElapsedMs = limitMs
                submitCellChoice(cellId = null, isTimeout = true)
                break
            }
        }
    }

    LaunchedEffect(roundIndex, revealed, isCurrentCorrect, isHeld, showCheatSheet) {
        if (!revealed || !isCurrentCorrect || isHeld || showCheatSheet) return@LaunchedEffect
        val startMs = System.currentTimeMillis()
        while (!isHeld && !showCheatSheet) {
            val passed = System.currentTimeMillis() - startMs
            autoNextProgress = (1f - passed.toFloat() / DICE_AUTO_NEXT_MS).coerceIn(0f, 1f)
            if (passed >= DICE_AUTO_NEXT_MS) {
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
                if (revealed) {
                    when (ev.key) {
                        Key.Enter, Key.Spacebar -> { nextRound(); true }
                        Key.H -> { if (isCurrentCorrect) isHeld = true; true }
                        else -> false
                    }
                } else {
                    val idx = when (ev.key) {
                        Key.One, Key.NumPad1 -> 0
                        Key.Two, Key.NumPad2 -> 1
                        Key.Three, Key.NumPad3 -> 2
                        Key.Four, Key.NumPad4 -> 3
                        else -> null
                    }
                    if (idx != null) {
                        val optLabel = round.options.getOrNull(idx)
                        val cid = round.labels.indexOf(optLabel).takeIf { it >= 0 }
                        if (cid != null) submitCellChoice(cid)
                        true
                    } else false
                }
            },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        DrillTopHeader(
            title = DrillId.OPEN_DICE.title,
            speedTimer = if (showReview) null else speedTimer,
            onTimerChange = {
                speedTimer = it
                if (!revealed) {
                    activeElapsedMs = 0L
                }
            },
            onOpenCheatSheet = if (showReview) null else ({ showCheatSheet = true }),
            canFinish = !showReview && attempted > 0,
            onFinishSession = {
                if (attempted > 0) {
                    onRecordBestAvg(DrillId.OPEN_DICE, (totalResponseMs.toDouble() / attempted) / 1000.0)
                }
                showReview = true
            },
            onBack = onExit
        )

        if (showReview) {
            Box(modifier = Modifier.weight(1f).widthIn(max = 640.dp)) {
                SessionMissedReview(
                    drillTitle = DrillId.OPEN_DICE.title,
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
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = colors.surface,
                border = BorderStroke(1.dp, colors.border),
                shadowElevation = if (colors.isDark) 0.dp else 3.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "TAP OPPOSITE OF  '${round.labels[round.targetCellId]}'",
                            fontFamily = JetBrainsMonoFontFamily,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = colors.accentBright
                        )
                        Text(
                            text = "Tap directly on the net or pick below",
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.textMuted
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = colors.surfaceElevated,
                        border = BorderStroke(1.dp, colors.border)
                    ) {
                        Text(
                            text = round.template.name,
                            fontFamily = JetBrainsMonoFontFamily,
                            fontSize = 10.sp,
                            color = colors.textMuted,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            Surface(
                shape = RoundedCornerShape(22.dp),
                color = colors.surface,
                border = BorderStroke(1.dp, colors.border),
                shadowElevation = if (colors.isDark) 0.dp else 4.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(270.dp)
                    .testTag("dice_net_canvas")
            ) {
                DiceNetCanvas(
                    round = round,
                    revealed = revealed,
                    selectedCellId = selectedCellId,
                    onCellTapped = { cid -> submitCellChoice(cid) },
                    modifier = Modifier.fillMaxSize()
                )
            }

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                round.options.chunked(2).forEachIndexed { rIdx, pair ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        pair.forEachIndexed { cIdx, label ->
                            val optNum = rIdx * 2 + cIdx + 1
                            val cid = round.labels.indexOf(label)
                            val isCorrectOpt = cid == round.oppositeCellId
                            val isSelected = selectedCellId == cid
                            Surface(
                                onClick = { if (!revealed && cid >= 0) submitCellChoice(cid) },
                                shape = RoundedCornerShape(14.dp),
                                color = when {
                                    !revealed -> colors.surface
                                    isCorrectOpt -> colors.emeraldSoft
                                    isSelected -> colors.roseSoft
                                    else -> colors.surface
                                },
                                border = BorderStroke(
                                    1.2.dp,
                                    when {
                                        !revealed -> colors.border
                                        isCorrectOpt -> colors.emerald
                                        isSelected -> colors.rose
                                        else -> colors.border
                                    }
                                ),
                                shadowElevation = if (!colors.isDark && !revealed) 2.dp else 0.dp,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(60.dp)
                                    .testTag("dice_option_$optNum")
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(horizontal = 14.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = "$optNum",
                                        fontFamily = JetBrainsMonoFontFamily,
                                        fontSize = 11.sp,
                                        color = colors.textDim
                                    )
                                    Text(
                                        text = label,
                                        fontFamily = JetBrainsMonoFontFamily,
                                        fontSize = 22.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = when {
                                            revealed && isCorrectOpt -> colors.emerald
                                            revealed && isSelected -> colors.rose
                                            else -> colors.textPrimary
                                        }
                                    )
                                    Spacer(modifier = Modifier.width(12.dp))
                                }
                            }
                        }
                    }
                }
            }

            if (revealed) {
                val targetLabel = round.labels[round.targetCellId]
                val aiKey = "dice_${round.template.name}"
                ShortcutFeedbackCard(
                    isCorrect = isCurrentCorrect,
                    isTimedOut = timedOut,
                    isHeld = isHeld,
                    autoNextProgress = autoNextProgress,
                    correctAnswer = round.correctLabel,
                    shortcut = "$targetLabel ↔ ${round.correctLabel}  (${round.template.name} · Alternate / Z-Rule)",
                    solutionSteps = round.template.ruleHint,
                    aiKey = aiKey,
                    aiPayload = "SSC Open Dice trick for ${round.template.name} net: ${round.template.ruleHint}",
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
            cheatSheet = CheatSheetData.forDrill(DrillId.OPEN_DICE),
            onDismiss = { showCheatSheet = false }
        )
    }
}
