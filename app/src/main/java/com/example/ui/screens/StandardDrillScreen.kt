package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.focusable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.filled.Dialpad
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material3.Icon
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
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AlgebraTrigMode
import com.example.data.AlphabetMode
import com.example.data.CalcPoolType
import com.example.data.CheatSheetData
import com.example.data.DrillId
import com.example.data.TableMaxRange
import com.example.data.DrillQuestion
import com.example.data.EnglishData
import com.example.data.GaPyqData
import com.example.data.GaPyqTopic
import com.example.data.MissedItem
import com.example.data.QuantGenerators
import com.example.data.QuantPyqData
import com.example.data.QuantPyqTopic
import com.example.data.ReasoningGenerators
import com.example.data.ReasoningPyqData
import com.example.data.ReasoningPyqTopic
import com.example.data.SpeedTimer
import com.example.data.SpellingMode
import com.example.ui.HinglishUiState
import com.example.ui.components.DrillCheatSheetModal
import com.example.ui.components.DrillTopHeader
import com.example.ui.components.LiveMetricsStrip
import com.example.ui.components.ModeFilterChip
import com.example.ui.components.NumericKeypad
import com.example.ui.components.SessionMissedReview
import com.example.ui.components.ShortcutFeedbackCard
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.PlusJakartaFontFamily
import com.example.ui.theme.SscTheme
import kotlinx.coroutines.delay

private const val AUTO_NEXT_PAUSE_MS = 1400L

