package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.FlipCameraAndroid
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.DrillId
import com.example.data.Flashcard
import com.example.data.FlashcardCategory
import com.example.ui.HinglishUiState
import com.example.ui.components.HinglishTrickSection
import com.example.ui.components.ModeFilterChip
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
import java.util.Locale

@Composable
fun FlashcardScreen(
    allCards: List<Flashcard>,
    hinglishState: HinglishUiState,
    aiCache: Map<String, String>,
    onRequestHinglish: (String, String) -> Unit,
    onResetHinglish: () -> Unit,
    onAddSingleCard: (String, String, FlashcardCategory) -> Unit,
    onImportBulkJson: (String, FlashcardCategory) -> Result<Int>,
    onRecordBestPace: (DrillId, Double) -> Unit,
    onExit: () -> Unit
) {
    BackHandler { onExit() }

    var selectedCategory by remember { mutableStateOf(FlashcardCategory.IDIOMS) }
    val deckQueue = remember { mutableStateListOf<Flashcard>() }
    var clearedCount by remember { mutableIntStateOf(0) }
    var requeuedCount by remember { mutableIntStateOf(0) }
    var isFlipped by remember { mutableStateOf(false) }
    var showAddDialog by remember { mutableStateOf(false) }
    var cardStartMs by remember { mutableLongStateOf(System.currentTimeMillis()) }
    var totalCardMs by remember { mutableLongStateOf(0L) }
    var reviewedActions by remember { mutableIntStateOf(0) }

    fun loadCategoryDeck(cat: FlashcardCategory, source: List<Flashcard> = allCards) {
        onResetHinglish()
        selectedCategory = cat
        deckQueue.clear()
        deckQueue.addAll(source.filter { it.category == cat }.shuffled())
        clearedCount = 0
        requeuedCount = 0
        isFlipped = false
        cardStartMs = System.currentTimeMillis()
    }

    // Initial deck load
    LaunchedEffect(selectedCategory) {
        loadCategoryDeck(selectedCategory, allCards)
    }

    // If user adds custom cards to current category, inject newly added ones at front
    LaunchedEffect(allCards.size) {
        val currentIds = deckQueue.map { it.id }.toSet()
        val newCustom = allCards.filter { it.isCustom && it.category == selectedCategory && it.id !in currentIds }
        if (newCustom.isNotEmpty()) {
            deckQueue.addAll(0, newCustom)
        }
    }

    val currentCard = deckQueue.firstOrNull()

    fun handleForgot() {
        val card = deckQueue.firstOrNull() ?: return
        val elapsed = (System.currentTimeMillis() - cardStartMs).coerceAtLeast(100L)
        totalCardMs += elapsed
        reviewedActions++
        onResetHinglish()
        deckQueue.removeAt(0)
        // Re-queue 3–5 cards later so it resurfaces quickly in this session
        val insertAt = minOf(deckQueue.size, 4)
        deckQueue.add(insertAt, card)
        requeuedCount++
        isFlipped = false
        cardStartMs = System.currentTimeMillis()
    }

    fun handleKnow() {
        if (deckQueue.isEmpty()) return
        val elapsed = (System.currentTimeMillis() - cardStartMs).coerceAtLeast(100L)
        totalCardMs += elapsed
        reviewedActions++
        onResetHinglish()
        deckQueue.removeAt(0)
        clearedCount++
        isFlipped = false
        cardStartMs = System.currentTimeMillis()
        if (reviewedActions >= 5) {
            onRecordBestPace(DrillId.FLASHCARD_DECK, (totalCardMs.toDouble() / reviewedActions) / 1000.0)
        }
    }

    val focusRequester = remember { FocusRequester() }
    LaunchedEffect(showAddDialog) {
        if (!showAddDialog) runCatching { focusRequester.requestFocus() }
    }

    val density = LocalDensity.current.density
    val rotation by animateFloatAsState(
        targetValue = if (isFlipped) 180f else 0f,
        animationSpec = tween(durationMillis = 360, easing = FastOutSlowInEasing),
        label = "cardFlip3d"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBg)
            .focusRequester(focusRequester)
            .focusable()
            .onPreviewKeyEvent { ev ->
                if (ev.type != KeyEventType.KeyDown || showAddDialog || currentCard == null) {
                    return@onPreviewKeyEvent false
                }
                when (ev.key) {
                    Key.Spacebar -> { isFlipped = !isFlipped; true }
                    Key.DirectionLeft -> { handleForgot(); true }
                    Key.DirectionRight -> { handleKnow(); true }
                    else -> false
                }
            },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Custom Header with "+ Add / JSON" button
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onExit,
                modifier = Modifier.minimumInteractiveComponentSize().testTag("flashcard_back_button")
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = PrimaryText)
            }
            Text(
                text = "Flip Deck",
                style = MaterialTheme.typography.titleMedium,
                color = PrimaryText,
                modifier = Modifier.weight(1f)
            )
            Surface(
                onClick = { showAddDialog = true },
                shape = RoundedCornerShape(9.dp),
                color = IndigoMutedBg,
                border = BorderStroke(1.dp, ElectricIndigo.copy(alpha = 0.6f)),
                modifier = Modifier.testTag("add_import_cards_button")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 11.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Add or bulk import JSON", tint = IndigoBright, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Add / JSON",
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = IndigoBright
                    )
                }
            }
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .widthIn(max = 600.dp)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Category Selector
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FlashcardCategory.entries.forEach { cat ->
                    val count = allCards.count { it.category == cat }
                    ModeFilterChip(
                        label = "${cat.label} ($count)",
                        selected = cat == selectedCategory,
                        onClick = { loadCategoryDeck(cat, allCards) },
                        modifier = Modifier.testTag("deck_cat_${cat.name.lowercase()}")
                    )
                }
            }

            // Session Progress Strip
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "REMAINING: ${deckQueue.size}",
                    fontFamily = JetBrainsMonoFontFamily,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryText
                )
                Text(
                    text = "CLEARED: $clearedCount  ·  RE-QUEUED: $requeuedCount",
                    fontFamily = JetBrainsMonoFontFamily,
                    fontSize = 11.sp,
                    color = MutedText
                )
                if (reviewedActions > 0) {
                    val pace = (totalCardMs.toDouble() / reviewedActions) / 1000.0
                    Text(
                        text = String.format(Locale.US, "%.1fs/c", pace),
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 11.sp,
                        color = AmberAccent
                    )
                }
            }

            if (currentCard == null) {
                // Deck Cleared State
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = EmeraldMutedBg,
                    border = BorderStroke(1.dp, EmeraldAccent.copy(alpha = 0.5f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = "Deck cleared",
                            tint = EmeraldAccent,
                            modifier = Modifier.size(44.dp)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "${selectedCategory.label} Cleared!",
                            style = MaterialTheme.typography.headlineSmall,
                            color = EmeraldAccent
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "$clearedCount cards locked in · $requeuedCount re-queued during session.",
                            style = MaterialTheme.typography.bodySmall,
                            color = PrimaryText,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(18.dp))
                        Button(
                            onClick = { loadCategoryDeck(selectedCategory, allCards) },
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = ElectricIndigo, contentColor = PrimaryText)
                        ) {
                            Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Reshuffle Deck")
                        }
                    }
                }
            } else {
                // 3D Flip Card
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(270.dp)
                        .graphicsLayer {
                            rotationY = rotation
                            cameraDistance = 12f * density
                        }
                        .clickable { isFlipped = !isFlipped }
                        .testTag("flashcard_3d_card")
                ) {
                    if (rotation <= 90f) {
                        // FRONT FACE
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = SurfaceCard,
                            border = BorderStroke(1.dp, SubtleBorder),
                            modifier = Modifier.fillMaxSize()
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(22.dp),
                                verticalArrangement = Arrangement.SpaceBetween,
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(6.dp),
                                        color = IndigoMutedBg
                                    ) {
                                        Text(
                                            text = currentCard.tag.ifEmpty { selectedCategory.label }.uppercase(),
                                            fontFamily = JetBrainsMonoFontFamily,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = IndigoBright,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                        )
                                    }
                                    Text(
                                        text = "FRONT",
                                        fontFamily = JetBrainsMonoFontFamily,
                                        fontSize = 10.sp,
                                        color = DimText
                                    )
                                }

                                Text(
                                    text = currentCard.front,
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = PrimaryText,
                                    textAlign = TextAlign.Center,
                                    lineHeight = 30.sp
                                )

                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.FlipCameraAndroid,
                                        contentDescription = "Tap to flip",
                                        tint = DimText,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "Tap card or press [Space] to flip",
                                        fontFamily = JetBrainsMonoFontFamily,
                                        fontSize = 11.sp,
                                        color = DimText
                                    )
                                }
                            }
                        }
                    } else {
                        // BACK FACE (mirrored 180° horizontally so text reads properly)
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = ElevatedSurface,
                            border = BorderStroke(1.5.dp, ElectricIndigo.copy(alpha = 0.7f)),
                            modifier = Modifier
                                .fillMaxSize()
                                .graphicsLayer { rotationY = 180f }
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(22.dp),
                                verticalArrangement = Arrangement.SpaceBetween,
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = currentCard.front,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MutedText,
                                        maxLines = 1,
                                        modifier = Modifier.weight(1f)
                                    )
                                    Text(
                                        text = "ANSWER",
                                        fontFamily = JetBrainsMonoFontFamily,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = EmeraldAccent
                                    )
                                }

                                Text(
                                    text = currentCard.back,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = PrimaryText,
                                    textAlign = TextAlign.Center,
                                    lineHeight = 28.sp
                                )

                                Text(
                                    text = "[←] Forgot (Re-queue)   ·   [→] Know (Clear)",
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontSize = 10.sp,
                                    color = DimText
                                )
                            }
                        }
                    }
                }

                // Forgot / Know Primary Action Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Surface(
                        onClick = { handleForgot() },
                        shape = RoundedCornerShape(13.dp),
                        color = RoseMutedBg,
                        border = BorderStroke(1.2.dp, RoseAccent.copy(alpha = 0.7f)),
                        modifier = Modifier
                            .weight(1f)
                            .height(60.dp)
                            .testTag("flashcard_forgot_button")
                    ) {
                        Row(
                            modifier = Modifier.fillMaxSize(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Icon(Icons.Default.Replay, contentDescription = "Forgot, re-queue card", tint = RoseAccent, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Column {
                                Text(
                                    text = "Forgot",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = RoseAccent
                                )
                                Text(
                                    text = "Re-queue [←]",
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontSize = 10.sp,
                                    color = MutedText
                                )
                            }
                        }
                    }

                    Surface(
                        onClick = { handleKnow() },
                        shape = RoundedCornerShape(13.dp),
                        color = EmeraldMutedBg,
                        border = BorderStroke(1.2.dp, EmeraldAccent.copy(alpha = 0.7f)),
                        modifier = Modifier
                            .weight(1f)
                            .height(60.dp)
                            .testTag("flashcard_know_button")
                    ) {
                        Row(
                            modifier = Modifier.fillMaxSize(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Icon(Icons.Default.Check, contentDescription = "Know, clear card", tint = EmeraldAccent, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Column {
                                Text(
                                    text = "Know",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = EmeraldAccent
                                )
                                Text(
                                    text = "Clear [→]",
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontSize = 10.sp,
                                    color = MutedText
                                )
                            }
                        }
                    }
                }

                // On-demand Gemini Hinglish Trick button directly on Flashcard
                val aiKey = "fc_${currentCard.id}"
                HinglishTrickSection(
                    itemKey = aiKey,
                    itemPrompt = "SSC ${selectedCategory.label} flashcard memory hook: '${currentCard.front}' means '${currentCard.back}'",
                    hinglishState = hinglishState,
                    cachedText = aiCache[aiKey],
                    onRequestTrick = onRequestHinglish
                )
            }
        }
    }

    if (showAddDialog) {
        AddOrImportFlashcardsDialog(
            defaultCategory = selectedCategory,
            onDismiss = { showAddDialog = false },
            onAddSingle = { front, back, cat ->
                onAddSingleCard(front, back, cat)
                showAddDialog = false
            },
            onImportJson = { raw, cat ->
                val res = onImportBulkJson(raw, cat)
                if (res.isSuccess) showAddDialog = false
                res
            }
        )
    }
}

