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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import com.example.data.DiceNets
import com.example.data.DrillId
import com.example.data.MissedItem
import com.example.data.SpeedTimer
import com.example.ui.HinglishUiState
import com.example.ui.components.DiceNetCanvas
import com.example.ui.components.DrillTopHeader
import com.example.ui.components.HinglishTrickSection
import com.example.ui.components.LiveMetricsStrip
import com.example.ui.components.SessionMissedReview
import com.example.ui.theme.ElectricIndigo
import com.example.ui.theme.ElevatedSurface
import com.example.ui.theme.EmeraldAccent
import com.example.ui.theme.EmeraldMutedBg
import com.example.ui.theme.IndigoBright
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
fun OpenDiceDrillScreen(
    hinglishState: HinglishUiState,
    aiCache: Map<String, String>,
    onRequestHinglish: (String, String) -> Unit,
    onResetHinglish: () -> Unit,
    onRecordBestAvg: (DrillId, Double) -> Unit,
    onExit: () -> Unit
) {
    BackHandler { onExit() }

    var speedTimer by remember { mutableStateOf(SpeedTimer.FIVE_SEC) }
    var round by remember { mutableStateOf(DiceNets.generateRound()) }
    var roundIndex by remember { mutableIntStateOf(0) }
    var roundStartMs by remember { mutableLongStateOf(System.currentTimeMillis()) }
    var selectedCellId by remember { mutableStateOf<Int?>(null) }
    var revealed by remember { mutableStateOf(false) }
    var timedOut by remember { mutableStateOf(false) }
    var remainingMs by remember { mutableLongStateOf((speedTimer.seconds ?: 0) * 1000L) }

    var attempted by remember { mutableIntStateOf(0) }
    var correctCount by remember { mutableIntStateOf(0) }
    var streak by remember { mutableIntStateOf(0) }
    var totalResponseMs by remember { mutableLongStateOf(0L) }
    val missedItems = remember { mutableStateListOf<MissedItem>() }
    var showReview by remember { mutableStateOf(false) }

    fun nextRound() {
        onResetHinglish()
        round = DiceNets.generateRound()
        roundIndex++
        roundStartMs = System.currentTimeMillis()
        selectedCellId = null
        revealed = false
        timedOut = false
        remainingMs = (speedTimer.seconds ?: 0) * 1000L
    }

    fun submitCellChoice(cellId: Int?, isTimeout: Boolean = false) {
        if (revealed) return
        val elapsed = (System.currentTimeMillis() - roundStartMs).coerceAtLeast(50L)
        revealed = true
        timedOut = isTimeout
        selectedCellId = cellId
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
                    explanation = round.template.ruleHint,
                    aiKey = "dice_${round.template.name}",
                    aiPayload = "SSC Open Dice shortcut for ${round.template.name} cube net: ${round.template.ruleHint}"
                )
            )
        }
        if (attempted >= 4) {
            onRecordBestAvg(DrillId.OPEN_DICE, (totalResponseMs.toDouble() / attempted) / 1000.0)
        }
    }

    // Auto-advance after 450ms on correct answer so user sees the Emerald opposite-pair line flash
    LaunchedEffect(roundIndex, revealed, selectedCellId, timedOut) {
        if (revealed && !timedOut && selectedCellId == round.oppositeCellId) {
            delay(420L)
            nextRound()
        }
    }

    // Countdown timer
    LaunchedEffect(roundIndex, speedTimer, revealed, showReview) {
        val totalSec = speedTimer.seconds
        if (totalSec == null || revealed || showReview) {
            remainingMs = (totalSec ?: 0) * 1000L
            return@LaunchedEffect
        }
        val totalMs = totalSec * 1000L
        remainingMs = totalMs
        val start = System.currentTimeMillis()
        while (!revealed && !showReview) {
            val left = (totalMs - (System.currentTimeMillis() - start)).coerceAtLeast(0L)
            remainingMs = left
            if (left == 0L) {
                submitCellChoice(cellId = null, isTimeout = true)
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
                if (revealed) {
                    if (ev.key == Key.Enter || ev.key == Key.Spacebar) {
                        nextRound(); true
                    } else false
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
                    remainingMs = (it.seconds ?: 0) * 1000L
                    roundStartMs = System.currentTimeMillis()
                }
            },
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
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Prompt Banner
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = SurfaceCard,
                border = BorderStroke(1.dp, SubtleBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "TAP OPPOSITE OF  '${round.labels[round.targetCellId]}'",
                            fontFamily = JetBrainsMonoFontFamily,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = IndigoBright
                        )
                        Text(
                            text = "Tap directly on the net or pick below",
                            style = MaterialTheme.typography.bodySmall,
                            color = MutedText
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = ElevatedSurface,
                        border = BorderStroke(1.dp, SubtleBorder)
                    ) {
                        Text(
                            text = round.template.name,
                            fontFamily = JetBrainsMonoFontFamily,
                            fontSize = 10.sp,
                            color = MutedText,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            // Interactive 2D Unfolded Cube Net Canvas
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = SurfaceCard,
                border = BorderStroke(1.dp, SubtleBorder),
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

            // 4 Quick Tap Option Buttons (2x2 Grid)
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                round.options.chunked(2).forEachIndexed { rIdx, pair ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        pair.forEachIndexed { cIdx, label ->
                            val optNum = rIdx * 2 + cIdx + 1
                            val cid = round.labels.indexOf(label)
                            val isCorrectOpt = cid == round.oppositeCellId
                            val isSelected = selectedCellId == cid
                            Surface(
                                onClick = { if (!revealed && cid >= 0) submitCellChoice(cid) },
                                shape = RoundedCornerShape(12.dp),
                                color = when {
                                    !revealed -> ElevatedSurface
                                    isCorrectOpt -> EmeraldMutedBg
                                    isSelected -> RoseMutedBg
                                    else -> SurfaceCard
                                },
                                border = BorderStroke(
                                    1.2.dp,
                                    when {
                                        !revealed -> SubtleBorder
                                        isCorrectOpt -> EmeraldAccent
                                        isSelected -> RoseAccent
                                        else -> SubtleBorder
                                    }
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(58.dp)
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
                                        color = MutedText
                                    )
                                    Text(
                                        text = label,
                                        fontFamily = JetBrainsMonoFontFamily,
                                        fontSize = 22.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = when {
                                            revealed && isCorrectOpt -> EmeraldAccent
                                            revealed && isSelected -> RoseAccent
                                            else -> PrimaryText
                                        }
                                    )
                                    Spacer(modifier = Modifier.width(12.dp))
                                }
                            }
                        }
                    }
                }
            }

            if (revealed && (timedOut || selectedCellId != round.oppositeCellId)) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = RoseMutedBg,
                    border = BorderStroke(1.dp, RoseAccent.copy(alpha = 0.5f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "${round.labels[round.targetCellId]}  ↔  ${round.correctLabel}  (${round.template.name})",
                            fontFamily = JetBrainsMonoFontFamily,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = EmeraldAccent
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = round.template.ruleHint,
                            style = MaterialTheme.typography.bodySmall,
                            color = PrimaryText
                        )
                    }
                }

                val aiKey = "dice_${round.template.name}"
                HinglishTrickSection(
                    itemKey = aiKey,
                    itemPrompt = "SSC Open Dice trick for ${round.template.name} net: ${round.template.ruleHint}",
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
                    modifier = Modifier.fillMaxWidth().testTag("dice_next_button")
                ) {
                    Text("Next Cube Net")
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                }
            }
        }
    }
}
