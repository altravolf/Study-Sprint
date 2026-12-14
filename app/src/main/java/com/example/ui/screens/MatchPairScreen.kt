package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Timer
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
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.DrillId
import com.example.data.GaData
import com.example.data.GaMatchCategory
import com.example.data.MatchPair
import com.example.data.MissedItem
import com.example.ui.HinglishUiState
import com.example.ui.components.DrillTopHeader
import com.example.ui.components.HinglishTrickSection
import com.example.ui.components.ModeFilterChip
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
import java.util.Locale

@Composable
fun MatchPairScreen(
    hinglishState: HinglishUiState,
    aiCache: Map<String, String>,
    onRequestHinglish: (String, String) -> Unit,
    onResetHinglish: () -> Unit,
    onRecordBestAvg: (DrillId, Double) -> Unit,
    onExit: () -> Unit
) {
    BackHandler { onExit() }

    var category by remember { mutableStateOf(GaMatchCategory.ARTICLES) }
    var pairs by remember { mutableStateOf(GaData.dealMatchRound(category)) }
    var leftItems by remember(pairs) { mutableStateOf(pairs.shuffled()) }
    var rightItems by remember(pairs) { mutableStateOf(pairs.shuffled()) }

    var selectedLeftId by remember { mutableStateOf<String?>(null) }
    var selectedRightId by remember { mutableStateOf<String?>(null) }
    var matchedIds by remember { mutableStateOf<Set<String>>(emptySet()) }
    var errorFlashPair by remember { mutableStateOf<Pair<String, String>?>(null) }
    var lastMissedPair by remember { mutableStateOf<MatchPair?>(null) }

    var roundStartMs by remember { mutableLongStateOf(System.currentTimeMillis()) }
    var elapsedSec by remember { mutableStateOf(0.0) }
    var roundFinished by remember { mutableStateOf(false) }

    var roundsCompleted by remember { mutableIntStateOf(0) }
    var totalAttempts by remember { mutableIntStateOf(0) }
    var totalCorrect by remember { mutableIntStateOf(0) }
    var totalTimeSec by remember { mutableStateOf(0.0) }
    val missedItems = remember { mutableStateListOf<MissedItem>() }
    var showReview by remember { mutableStateOf(false) }

    fun dealNewBoard(newCategory: GaMatchCategory = category) {
        onResetHinglish()
        category = newCategory
        val fresh = GaData.dealMatchRound(newCategory)
        pairs = fresh
        leftItems = fresh.shuffled()
        rightItems = fresh.shuffled()
        selectedLeftId = null
        selectedRightId = null
        matchedIds = emptySet()
        errorFlashPair = null
        lastMissedPair = null
        roundStartMs = System.currentTimeMillis()
        elapsedSec = 0.0
        roundFinished = false
    }

    // Live stopwatch while round is active
    LaunchedEffect(pairs, roundFinished, showReview) {
        if (roundFinished || showReview) return@LaunchedEffect
        val start = roundStartMs
        while (!roundFinished && !showReview) {
            elapsedSec = (System.currentTimeMillis() - start) / 1000.0
            delay(80L)
        }
    }

    // Clear error flash after 450ms
    LaunchedEffect(errorFlashPair) {
        if (errorFlashPair != null) {
            delay(450L)
            errorFlashPair = null
        }
    }

    fun evaluateSelection(lId: String, rId: String) {
        totalAttempts++
        if (lId == rId) {
            totalCorrect++
            val updated = matchedIds + lId
            matchedIds = updated
            selectedLeftId = null
            selectedRightId = null
            if (updated.size == pairs.size) {
                roundFinished = true
                val finalSec = (System.currentTimeMillis() - roundStartMs) / 1000.0
                elapsedSec = finalSec
                roundsCompleted++
                totalTimeSec += finalSec
                onRecordBestAvg(DrillId.MATCH_PAIR_BOARD, finalSec)
            }
        } else {
            errorFlashPair = lId to rId
            selectedLeftId = null
            selectedRightId = null
            val truePair = pairs.firstOrNull { it.id == lId }
            val wrongRight = pairs.firstOrNull { it.id == rId }
            if (truePair != null) {
                lastMissedPair = truePair
                onResetHinglish()
                missedItems.add(
                    MissedItem(
                        prompt = "${category.label}: ${truePair.left}",
                        userAnswer = wrongRight?.right ?: "Mismatch",
                        correctAnswer = truePair.right,
                        explanation = "${truePair.left} ↔ ${truePair.right}",
                        aiKey = "ga_${truePair.id}",
                        aiPayload = "SSC GA Hinglish memory hook for ${category.label}: ${truePair.left} = ${truePair.right}"
                    )
                )
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBg),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        DrillTopHeader(
            title = DrillId.MATCH_PAIR_BOARD.title,
            speedTimer = null,
            canFinish = !showReview && totalAttempts > 0,
            onFinishSession = { showReview = true },
            onBack = onExit
        )

        if (showReview) {
            Box(modifier = Modifier.weight(1f).widthIn(max = 640.dp)) {
                SessionMissedReview(
                    drillTitle = DrillId.MATCH_PAIR_BOARD.title,
                    attempted = totalAttempts,
                    correct = totalCorrect,
                    avgSeconds = if (roundsCompleted > 0) totalTimeSec / roundsCompleted else null,
                    missedItems = missedItems,
                    hinglishState = hinglishState,
                    aiCache = aiCache,
                    onRequestTrick = onRequestHinglish,
                    onRestart = {
                        roundsCompleted = 0; totalAttempts = 0; totalCorrect = 0; totalTimeSec = 0.0
                        missedItems.clear(); showReview = false; dealNewBoard()
                    },
                    onExit = onExit
                )
            }
            return@Column
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .widthIn(max = 640.dp)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Category Tabs
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                GaMatchCategory.entries.forEach { cat ->
                    ModeFilterChip(
                        label = cat.label,
                        selected = cat == category,
                        onClick = { dealNewBoard(cat) },
                        modifier = Modifier.testTag("match_cat_${cat.name.lowercase()}")
                    )
                }
            }

            // Board Stopwatch & Match Counter Bar
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = SurfaceCard,
                border = BorderStroke(1.dp, SubtleBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Timer,
                            contentDescription = "Board elapsed time",
                            tint = AmberAccent,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = String.format(Locale.US, "%.1fs", elapsedSec),
                            fontFamily = JetBrainsMonoFontFamily,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = AmberAccent
                        )
                    }
                    Text(
                        text = "${matchedIds.size}/5 PAIRED",
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = if (roundFinished) EmeraldAccent else IndigoBright
                    )
                    Text(
                        text = "Boards: $roundsCompleted",
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 11.sp,
                        color = MutedText
                    )
                }
            }

            // Column Headers
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = category.leftHeader.uppercase(),
                    fontFamily = JetBrainsMonoFontFamily,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = DimText,
                    modifier = Modifier.weight(1f).padding(start = 4.dp)
                )
                Text(
                    text = category.rightHeader.uppercase(),
                    fontFamily = JetBrainsMonoFontFamily,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = DimText,
                    modifier = Modifier.weight(1f).padding(start = 4.dp)
                )
            }

            // 5x5 Two-Column Board
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Left column
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    leftItems.forEachIndexed { idx, pair ->
                        val isMatched = pair.id in matchedIds
                        val isSelected = selectedLeftId == pair.id
                        val isError = errorFlashPair?.first == pair.id
                        MatchCardTile(
                            text = pair.left,
                            isMatched = isMatched,
                            isSelected = isSelected,
                            isError = isError,
                            onClick = {
                                if (isMatched) return@MatchCardTile
                                if (selectedRightId != null) {
                                    evaluateSelection(pair.id, selectedRightId!!)
                                } else {
                                    selectedLeftId = if (isSelected) null else pair.id
                                }
                            },
                            modifier = Modifier.testTag("match_left_$idx")
                        )
                    }
                }

                // Right column
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    rightItems.forEachIndexed { idx, pair ->
                        val isMatched = pair.id in matchedIds
                        val isSelected = selectedRightId == pair.id
                        val isError = errorFlashPair?.second == pair.id
                        MatchCardTile(
                            text = pair.right,
                            isMatched = isMatched,
                            isSelected = isSelected,
                            isError = isError,
                            onClick = {
                                if (isMatched) return@MatchCardTile
                                if (selectedLeftId != null) {
                                    evaluateSelection(selectedLeftId!!, pair.id)
                                } else {
                                    selectedRightId = if (isSelected) null else pair.id
                                }
                            },
                            modifier = Modifier.testTag("match_right_$idx")
                        )
                    }
                }
            }

            // Round Cleared Banner
            if (roundFinished) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = EmeraldMutedBg,
                    border = BorderStroke(1.dp, EmeraldAccent.copy(alpha = 0.5f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = EmeraldAccent)
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = "Board Cleared in ${String.format(Locale.US, "%.1fs", elapsedSec)}!",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = EmeraldAccent
                                )
                                Text(
                                    text = "Tap Next Board for 5 fresh SSC pairs.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = PrimaryText
                                )
                            }
                        }
                    }
                }

                Button(
                    onClick = { dealNewBoard() },
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ElectricIndigo,
                        contentColor = PrimaryText
                    ),
                    contentPadding = PaddingValues(vertical = 14.dp),
                    modifier = Modifier.fillMaxWidth().testTag("match_next_board_button")
                ) {
                    Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Deal Next 5×5 Board")
                }
            }

            // On-demand Hinglish Trick for most recent missed pair (or last pair on board clear)
            val trickTarget = lastMissedPair ?: if (roundFinished) pairs.firstOrNull() else null
            if (trickTarget != null) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = SurfaceCard,
                    border = BorderStroke(1.dp, SubtleBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = if (lastMissedPair != null) "MISSED PAIR CORRECTION" else "LOCK IT IN",
                            fontFamily = JetBrainsMonoFontFamily,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (lastMissedPair != null) RoseAccent else IndigoBright
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "${trickTarget.left}  ↔  ${trickTarget.right}",
                            style = MaterialTheme.typography.titleSmall,
                            color = PrimaryText
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        HinglishTrickSection(
                            itemKey = "ga_${trickTarget.id}",
                            itemPrompt = "SSC GA Hinglish memory hook for ${category.label}: ${trickTarget.left} = ${trickTarget.right}",
                            hinglishState = hinglishState,
                            cachedText = aiCache["ga_${trickTarget.id}"],
                            onRequestTrick = onRequestHinglish
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun MatchCardTile(
    text: String,
    isMatched: Boolean,
    isSelected: Boolean,
    isError: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val alpha by animateFloatAsState(
        targetValue = if (isMatched) 0.16f else 1f,
        animationSpec = tween(260),
        label = "matchAlpha"
    )
    val bg by animateColorAsState(
        targetValue = when {
            isError -> RoseMutedBg
            isSelected -> IndigoMutedBg
            isMatched -> EmeraldMutedBg
            else -> ElevatedSurface
        },
        animationSpec = tween(160),
        label = "matchBg"
    )
    val border by animateColorAsState(
        targetValue = when {
            isError -> RoseAccent
            isSelected -> ElectricIndigo
            isMatched -> EmeraldAccent.copy(alpha = 0.4f)
            else -> SubtleBorder
        },
        animationSpec = tween(160),
        label = "matchBorder"
    )

    Surface(
        onClick = onClick,
        enabled = !isMatched,
        shape = RoundedCornerShape(11.dp),
        color = bg,
        border = BorderStroke(if (isSelected || isError) 1.5.dp else 1.dp, border),
        modifier = modifier
            .fillMaxWidth()
            .height(66.dp)
            .alpha(alpha)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 10.dp, vertical = 6.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                color = when {
                    isError -> RoseAccent
                    isSelected -> IndigoBright
                    isMatched -> EmeraldAccent
                    else -> PrimaryText
                },
                textAlign = TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