@Composable
private fun AddOrImportFlashcardsDialog(
    defaultCategory: FlashcardCategory,
    onDismiss: () -> Unit,
    onAddSingle: (String, String, FlashcardCategory) -> Unit,
    onImportJson: (String, FlashcardCategory) -> Result<Int>
) {
    var tabIndex by remember { mutableIntStateOf(0) } // 0 = Single, 1 = Bulk JSON
    var chosenCategory by remember { mutableStateOf(defaultCategory) }
    var frontText by remember { mutableStateOf("") }
    var backText by remember { mutableStateOf("") }
    var jsonText by remember { mutableStateOf("") }
    var errorMsg by remember { mutableStateOf<String?>(null) }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = SurfaceCard,
            border = BorderStroke(1.dp, SubtleBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .padding(18.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Add Flashcards",
                        style = MaterialTheme.typography.titleLarge,
                        color = PrimaryText
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Close dialog", tint = MutedText)
                    }
                }

                // Mode tabs
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ModeFilterChip(
                        label = "Single Card",
                        selected = tabIndex == 0,
                        onClick = { tabIndex = 0; errorMsg = null }
                    )
                    ModeFilterChip(
                        label = "Bulk Import JSON",
                        selected = tabIndex == 1,
                        onClick = { tabIndex = 1; errorMsg = null }
                    )
                }

                // Category chips
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    FlashcardCategory.entries.forEach { cat ->
                        ModeFilterChip(
                            label = cat.label,
                            selected = cat == chosenCategory,
                            onClick = { chosenCategory = cat }
                        )
                    }
                }

                val tfColors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = ElectricIndigo,
                    unfocusedBorderColor = SubtleBorder,
                    focusedTextColor = PrimaryText,
                    unfocusedTextColor = PrimaryText,
                    cursorColor = ElectricIndigo,
                    focusedContainerColor = ObsidianBg,
                    unfocusedContainerColor = ObsidianBg
                )

                if (tabIndex == 0) {
                    OutlinedTextField(
                        value = frontText,
                        onValueChange = { frontText = it; errorMsg = null },
                        label = { Text("Front (Prompt / Word / Fact)", color = MutedText) },
                        colors = tfColors,
                        modifier = Modifier.fillMaxWidth().testTag("single_card_front")
                    )
                    OutlinedTextField(
                        value = backText,
                        onValueChange = { backText = it; errorMsg = null },
                        label = { Text("Back (Meaning / Answer)", color = MutedText) },
                        colors = tfColors,
                        minLines = 2,
                        modifier = Modifier.fillMaxWidth().testTag("single_card_back")
                    )
                } else {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Paste JSON array:",
                            style = MaterialTheme.typography.bodySmall,
                            color = MutedText
                        )
                        TextButton(
                            onClick = {
                                jsonText = """[
  {"front": "At sixes and sevens", "back": "In a state of total confusion or disorder", "category": "Idioms"},
  {"front": "Iconoclast", "back": "One who attacks cherished beliefs or institutions", "category": "OWS"}
]"""
                                errorMsg = null
                            }
                        ) {
                            Text("Insert Sample", fontFamily = JetBrainsMonoFontFamily, fontSize = 11.sp, color = IndigoBright)
                        }
                    }
                    OutlinedTextField(
                        value = jsonText,
                        onValueChange = { jsonText = it; errorMsg = null },
                        placeholder = {
                            Text(
                                text = "[{\"front\":\"...\",\"back\":\"...\"}]",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 12.sp,
                                color = DimText
                            )
                        },
                        textStyle = MaterialTheme.typography.bodySmall.copy(fontFamily = JetBrainsMonoFontFamily),
                        colors = tfColors,
                        minLines = 5,
                        maxLines = 8,
                        modifier = Modifier.fillMaxWidth().testTag("bulk_json_input")
                    )
                }

                errorMsg?.let { err ->
                    Text(
                        text = err,
                        style = MaterialTheme.typography.bodySmall,
                        color = RoseAccent
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, SubtleBorder),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Cancel", color = MutedText)
                    }
                    Button(
                        onClick = {
                            if (tabIndex == 0) {
                                if (frontText.isBlank() || backText.isBlank()) {
                                    errorMsg = "Both Front and Back fields are required."
                                } else {
                                    onAddSingle(frontText, backText, chosenCategory)
                                }
                            } else {
                                val res = onImportJson(jsonText, chosenCategory)
                                if (res.isFailure) {
                                    errorMsg = res.exceptionOrNull()?.message ?: "Invalid JSON format."
                                }
                            }
                        },
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = ElectricIndigo, contentColor = PrimaryText),
                        modifier = Modifier.weight(1f).testTag("save_flashcard_button")
                    ) {
                        Text(if (tabIndex == 0) "Add Card" else "Import JSON")
                    }
                }
            }
        }
    }
}