@Composable
fun StandardDrillScreen(
    drillId: DrillId,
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

    var quantPyqTopic by remember { mutableStateOf(QuantPyqTopic.ALL) }
    var reasoningPyqTopic by remember { mutableStateOf(ReasoningPyqTopic.ALL) }
    var gaPyqTopic by remember { mutableStateOf(GaPyqTopic.ALL) }
    var calcPools by remember { mutableStateOf(CalcPoolType.entries.toSet()) }
    var tableRange by remember { mutableStateOf(TableMaxRange.UP_TO_25) }
    var tablesExpandOpen by remember { mutableStateOf(false) }
    var useKeypadMode by remember { mutableStateOf(false) }
    var includeSuccessive by remember { mutableStateOf(true) }
    var algebraTrigMode by remember { mutableStateOf(AlgebraTrigMode.MIXED) }
    var alphabetMode by remember { mutableStateOf(AlphabetMode.MIXED) }
    var spellingMode by remember { mutableStateOf(SpellingMode.FIND_CORRECT) }

    var speedTimer by remember { mutableStateOf(SpeedTimer.OFF) }
    var attempted by remember { mutableIntStateOf(0) }
    var correctCount by remember { mutableIntStateOf(0) }
    var streak by remember { mutableIntStateOf(0) }
    var totalResponseMs by remember { mutableLongStateOf(0L) }
    val missedItems = remember { mutableStateListOf<MissedItem>() }
    var showReview by remember { mutableStateOf(false) }

    fun nextQuestion(): DrillQuestion = when (drillId) {
        DrillId.QUANT_PYQ -> QuantPyqData.generateQuestion(quantPyqTopic)
        DrillId.CALC_CORE -> QuantGenerators.generateCalcCore(calcPools, tableRange.maxTable)
        DrillId.FRACTION_PERCENT -> QuantGenerators.generateFractionPercent(includeSuccessive)
        DrillId.ALGEBRA_TRIG -> QuantGenerators.generateAlgebraTrig(algebraTrigMode)
        DrillId.DIVISIBILITY_BLITZ -> QuantGenerators.generateDivisibility()
        DrillId.REASONING_PYQ -> ReasoningPyqData.generateQuestion(reasoningPyqTopic)
        DrillId.ALPHABET_RANK -> ReasoningGenerators.generateAlphabetQuestion(alphabetMode)
        DrillId.ERROR_SPOTTING -> EnglishData.generateErrorSpottingQuestion()
        DrillId.SPELLING_TRAP -> EnglishData.generateSpellingQuestion(spellingMode)
        DrillId.PREPOSITION_CLOZE -> EnglishData.generateClozeQuestion()
        DrillId.VOICE_NARRATION -> EnglishData.generateVoiceNarrationQuestion()
        DrillId.GA_PYQ -> GaPyqData.generateQuestion(gaPyqTopic)
        else -> QuantPyqData.generateQuestion(quantPyqTopic)
    }

    var question by remember(drillId) { mutableStateOf(nextQuestion()) }
    var activeElapsedMs by remember { mutableLongStateOf(0L) }
    var selectedAnswer by remember { mutableStateOf<String?>(null) }
    var isAnswered by remember { mutableStateOf(false) }
    var isTimedOut by remember { mutableStateOf(false) }
    var isHeld by remember { mutableStateOf(false) }
    var autoNextProgress by remember { mutableFloatStateOf(1f) }
    var keypadInput by remember { mutableStateOf("") }

    val isCurrentCorrect = isAnswered && !isTimedOut &&
        selectedAnswer.equals(question.correctAnswer, ignoreCase = true)

    fun advanceToNext() {
        onResetHinglish()
        question = nextQuestion()
        activeElapsedMs = 0L
        selectedAnswer = null
        isAnswered = false
        isTimedOut = false
        isHeld = false
        autoNextProgress = 1f
        keypadInput = ""
    }

    fun submitAnswer(answer: String, timedOut: Boolean = false) {
        if (isAnswered) return
        val elapsedMs = activeElapsedMs.coerceAtLeast(100L)
        isAnswered = true
        isTimedOut = timedOut
        selectedAnswer = answer
        isHeld = false
        autoNextProgress = 1f
        attempted++
        totalResponseMs += elapsedMs

        val isRight = !timedOut && answer.equals(question.correctAnswer, ignoreCase = true)
        if (isRight) {
            correctCount++
            streak++
        } else {
            streak = 0
            missedItems.add(
                MissedItem(
                    prompt = question.prompt,
                    examTag = question.examTag,
                    userAnswer = if (timedOut) "Timeout" else answer,
                    correctAnswer = question.correctAnswer,
                    shortcut = question.shortcut,
                    solutionSteps = question.solutionSteps,
                    aiKey = question.aiTopicKey,
                    aiPayload = question.aiPromptPayload
                )
            )
        }

        if (attempted >= 5) {
            val avgSec = (totalResponseMs.toDouble() / attempted) / 1000.0
            onRecordBestAvg(drillId, avgSec)
        }
    }

    LaunchedEffect(question.id, speedTimer, isAnswered, showReview, showCheatSheet) {
        if (isAnswered || showReview || showCheatSheet) return@LaunchedEffect
        val limitMs = speedTimer.seconds?.times(1000L)
        var lastTick = System.currentTimeMillis()
        while (!isAnswered && !showReview && !showCheatSheet) {
            delay(50L)
            val now = System.currentTimeMillis()
            val dt = (now - lastTick).coerceAtLeast(0L)
            lastTick = now
            activeElapsedMs += dt
            if (limitMs != null && activeElapsedMs >= limitMs) {
                activeElapsedMs = limitMs
                submitAnswer(answer = "Timeout", timedOut = true)
                break
            }
        }
    }

    LaunchedEffect(question.id, isAnswered, isCurrentCorrect, isHeld, showCheatSheet) {
        if (!isAnswered || !isCurrentCorrect || isHeld || showCheatSheet) return@LaunchedEffect
        val startMs = System.currentTimeMillis()
        while (!isHeld && !showCheatSheet) {
            val passed = System.currentTimeMillis() - startMs
            val frac = (1f - passed.toFloat() / AUTO_NEXT_PAUSE_MS).coerceIn(0f, 1f)
            autoNextProgress = frac
            if (passed >= AUTO_NEXT_PAUSE_MS) {
                advanceToNext()
                break
            }
            delay(30L)
        }
    }

    val focusRequester = remember { FocusRequester() }
    LaunchedEffect(showReview, showCheatSheet) {
        if (!showReview && !showCheatSheet) {
            runCatching { focusRequester.requestFocus() }
        }
    }

    val avgSeconds = if (attempted > 0) (totalResponseMs.toDouble() / attempted) / 1000.0 else null
    val effectiveKeypad = useKeypadMode && question.supportsKeypad

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.bg)
            .focusRequester(focusRequester)
            .focusable()
            .onPreviewKeyEvent { event ->
                if (event.type != KeyEventType.KeyDown || showReview || showCheatSheet) return@onPreviewKeyEvent false
                if (isAnswered) {
                    when (event.key) {
                        Key.Enter, Key.NumPadEnter, Key.Spacebar -> { advanceToNext(); true }
                        Key.H -> { if (isCurrentCorrect) isHeld = true; true }
                        else -> false
                    }
                } else {
                    when {
                        question.isBinary -> when (event.key) {
                            Key.Y, Key.One -> { submitAnswer("YES"); true }
                            Key.N, Key.Two -> { submitAnswer("NO"); true }
                            else -> false
                        }
                        effectiveKeypad -> {
                            val digit = keyToDigit(event.key)
                            when {
                                digit != null && keypadInput.length < 7 -> { keypadInput += digit; true }
                                event.key == Key.Backspace && keypadInput.isNotEmpty() -> {
                                    keypadInput = keypadInput.dropLast(1); true
                                }
                                (event.key == Key.Enter || event.key == Key.NumPadEnter) && keypadInput.isNotEmpty() -> {
                                    submitAnswer(keypadInput); true
                                }
                                else -> false
                            }
                        }
                        else -> when (event.key) {
                            Key.One, Key.NumPad1 -> { question.options.getOrNull(0)?.let { submitAnswer(it) }; true }
                            Key.Two, Key.NumPad2 -> { question.options.getOrNull(1)?.let { submitAnswer(it) }; true }
                            Key.Three, Key.NumPad3 -> { question.options.getOrNull(2)?.let { submitAnswer(it) }; true }
                            Key.Four, Key.NumPad4 -> { question.options.getOrNull(3)?.let { submitAnswer(it) }; true }
                            else -> false
                        }
                    }
                }
            },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        DrillTopHeader(
            title = drillId.title,
            speedTimer = if (showReview) null else speedTimer,
            onTimerChange = {
                speedTimer = it
                if (!isAnswered) {
                    activeElapsedMs = 0L
                }
            },
            onOpenCheatSheet = if (showReview) null else ({ showCheatSheet = true }),
            canFinish = !showReview && attempted > 0,
            onFinishSession = {
                if (attempted > 0) {
                    onRecordBestAvg(drillId, (totalResponseMs.toDouble() / attempted) / 1000.0)
                }
                showReview = true
            },
            onBack = onExit
        )

        if (showReview) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .widthIn(max = 640.dp)
            ) {
                SessionMissedReview(
                    drillTitle = drillId.title,
                    attempted = attempted,
                    correct = correctCount,
                    avgSeconds = avgSeconds,
                    missedItems = missedItems,
                    hinglishState = hinglishState,
                    aiCache = aiCache,
                    onRequestTrick = onRequestHinglish,
                    onRestart = {
                        attempted = 0
                        correctCount = 0
                        streak = 0
                        totalResponseMs = 0L
                        missedItems.clear()
                        showReview = false
                        advanceToNext()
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
            DrillModeControls(
                drillId = drillId,
                quantPyqTopic = quantPyqTopic,
                onSelectQuantPyqTopic = { quantPyqTopic = it; advanceToNext() },
                reasoningPyqTopic = reasoningPyqTopic,
                onSelectReasoningPyqTopic = { reasoningPyqTopic = it; advanceToNext() },
                gaPyqTopic = gaPyqTopic,
                onSelectGaPyqTopic = { gaPyqTopic = it; advanceToNext() },
                calcPools = calcPools,
                onToggleCalcPool = { pool ->
                    val next = if (pool in calcPools && calcPools.size > 1) calcPools - pool else calcPools + pool
                    calcPools = next
                    advanceToNext()
                },
                tableRange = tableRange,
                tablesExpandOpen = tablesExpandOpen,
                onOpenTablesExpand = { tablesExpandOpen = true },
                onSelectTableRange = { range ->
                    val changed = tableRange != range
                    tableRange = range
                    if (range == TableMaxRange.UP_TO_25) {
                        tablesExpandOpen = false
                    }
                    if (changed) {
                        advanceToNext()
                    }
                },
                useKeypadMode = useKeypadMode,
                onToggleKeypad = {
                    useKeypadMode = !useKeypadMode
                    keypadInput = ""
                },
                includeSuccessive = includeSuccessive,
                onToggleSuccessive = {
                    includeSuccessive = !includeSuccessive
                    advanceToNext()
                },
                algebraTrigMode = algebraTrigMode,
                onSelectAlgebraTrig = {
                    algebraTrigMode = it
                    advanceToNext()
                },
                alphabetMode = alphabetMode,
                onSelectAlphabetMode = {
                    alphabetMode = it
                    advanceToNext()
                },
                spellingMode = spellingMode,
                onSelectSpellingMode = {
                    spellingMode = it
                    advanceToNext()
                }
            )

            // Elevated Editorial Question Card
            val cardBorder by animateColorAsState(
                targetValue = when {
                    !isAnswered -> colors.border
                    isCurrentCorrect -> colors.emerald
                    else -> colors.rose
                },
                label = "qCardBorder"
            )
            Surface(
                shape = RoundedCornerShape(22.dp),
                color = colors.surface,
                border = BorderStroke(if (isAnswered) 1.5.dp else 1.dp, cardBorder),
                shadowElevation = if (colors.isDark) 0.dp else 5.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 22.dp, vertical = 26.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    if (question.subLabel != null || question.examTag != null) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            question.subLabel?.let { sub ->
                                Text(
                                    text = sub,
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = colors.accentBright,
                                    letterSpacing = 0.7.sp
                                )
                            }
                            if (question.subLabel != null && question.examTag != null) {
                                Spacer(modifier = Modifier.width(8.dp))
                            }
                            question.examTag?.let { tag ->
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = colors.goldSoft,
                                    border = BorderStroke(1.dp, colors.goldBorder)
                                ) {
                                    Text(
                                        text = tag,
                                        fontFamily = JetBrainsMonoFontFamily,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = colors.gold,
                                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                    )
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(14.dp))
                    }

                    if (question.highlightText != null) {
                        HighlightedPromptText(
                            fullText = question.prompt,
                            highlight = question.highlightText!!
                        )
                    } else {
                        Text(
                            text = question.prompt,
                            fontFamily = if (question.isMonoPrompt) JetBrainsMonoFontFamily else PlusJakartaFontFamily,
                            fontSize = if (question.isMonoPrompt) 26.sp else 18.sp,
                            lineHeight = if (question.isMonoPrompt) 35.sp else 26.sp,
                            fontWeight = FontWeight.Bold,
                            color = colors.textPrimary,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            // Input Area: Binary / Keypad / 4-Option Tap
            when {
                question.isBinary -> {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        BinaryOptionButton(
                            label = "YES",
                            shortcut = "Y",
                            isCorrectTarget = question.correctAnswer == "YES",
                            isSelected = selectedAnswer == "YES",
                            isAnswered = isAnswered,
                            onClick = { submitAnswer("YES") },
                            modifier = Modifier.weight(1f).testTag("option_yes")
                        )
                        BinaryOptionButton(
                            label = "NO",
                            shortcut = "N",
                            isCorrectTarget = question.correctAnswer == "NO",
                            isSelected = selectedAnswer == "NO",
                            isAnswered = isAnswered,
                            onClick = { submitAnswer("NO") },
                            modifier = Modifier.weight(1f).testTag("option_no")
                        )
                    }
                }
                effectiveKeypad -> {
                    NumericKeypad(
                        currentInput = keypadInput,
                        enabled = !isAnswered,
                        onDigit = { if (keypadInput.length < 7) keypadInput += it },
                        onBackspace = { if (keypadInput.isNotEmpty()) keypadInput = keypadInput.dropLast(1) },
                        onSubmit = { if (keypadInput.isNotEmpty()) submitAnswer(keypadInput) }
                    )
                }
                else -> {
                    val optionLetters = listOf("A", "B", "C", "D")
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        question.options.forEachIndexed { idx, opt ->
                            val isCorrectOpt = opt == question.correctAnswer
                            val isSelected = selectedAnswer == opt
                            val bg by animateColorAsState(
                                targetValue = when {
                                    !isAnswered -> colors.surface
                                    isCorrectOpt -> colors.emeraldSoft
                                    isSelected -> colors.roseSoft
                                    else -> colors.surface
                                },
                                label = "optBg"
                            )
                            val border by animateColorAsState(
                                targetValue = when {
                                    !isAnswered -> colors.border
                                    isCorrectOpt -> colors.emerald
                                    isSelected -> colors.rose
                                    else -> colors.border.copy(alpha = 0.5f)
                                },
                                label = "optBorder"
                            )
                            Surface(
                                onClick = { if (!isAnswered) submitAnswer(opt) },
                                shape = RoundedCornerShape(15.dp),
                                color = bg,
                                border = BorderStroke(if (isAnswered && (isCorrectOpt || isSelected)) 1.5.dp else 1.dp, border),
                                shadowElevation = if (!colors.isDark && !isAnswered) 2.dp else 0.dp,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("drill_option_${idx + 1}")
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
                                            isAnswered && isCorrectOpt -> colors.emerald
                                            isAnswered && isSelected -> colors.rose
                                            else -> colors.surfaceElevated
                                        },
                                        modifier = Modifier.size(30.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(
                                                text = optionLetters.getOrElse(idx) { "${idx + 1}" },
                                                fontFamily = JetBrainsMonoFontFamily,
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = if (isAnswered && (isCorrectOpt || isSelected)) colors.onAccent else colors.textMuted
                                            )
                                        }
                                    }
                                    Spacer(modifier = Modifier.width(13.dp))
                                    Text(
                                        text = opt,
                                        fontFamily = if (question.isMonoPrompt) JetBrainsMonoFontFamily else PlusJakartaFontFamily,
                                        fontSize = if (question.isMonoPrompt) 17.sp else 14.5.sp,
                                        lineHeight = 20.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = when {
                                            isAnswered && isCorrectOpt -> colors.emerald
                                            isAnswered && isSelected -> colors.rose
                                            else -> colors.textPrimary
                                        },
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (isAnswered && isCorrectOpt) {
                                        Icon(Icons.Default.Check, contentDescription = "Correct", tint = colors.emerald, modifier = Modifier.size(19.dp))
                                    } else if (isAnswered && isSelected) {
                                        Icon(Icons.Default.Close, contentDescription = "Wrong", tint = colors.rose, modifier = Modifier.size(19.dp))
                                    }
                                }
                            }
                        }
                    }
                }
            }

            if (isAnswered) {
                ShortcutFeedbackCard(
                    isCorrect = isCurrentCorrect,
                    isTimedOut = isTimedOut,
                    isHeld = isHeld,
                    autoNextProgress = autoNextProgress,
                    correctAnswer = question.correctAnswer,
                    shortcut = question.shortcut,
                    solutionSteps = question.solutionSteps,
                    aiKey = question.aiTopicKey,
                    aiPayload = question.aiPromptPayload,
                    hinglishState = hinglishState,
                    cachedAiText = aiCache[question.aiTopicKey],
                    onHold = { isHeld = true },
                    onRequestHinglish = onRequestHinglish,
                    onNext = { advanceToNext() }
                )
            }
        }
    }

    if (showCheatSheet) {
        DrillCheatSheetModal(
            cheatSheet = CheatSheetData.forDrill(drillId),
            onDismiss = { showCheatSheet = false }
        )
    }
}

