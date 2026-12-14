package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.focusable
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
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Dialpad
import androidx.compose.material.icons.filled.GridView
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
import com.example.data.DrillId
import com.example.data.DrillQuestion
import com.example.data.EnglishData
import com.example.data.MissedItem
import com.example.data.QuantGenerators
import com.example.data.ReasoningGenerators
import com.example.data.SpeedTimer
import com.example.data.SpellingMode
import com.example.ui.HinglishUiState
import com.example.ui.components.DrillTopHeader
import com.example.ui.components.HinglishTrickSection
import com.example.ui.components.LiveMetricsStrip
import com.example.ui.components.ModeFilterChip
import com.example.ui.components.NumericKeypad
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
fun StandardDrillScreen(
    drillId: DrillId,
    hinglishState: HinglishUiState,
    aiCache: Map<String, String>,
    onRequestHinglish: (String, String) -> Unit,
    onResetHinglish: () -> Unit,
    onRecordBestAvg: (DrillId, Double) -> Unit,
    onExit: () -> Unit
) {
    BackHandler { onExit() }

    // Drill-specific configuration state
    var calcPools by remember { mutableStateOf(CalcPoolType.entries.toSet()) }
    var useKeypadMode by remember { mutableStateOf(false) }
    var includeSuccessive by remember { mutableStateOf(true) }
    var algebraTrigMode by remember { mutableStateOf(AlgebraTrigMode.MIXED) }
    var alphabetMode by remember { mutableStateOf(AlphabetMode.MIXED) }
    var spellingMode by remember { mutableStateOf(SpellingMode.FIND_CORRECT) }

    // Speed timer & session stats
    var speedTimer by remember { mutableStateOf(SpeedTimer.FIVE_SEC) }
    var attempted by remember { mutableIntStateOf(0) }
    var correctCount by remember { mutableIntStateOf(0) }
    var streak by remember { mutableIntStateOf(0) }
    var totalResponseMs by remember { mutableLongStateOf(0L) }
    val missedItems = remember { mutableStateListOf<MissedItem>() }
    var showReview by remember { mutableStateOf(false) }

    fun nextQuestion(): DrillQuestion = when (drillId) {
        DrillId.CALC_CORE -> QuantGenerators.generateCalcCore(calcPools)
        DrillId.FRACTION_PERCENT -> QuantGenerators.generateFractionPercent(includeSuccessive)
        DrillId.ALGEBRA_TRIG -> QuantGenerators.generateAlgebraTrig(algebraTrigMode)
        DrillId.DIVISIBILITY_BLITZ -> QuantGenerators.generateDivisibility()
        DrillId.ALPHABET_RANK -> ReasoningGenerators.generateAlphabetQuestion(alphabetMode)
        DrillId.SPELLING_TRAP -> EnglishData.generateSpellingQuestion(spellingMode)
        DrillId.PREPOSITION_CLOZE -> EnglishData.generateClozeQuestion()
        DrillId.VOICE_NARRATION -> EnglishData.generateVoiceNarrationQuestion()
        else -> QuantGenerators.generateCalcCore(calcPools)
    }

    var question by remember(drillId) { mutableStateOf(nextQuestion()) }
    var questionStartMs by remember { mutableLongStateOf(System.currentTimeMillis()) }
    var selectedAnswer by remember { mutableStateOf<String?>(null) }
    var isAnswered by remember { mutableStateOf(false) }
    var isTimedOut by remember { mutableStateOf(false) }
    var keypadInput by remember { mutableStateOf("") }
    var remainingMs by remember { mutableLongStateOf((speedTimer.seconds ?: 0) * 1000L) }

    fun advanceToNext() {
        onResetHinglish()
        question = nextQuestion()
        questionStartMs = System.currentTimeMillis()
        selectedAnswer = null
        isAnswered = false
        isTimedOut = false
        keypadInput = ""
        remainingMs = (speedTimer.seconds ?: 0) * 1000L
    }

    fun submitAnswer(answer: String, timedOut: Boolean = false) {
        if (isAnswered) return
        val elapsedMs = (System.currentTimeMillis() - questionStartMs).coerceAtLeast(50L)
        isAnswered = true
        isTimedOut = timedOut
        selectedAnswer = answer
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
                    userAnswer = if (timedOut) "Timeout" else answer,
                    correctAnswer = question.correctAnswer,
                    explanation = question.explanation,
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

    // Auto-advance after 350ms on correct answer
    LaunchedEffect(question.id, isAnswered, selectedAnswer, isTimedOut) {
        if (isAnswered && !isTimedOut && selectedAnswer.equals(question.correctAnswer, ignoreCase = true)) {
            delay(350L)
            advanceToNext()
        }
    }

    // Speed countdown timer
    LaunchedEffect(question.id, speedTimer, isAnswered, showReview) {
        val totalSec = speedTimer.seconds
        if (totalSec == null || isAnswered || showReview) {
            remainingMs = (totalSec ?: 0) * 1000L
            return@LaunchedEffect
        }
        val totalMs = totalSec * 1000L
        remainingMs = totalMs
        val start = System.currentTimeMillis()
        while (!isAnswered && !showReview) {
            val elapsed = System.currentTimeMillis() - start
            val left = (totalMs - elapsed).coerceAtLeast(0L)
            remainingMs = left
            if (left == 0L) {
                submitAnswer(answer = "Timeout", timedOut = true)
                break
            }
            delay(40L)
        }
    }

    val focusRequester = remember { FocusRequester() }
    LaunchedEffect(showReview) {
        if (!showReview) {
            runCatching { focusRequester.requestFocus() }
        }
    }

    val avgSeconds = if (attempted > 0) (totalResponseMs.toDouble() / attempted) / 1000.0 else null
    val effectiveKeypad = useKeypadMode && question.supportsKeypad

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBg)
            .focusRequester(focusRequester)
            .focusable()
            .onPreviewKeyEvent { event ->
                if (event.type != KeyEventType.KeyDown || showReview) return@onPreviewKeyEvent false
                if (isAnswered) {
                    if (event.key == Key.Enter || event.key == Key.NumPadEnter || event.key == Key.Spacebar) {
                        advanceToNext()
                        return@onPreviewKeyEvent true
                    }
                    return@onPreviewKeyEvent false
                }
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
            },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        DrillTopHeader(
            title = drillId.title,
            speedTimer = if (showReview) null else speedTimer,
            onTimerChange = {
                speedTimer = it
                if (!isAnswered) {
                    remainingMs = (it.seconds ?: 0) * 1000L
                    questionStartMs = System.currentTimeMillis()
                }
            },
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
            // Drill-specific compact configuration bar
            DrillModeControls(
                drillId = drillId,
                calcPools = calcPools,
                onToggleCalcPool = { pool ->
                    val next = if (pool in calcPools && calcPools.size > 1) calcPools - pool else calcPools + pool
                    calcPools = next
                    advanceToNext()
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

            // Main Question Card
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = SurfaceCard,
                border = BorderStroke(
                    1.dp,
                    when {
                        !isAnswered -> SubtleBorder
                        !isTimedOut && selectedAnswer.equals(question.correctAnswer, ignoreCase = true) -> EmeraldAccent
                        else -> RoseAccent
                    }
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 26.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    question.subLabel?.let { sub ->
                        Text(
                            text = sub,
                            fontFamily = JetBrainsMonoFontFamily,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = IndigoBright,
                            letterSpacing = 0.8.sp
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                    }

                    if (question.highlightText != null) {
                        HighlightedPromptText(
                            fullText = question.prompt,
                            highlight = question.highlightText!!
                        )
                    } else {
                        Text(
                            text = question.prompt,
                            fontFamily = if (question.isMonoPrompt) JetBrainsMonoFontFamily else MaterialTheme.typography.headlineSmall.fontFamily,
                            fontSize = if (question.isMonoPrompt) 28.sp else 19.sp,
                            lineHeight = if (question.isMonoPrompt) 36.sp else 27.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryText,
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
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        question.options.forEachIndexed { idx, opt ->
                            val isCorrectOpt = opt == question.correctAnswer
                            val isSelected = selectedAnswer == opt
                            val bg = when {
                                !isAnswered -> ElevatedSurface
                                isCorrectOpt -> EmeraldMutedBg
                                isSelected -> RoseMutedBg
                                else -> SurfaceCard
                            }
                            val border = when {
                                !isAnswered -> SubtleBorder
                                isCorrectOpt -> EmeraldAccent
                                isSelected -> RoseAccent
                                else -> SubtleBorder.copy(alpha = 0.5f)
                            }
                            Surface(
                                onClick = { if (!isAnswered) submitAnswer(opt) },
                                shape = RoundedCornerShape(12.dp),
                                color = bg,
                                border = BorderStroke(if (isAnswered && (isCorrectOpt || isSelected)) 1.5.dp else 1.dp, border),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("drill_option_${idx + 1}")
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 14.dp, vertical = 15.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(6.dp),
                                        color = ObsidianBg,
                                        border = BorderStroke(1.dp, SubtleBorder),
                                        modifier = Modifier.size(26.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(
                                                text = "${idx + 1}",
                                                fontFamily = JetBrainsMonoFontFamily,
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = MutedText
                                            )
                                        }
                                    }
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Text(
                                        text = opt,
                                        fontFamily = if (question.isMonoPrompt) JetBrainsMonoFontFamily else MaterialTheme.typography.titleMedium.fontFamily,
                                        fontSize = if (question.isMonoPrompt) 18.sp else 15.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = when {
                                            isAnswered && isCorrectOpt -> EmeraldAccent
                                            isAnswered && isSelected -> RoseAccent
                                            else -> PrimaryText
                                        },
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (isAnswered && isCorrectOpt) {
                                        Icon(Icons.Default.Check, contentDescription = "Correct", tint = EmeraldAccent, modifier = Modifier.size(18.dp))
                                    } else if (isAnswered && isSelected) {
                                        Icon(Icons.Default.Close, contentDescription = "Wrong", tint = RoseAccent, modifier = Modifier.size(18.dp))
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Post-answer feedback panel (always shown on error/timeout so user reads 1-line rule & optional Hinglish Trick)
            if (isAnswered && (isTimedOut || !selectedAnswer.equals(question.correctAnswer, ignoreCase = true))) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = RoseMutedBg,
                    border = BorderStroke(1.dp, RoseAccent.copy(alpha = 0.5f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = if (isTimedOut) "TIME UP" else "INCORRECT",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = RoseAccent
                            )
                            Text(
                                text = "Ans: ${question.correctAnswer}",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = EmeraldAccent
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = question.explanation,
                            style = MaterialTheme.typography.bodyMedium,
                            color = PrimaryText
                        )
                    }
                }

                HinglishTrickSection(
                    itemKey = question.aiTopicKey,
                    itemPrompt = question.aiPromptPayload,
                    hinglishState = hinglishState,
                    cachedText = aiCache[question.aiTopicKey],
                    onRequestTrick = onRequestHinglish
                )

                Button(
                    onClick = { advanceToNext() },
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ElectricIndigo,
                        contentColor = PrimaryText
                    ),
                    contentPadding = PaddingValues(vertical = 14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("drill_next_button")
                ) {
                    Text(
                        text = "Next Question",
                        style = MaterialTheme.typography.labelLarge
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun DrillModeControls(
    drillId: DrillId,
    calcPools: Set<CalcPoolType>,
    onToggleCalcPool: (CalcPoolType) -> Unit,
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
    val scrollState = rememberScrollState()
    when (drillId) {
        DrillId.CALC_CORE -> {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(scrollState),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    onClick = onToggleKeypad,
                    shape = RoundedCornerShape(8.dp),
                    color = if (useKeypadMode) AmberAccent.copy(alpha = 0.2f) else ElevatedSurface,
                    border = BorderStroke(1.dp, if (useKeypadMode) AmberAccent else SubtleBorder),
                    modifier = Modifier.testTag("toggle_keypad_mode")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 7.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = if (useKeypadMode) Icons.Default.Dialpad else Icons.Default.GridView,
                            contentDescription = "Toggle keypad or 4-option tap mode",
                            tint = if (useKeypadMode) AmberAccent else MutedText,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(5.dp))
                        Text(
                            text = if (useKeypadMode) "Keypad" else "4-Tap",
                            fontFamily = JetBrainsMonoFontFamily,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (useKeypadMode) AmberAccent else PrimaryText
                        )
                    }
                }
                CalcPoolType.entries.forEach { pool ->
                    val checked = pool in calcPools
                    ModeFilterChip(
                        label = (if (checked) "✓ " else "") + pool.label,
                        selected = checked,
                        onClick = { onToggleCalcPool(pool) }
                    )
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
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(scrollState),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Surface(
                    onClick = onToggleKeypad,
                    shape = RoundedCornerShape(8.dp),
                    color = if (useKeypadMode) AmberAccent.copy(alpha = 0.2f) else ElevatedSurface,
                    border = BorderStroke(1.dp, if (useKeypadMode) AmberAccent else SubtleBorder)
                ) {
                    Text(
                        text = if (useKeypadMode) "Keypad" else "4-Tap",
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (useKeypadMode) AmberAccent else PrimaryText,
                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 7.dp)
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
    val idx = fullText.indexOf(highlight)
    if (idx < 0) {
        Text(
            text = fullText,
            style = MaterialTheme.typography.titleLarge,
            color = PrimaryText,
            textAlign = TextAlign.Center
        )
        return
    }
    val annotated = buildAnnotatedString {
        append(fullText.substring(0, idx))
        withStyle(
            SpanStyle(
                color = IndigoBright,
                background = IndigoMutedBg,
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
        color = PrimaryText,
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
    val bg = when {
        !isAnswered -> ElevatedSurface
        isCorrectTarget -> EmeraldMutedBg
        isSelected -> RoseMutedBg
        else -> SurfaceCard
    }
    val border = when {
        !isAnswered -> SubtleBorder
        isCorrectTarget -> EmeraldAccent
        isSelected -> RoseAccent
        else -> SubtleBorder
    }
    Surface(
        onClick = { if (!isAnswered) onClick() },
        shape = RoundedCornerShape(14.dp),
        color = bg,
        border = BorderStroke(1.5.dp, border),
        modifier = modifier.height(74.dp)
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
                    isAnswered && isCorrectTarget -> EmeraldAccent
                    isAnswered && isSelected -> RoseAccent
                    else -> PrimaryText
                }
            )
            Text(
                text = "Key [$shortcut]",
                fontFamily = JetBrainsMonoFontFamily,
                fontSize = 10.sp,
                color = DimText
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