@Composable
private fun DrillModeControls(
    drillId: DrillId,
    quantPyqTopic: QuantPyqTopic,
    onSelectQuantPyqTopic: (QuantPyqTopic) -> Unit,
    reasoningPyqTopic: ReasoningPyqTopic,
    onSelectReasoningPyqTopic: (ReasoningPyqTopic) -> Unit,
    gaPyqTopic: GaPyqTopic,
    onSelectGaPyqTopic: (GaPyqTopic) -> Unit,
    calcPools: Set<CalcPoolType>,
    onToggleCalcPool: (CalcPoolType) -> Unit,
    tableRange: TableMaxRange,
    tablesExpandOpen: Boolean,
    onOpenTablesExpand: () -> Unit,
    onSelectTableRange: (TableMaxRange) -> Unit,
    useKeypadMode: Boolean,
    onToggleKeypad: () -> Unit,
    includeSuccessive: Boolean,
    onToggleSuccessive: () -> Unit,
    algebraTrigMode: AlgebraTrigMode,
    onSelectAlgebraTrig: (AlgebraTrigMode) -> Unit,
    alphabetMode: AlphabetMode,
    onSelectAlphabetMode: (AlphabetMode) -> Unit,
    spellingMode: SpellingMode,
    onSelectSpellingMode: (SpellingMode) -> Unit
) {
    val colors = SscTheme.colors
    val scrollState = rememberScrollState()
    when (drillId) {
        DrillId.QUANT_PYQ -> {
            Row(
                modifier = Modifier.fillMaxWidth().horizontalScroll(scrollState),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                QuantPyqTopic.entries.forEach { topic ->
                    ModeFilterChip(
                        label = topic.label,
                        selected = topic == quantPyqTopic,
                        onClick = { onSelectQuantPyqTopic(topic) },
                        modifier = Modifier.testTag("quant_topic_${topic.name.lowercase()}")
                    )
                }
            }
        }
        DrillId.REASONING_PYQ -> {
            Row(
                modifier = Modifier.fillMaxWidth().horizontalScroll(scrollState),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                ReasoningPyqTopic.entries.forEach { topic ->
                    ModeFilterChip(
                        label = topic.label,
                        selected = topic == reasoningPyqTopic,
                        onClick = { onSelectReasoningPyqTopic(topic) },
                        modifier = Modifier.testTag("reasoning_topic_${topic.name.lowercase()}")
                    )
                }
            }
        }
        DrillId.GA_PYQ -> {
            Row(
                modifier = Modifier.fillMaxWidth().horizontalScroll(scrollState),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                GaPyqTopic.entries.forEach { topic ->
                    ModeFilterChip(
                        label = topic.label,
                        selected = topic == gaPyqTopic,
                        onClick = { onSelectGaPyqTopic(topic) },
                        modifier = Modifier.testTag("ga_topic_${topic.name.lowercase()}")
                    )
                }
            }
        }
        DrillId.CALC_CORE -> {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth().horizontalScroll(scrollState),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        onClick = onToggleKeypad,
                        shape = RoundedCornerShape(10.dp),
                        color = if (useKeypadMode) colors.goldSoft else colors.surface,
                        border = BorderStroke(1.dp, if (useKeypadMode) colors.gold else colors.border),
                        modifier = Modifier.testTag("toggle_keypad_mode")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 11.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = if (useKeypadMode) Icons.Default.Dialpad else Icons.Default.GridView,
                                contentDescription = "Toggle keypad or 4-option tap mode",
                                tint = if (useKeypadMode) colors.gold else colors.textMuted,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(5.dp))
                            Text(
                                text = if (useKeypadMode) "Keypad" else "4-Tap",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = if (useKeypadMode) colors.gold else colors.textPrimary
                            )
                        }
                    }
                    CalcPoolType.entries.forEach { pool ->
                        val checked = pool in calcPools
                        val poolLabel = if (pool == CalcPoolType.TABLES) {
                            "Tables 13–${tableRange.maxTable}"
                        } else {
                            pool.label
                        }
                        ModeFilterChip(
                            label = (if (checked) "✓ " else "") + poolLabel,
                            selected = checked,
                            onClick = { onToggleCalcPool(pool) },
                            modifier = Modifier.testTag("calc_pool_${pool.name.lowercase()}")
                        )
                    }
                }
                if (CalcPoolType.TABLES in calcPools) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "TABLES CAP",
                            fontFamily = JetBrainsMonoFontFamily,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = colors.textDim,
                            letterSpacing = 0.6.sp
                        )
                        if (!tablesExpandOpen && tableRange == TableMaxRange.UP_TO_25) {
                            ModeFilterChip(
                                label = "✓ Max 25",
                                selected = true,
                                onClick = onOpenTablesExpand,
                                modifier = Modifier.testTag("tables_cap_25")
                            )
                            ModeFilterChip(
                                label = "Expand > 25 ▸",
                                selected = false,
                                onClick = onOpenTablesExpand,
                                modifier = Modifier.testTag("tables_expand_toggle")
                            )
                        } else {
                            TableMaxRange.entries.forEach { range ->
                                val active = range == tableRange
                                ModeFilterChip(
                                    label = (if (active) "✓ " else "") + range.chipLabel,
                                    selected = active,
                                    onClick = { onSelectTableRange(range) },
                                    modifier = Modifier.testTag("tables_cap_${range.maxTable}")
                                )
                            }
                        }
                    }
                }
            }
        }
        DrillId.FRACTION_PERCENT -> {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                ModeFilterChip(
                    label = if (includeSuccessive) "✓ Successive % ON" else "Successive % OFF",
                    selected = includeSuccessive,
                    onClick = onToggleSuccessive,
                    modifier = Modifier.testTag("toggle_successive")
                )
            }
        }
        DrillId.ALGEBRA_TRIG -> {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                AlgebraTrigMode.entries.forEach { m ->
                    ModeFilterChip(
                        label = m.label,
                        selected = m == algebraTrigMode,
                        onClick = { onSelectAlgebraTrig(m) }
                    )
                }
            }
        }
        DrillId.ALPHABET_RANK -> {
            Row(
                modifier = Modifier.fillMaxWidth().horizontalScroll(scrollState),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    onClick = onToggleKeypad,
                    shape = RoundedCornerShape(10.dp),
                    color = if (useKeypadMode) colors.goldSoft else colors.surface,
                    border = BorderStroke(1.dp, if (useKeypadMode) colors.gold else colors.border)
                ) {
                    Text(
                        text = if (useKeypadMode) "Keypad" else "4-Tap",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = if (useKeypadMode) colors.gold else colors.textPrimary,
                        modifier = Modifier.padding(horizontal = 11.dp, vertical = 8.dp)
                    )
                }
                AlphabetMode.entries.forEach { m ->
                    ModeFilterChip(
                        label = m.label,
                        selected = m == alphabetMode,
                        onClick = { onSelectAlphabetMode(m) }
                    )
                }
            }
        }
        DrillId.SPELLING_TRAP -> {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                SpellingMode.entries.forEach { m ->
                    ModeFilterChip(
                        label = m.label,
                        selected = m == spellingMode,
                        onClick = { onSelectSpellingMode(m) }
                    )
                }
            }
        }
        else -> Unit
    }
}

@Composable
private fun HighlightedPromptText(fullText: String, highlight: String) {
    val colors = SscTheme.colors
    val idx = fullText.indexOf(highlight)
    if (idx < 0) {
        Text(
            text = fullText,
            style = MaterialTheme.typography.titleLarge,
            color = colors.textPrimary,
            textAlign = TextAlign.Center
        )
        return
    }
    val annotated = buildAnnotatedString {
        append(fullText.substring(0, idx))
        withStyle(
            SpanStyle(
                color = colors.accentBright,
                background = colors.accentSoft,
                fontWeight = FontWeight.Bold
            )
        ) {
            append(" $highlight ")
        }
        append(fullText.substring(idx + highlight.length))
    }
    Text(
        text = annotated,
        style = MaterialTheme.typography.titleLarge,
        lineHeight = 28.sp,
        color = colors.textPrimary,
        textAlign = TextAlign.Center
    )
}

@Composable
private fun BinaryOptionButton(
    label: String,
    shortcut: String,
    isCorrectTarget: Boolean,
    isSelected: Boolean,
    isAnswered: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = SscTheme.colors
    val bg = when {
        !isAnswered -> colors.surface
        isCorrectTarget -> colors.emeraldSoft
        isSelected -> colors.roseSoft
        else -> colors.surface
    }
    val border = when {
        !isAnswered -> colors.border
        isCorrectTarget -> colors.emerald
        isSelected -> colors.rose
        else -> colors.border
    }
    Surface(
        onClick = { if (!isAnswered) onClick() },
        shape = RoundedCornerShape(16.dp),
        color = bg,
        border = BorderStroke(1.5.dp, border),
        shadowElevation = if (!colors.isDark && !isAnswered) 3.dp else 0.dp,
        modifier = modifier.height(78.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = label,
                fontFamily = JetBrainsMonoFontFamily,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = when {
                    isAnswered && isCorrectTarget -> colors.emerald
                    isAnswered && isSelected -> colors.rose
                    else -> colors.textPrimary
                }
            )
            Text(
                text = "Key [$shortcut]",
                fontFamily = JetBrainsMonoFontFamily,
                fontSize = 10.sp,
                color = colors.textDim
            )
        }
    }
}

private fun keyToDigit(key: Key): String? = when (key) {
    Key.Zero, Key.NumPad0 -> "0"
    Key.One, Key.NumPad1 -> "1"
    Key.Two, Key.NumPad2 -> "2"
    Key.Three, Key.NumPad3 -> "3"
    Key.Four, Key.NumPad4 -> "4"
    Key.Five, Key.NumPad5 -> "5"
    Key.Six, Key.NumPad6 -> "6"
    Key.Seven, Key.NumPad7 -> "7"
    Key.Eight, Key.NumPad8 -> "8"
    Key.Nine, Key.NumPad9 -> "9"
    else -> null
}
