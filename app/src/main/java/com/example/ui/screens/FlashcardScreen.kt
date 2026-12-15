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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ViewList
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.FlipCameraAndroid
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Style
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
import androidx.compose.material3.minimumInteractiveComponentSize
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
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
import com.example.ui.theme.FrauncesFontFamily
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.SscTheme
import java.util.Locale

@Composable
fun FlashcardScreen(
    allCards: List<Flashcard>,
    masteredIds: Set<String>,
    hinglishState: HinglishUiState,
    aiCache: Map<String, String>,
    onRequestHinglish: (String, String) -> Unit,
    onResetHinglish: () -> Unit,
    onMarkMastered: (String, Boolean) -> Unit,
    onResetCategoryMastery: (FlashcardCategory) -> Unit,
    onAddSingleCard: (String, String, FlashcardCategory) -> Unit,
    onImportBulkJson: (String, FlashcardCategory) -> Result<Int>,
    onRecordBestPace: (DrillId, Double) -> Unit,
    onExit: () -> Unit
) {
    val colors = SscTheme.colors
    BackHandler { onExit() }

    var selectedCategory by remember { mutableStateOf(FlashcardCategory.IDIOMS) }
    var onlyUnmastered by remember { mutableStateOf(true) }
    var isQuickSkimList by remember { mutableStateOf(false) }

    val deckQueue = remember { mutableStateListOf<Flashcard>() }
    var clearedCount by remember { mutableIntStateOf(0) }
    var requeuedCount by remember { mutableIntStateOf(0) }
    var isFlipped by remember { mutableStateOf(false) }
    var showAddDialog by remember { mutableStateOf(false) }
    var cardStartMs by remember { mutableLongStateOf(System.currentTimeMillis()) }
    var totalCardMs by remember { mutableLongStateOf(0L) }
    var reviewedActions by remember { mutableIntStateOf(0) }

    val categoryCards = remember(allCards, selectedCategory) {
        allCards.filter { it.category == selectedCategory }
    }
    val masteredInCategory = remember(categoryCards, masteredIds) {
        categoryCards.count { it.id in masteredIds }
    }

    fun loadCategoryDeck(
        cat: FlashcardCategory,
        filterUnmastered: Boolean = onlyUnmastered,
        source: List<Flashcard> = allCards
    ) {
        onResetHinglish()
        selectedCategory = cat
        onlyUnmastered = filterUnmastered
        val base = source.filter { it.category == cat }
        val filtered = if (filterUnmastered) base.filter { it.id !in masteredIds } else base
        deckQueue.clear()
        deckQueue.addAll(filtered.shuffled())
        clearedCount = 0
        requeuedCount = 0
        isFlipped = false
        cardStartMs = System.currentTimeMillis()
    }

    LaunchedEffect(selectedCategory) {
        loadCategoryDeck(selectedCategory, onlyUnmastered, allCards)
    }

    LaunchedEffect(allCards.size) {
        val currentIds = deckQueue.map { it.id }.toSet()
        val newCustom = allCards.filter { it.isCustom && it.category == selectedCategory && it.id !in currentIds }
        if (newCustom.isNotEmpty()) {
            deckQueue.addAll(0, newCustom)
        }
    }

    val currentCard = deckQueue.firstOrNull()

    fun handleAgain() {
        val card = deckQueue.firstOrNull() ?: return
        val elapsed = (System.currentTimeMillis() - cardStartMs).coerceAtLeast(100L)
        totalCardMs += elapsed
        reviewedActions++
        onResetHinglish()
        onMarkMastered(card.id, false)
        deckQueue.removeAt(0)
        val insertAt = minOf(deckQueue.size, 2)
        deckQueue.add(insertAt, card)
        requeuedCount++
        isFlipped = false
        cardStartMs = System.currentTimeMillis()
    }

    fun handleHard() {
        val card = deckQueue.firstOrNull() ?: return
        val elapsed = (System.currentTimeMillis() - cardStartMs).coerceAtLeast(100L)
        totalCardMs += elapsed
        reviewedActions++
        onResetHinglish()
        onMarkMastered(card.id, false)
        deckQueue.removeAt(0)
        val insertAt = minOf(deckQueue.size, 6)
        deckQueue.add(insertAt, card)
        requeuedCount++
        isFlipped = false
        cardStartMs = System.currentTimeMillis()
    }

    fun handleGotIt() {
        val card = deckQueue.firstOrNull() ?: return
        val elapsed = (System.currentTimeMillis() - cardStartMs).coerceAtLeast(100L)
        totalCardMs += elapsed
        reviewedActions++
        onResetHinglish()
        onMarkMastered(card.id, true)
        deckQueue.removeAt(0)
        clearedCount++
        isFlipped = false
        cardStartMs = System.currentTimeMillis()
        if (reviewedActions >= 5) {
            onRecordBestPace(DrillId.FLASHCARD_DECK, (totalCardMs.toDouble() / reviewedActions) / 1000.0)
        }
    }

    val focusRequester = remember { FocusRequester() }
    LaunchedEffect(showAddDialog, isQuickSkimList) {
        if (!showAddDialog && !isQuickSkimList) runCatching { focusRequester.requestFocus() }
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
            .background(colors.bg)
            .focusRequester(focusRequester)
            .focusable()
            .onPreviewKeyEvent { ev ->
                if (ev.type != KeyEventType.KeyDown || showAddDialog || isQuickSkimList || currentCard == null) {
                    return@onPreviewKeyEvent false
                }
                when (ev.key) {
                    Key.Spacebar -> { isFlipped = !isFlipped; true }
                    Key.DirectionLeft, Key.One, Key.NumPad1 -> { handleAgain(); true }
                    Key.Two, Key.NumPad2 -> { handleHard(); true }
                    Key.DirectionRight, Key.Three, Key.NumPad3 -> { handleGotIt(); true }
                    else -> false
                }
            },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                onClick = onExit,
                shape = CircleShape,
                color = colors.surface,
                border = BorderStroke(1.dp, colors.border),
                shadowElevation = if (colors.isDark) 0.dp else 2.dp,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .size(40.dp)
                    .testTag("flashcard_back_button")
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = colors.textPrimary, modifier = Modifier.size(19.dp))
                }
            }

            Spacer(modifier = Modifier.width(10.dp))

            Text(
                text = "Flip Deck",
                fontFamily = FrauncesFontFamily,
                fontSize = 19.sp,
                fontWeight = FontWeight.SemiBold,
                color = colors.textPrimary,
                modifier = Modifier.weight(1f)
            )

            Surface(
                onClick = { isQuickSkimList = !isQuickSkimList },
                shape = RoundedCornerShape(10.dp),
                color = if (isQuickSkimList) colors.goldSoft else colors.surface,
                border = BorderStroke(1.dp, if (isQuickSkimList) colors.goldBorder else colors.border),
                modifier = Modifier.testTag("toggle_quick_skim_list")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = if (isQuickSkimList) Icons.Default.Style else Icons.AutoMirrored.Filled.ViewList,
                        contentDescription = "Toggle Quick-Skim List View",
                        tint = if (isQuickSkimList) colors.gold else colors.textPrimary,
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(5.dp))
                    Text(
                        text = if (isQuickSkimList) "Flip" else "Skim",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = if (isQuickSkimList) colors.gold else colors.textPrimary
                    )
                }
            }

            Spacer(modifier = Modifier.width(6.dp))

            Surface(
                onClick = { showAddDialog = true },
                shape = RoundedCornerShape(10.dp),
                color = colors.accentSoft,
                border = BorderStroke(1.dp, colors.accent.copy(alpha = 0.4f)),
                modifier = Modifier.testTag("add_import_cards_button")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Add or bulk import JSON", tint = colors.accentBright, modifier = Modifier.size(15.dp))
                    Spacer(modifier = Modifier.width(3.dp))
                    Text(
                        text = "Add",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = colors.accentBright
                    )
                }
            }
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .widthIn(max = 620.dp)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 18.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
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
                        onClick = { loadCategoryDeck(cat, onlyUnmastered, allCards) },
                        modifier = Modifier.testTag("deck_cat_${cat.name.lowercase()}")
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    ModeFilterChip(
                        label = "To Review (${categoryCards.size - masteredInCategory})",
                        selected = onlyUnmastered,
                        onClick = { loadCategoryDeck(selectedCategory, true, allCards) },
                        modifier = Modifier.testTag("filter_to_review")
                    )
                    ModeFilterChip(
                        label = "All (${categoryCards.size})",
                        selected = !onlyUnmastered,
                        onClick = { loadCategoryDeck(selectedCategory, false, allCards) },
                        modifier = Modifier.testTag("filter_all_cards")
                    )
                }

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = if (masteredInCategory == categoryCards.size && categoryCards.isNotEmpty()) colors.emeraldSoft else colors.surface,
                    border = BorderStroke(1.dp, if (masteredInCategory > 0) colors.emerald.copy(alpha = 0.45f) else colors.border)
                ) {
                    Text(
                        text = "Mastered $masteredInCategory/${categoryCards.size}",
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (masteredInCategory > 0) colors.emerald else colors.textMuted,
                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp)
                    )
                }
            }

            if (isQuickSkimList) {
                val skimList = if (onlyUnmastered) categoryCards.filter { it.id !in masteredIds } else categoryCards
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "QUICK-SKIM CHEAT LIST (${skimList.size})",
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = colors.gold
                    )
                    if (masteredInCategory > 0) {
                        TextButton(
                            onClick = {
                                onResetCategoryMastery(selectedCategory)
                                loadCategoryDeck(selectedCategory, onlyUnmastered, allCards)
                            }
                        ) {
                            Text("Reset Mastery", style = MaterialTheme.typography.labelMedium, color = colors.textMuted)
                        }
                    }
                }

                if (skimList.isEmpty()) {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = colors.emeraldSoft,
                        border = BorderStroke(1.dp, colors.emerald.copy(alpha = 0.45f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(22.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "Every card in ${selectedCategory.label} is mastered!",
                                style = MaterialTheme.typography.titleMedium,
                                color = colors.emerald
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "Switch to 'All' above to revise them or Reset Mastery to study fresh.",
                                style = MaterialTheme.typography.bodySmall,
                                color = colors.textPrimary,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                } else {
                    skimList.forEach { card ->
                        val isMastered = card.id in masteredIds
                        Surface(
                            shape = RoundedCornerShape(15.dp),
                            color = colors.surface,
                            border = BorderStroke(1.dp, if (isMastered) colors.emerald.copy(alpha = 0.45f) else colors.border),
                            shadowElevation = if (colors.isDark) 0.dp else 2.dp,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 15.dp, vertical = 13.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = card.front,
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = colors.textPrimary
                                    )
                                    Spacer(modifier = Modifier.height(3.dp))
                                    Text(
                                        text = card.back,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = colors.textMuted,
                                        lineHeight = 18.sp
                                    )
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Surface(
                                    onClick = { onMarkMastered(card.id, !isMastered) },
                                    shape = CircleShape,
                                    color = if (isMastered) colors.emeraldSoft else colors.surfaceElevated,
                                    border = BorderStroke(1.dp, if (isMastered) colors.emerald else colors.border)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = if (isMastered) "Mark unmastered" else "Mark mastered",
                                        tint = if (isMastered) colors.emerald else colors.textDim,
                                        modifier = Modifier.padding(8.dp).size(16.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "QUEUE: ${deckQueue.size}",
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = colors.textPrimary
                    )
                    Text(
                        text = "GOT IT: $clearedCount  ·  RE-QUEUED: $requeuedCount",
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 11.sp,
                        color = colors.textMuted
                    )
                    if (reviewedActions > 0) {
                        val pace = (totalCardMs.toDouble() / reviewedActions) / 1000.0
                        Text(
                            text = String.format(Locale.US, "%.1fs/c", pace),
                            fontFamily = JetBrainsMonoFontFamily,
                            fontSize = 11.sp,
                            color = colors.gold
                        )
                    }
                }

                if (currentCard == null) {
                    Surface(
                        shape = RoundedCornerShape(22.dp),
                        color = colors.emeraldSoft,
                        border = BorderStroke(1.dp, colors.emerald.copy(alpha = 0.5f)),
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
                                tint = colors.emerald,
                                modifier = Modifier.size(46.dp)
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "${selectedCategory.label} Cleared!",
                                style = MaterialTheme.typography.headlineSmall,
                                color = colors.emerald
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "Mastered $masteredInCategory/${categoryCards.size} cards in this deck.",
                                style = MaterialTheme.typography.bodySmall,
                                color = colors.textPrimary,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(18.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                OutlinedButton(
                                    onClick = {
                                        onResetCategoryMastery(selectedCategory)
                                        loadCategoryDeck(selectedCategory, false, allCards)
                                    },
                                    shape = RoundedCornerShape(12.dp),
                                    border = BorderStroke(1.dp, colors.emerald.copy(alpha = 0.6f))
                                ) {
                                    Text("Reset Mastery", color = colors.textPrimary)
                                }
                                Button(
                                    onClick = { loadCategoryDeck(selectedCategory, false, allCards) },
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = colors.accent, contentColor = colors.onAccent)
                                ) {
                                    Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Review All")
                                }
                            }
                        }
                    }
                } else {
                    // Luxury 3D Flip Card
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(280.dp)
                            .graphicsLayer {
                                rotationY = rotation
                                cameraDistance = 12f * density
                            }
                            .clickable { isFlipped = !isFlipped }
                            .testTag("flashcard_3d_card")
                    ) {
                        if (rotation <= 90f) {
                            Surface(
                                shape = RoundedCornerShape(24.dp),
                                color = colors.surface,
                                border = BorderStroke(1.dp, colors.border),
                                shadowElevation = if (colors.isDark) 0.dp else 7.dp,
                                modifier = Modifier.fillMaxSize()
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(
                                            Brush.verticalGradient(
                                                colors = listOf(
                                                    colors.accent.copy(alpha = if (colors.isDark) 0.12f else 0.05f),
                                                    Color.Transparent
                                                )
                                            )
                                        )
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .padding(24.dp),
                                        verticalArrangement = Arrangement.SpaceBetween,
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Surface(
                                                shape = RoundedCornerShape(7.dp),
                                                color = colors.accentSoft
                                            ) {
                                                Text(
                                                    text = currentCard.tag.ifEmpty { selectedCategory.label }.uppercase(),
                                                    fontFamily = JetBrainsMonoFontFamily,
                                                    fontSize = 10.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = colors.accentBright,
                                                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                                                )
                                            }
                                            Text(
                                                text = if (currentCard.id in masteredIds) "MASTERED · FRONT" else "FRONT",
                                                fontFamily = JetBrainsMonoFontFamily,
                                                fontSize = 10.sp,
                                                color = if (currentCard.id in masteredIds) colors.emerald else colors.textDim
                                            )
                                        }

                                        Text(
                                            text = currentCard.front,
                                            fontFamily = FrauncesFontFamily,
                                            fontSize = 24.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = colors.textPrimary,
                                            textAlign = TextAlign.Center,
                                            lineHeight = 32.sp
                                        )

                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(
                                                imageVector = Icons.Default.FlipCameraAndroid,
                                                contentDescription = "Tap to flip",
                                                tint = colors.textDim,
                                                modifier = Modifier.size(14.dp)
                                            )
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text(
                                                text = "Tap card or press [Space] to reveal",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = colors.textDim
                                            )
                                        }
                                    }
                                }
                            }
                        } else {
                            Surface(
                                shape = RoundedCornerShape(24.dp),
                                color = colors.surface,
                                border = BorderStroke(1.5.dp, colors.accent.copy(alpha = 0.65f)),
                                shadowElevation = if (colors.isDark) 0.dp else 7.dp,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .graphicsLayer { rotationY = 180f }
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(
                                            Brush.verticalGradient(
                                                colors = listOf(
                                                    colors.emerald.copy(alpha = if (colors.isDark) 0.14f else 0.06f),
                                                    Color.Transparent
                                                )
                                            )
                                        )
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .padding(24.dp),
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
                                                color = colors.textMuted,
                                                maxLines = 1,
                                                modifier = Modifier.weight(1f)
                                            )
                                            Text(
                                                text = "ANSWER",
                                                fontFamily = JetBrainsMonoFontFamily,
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = colors.emerald
                                            )
                                        }

                                        Text(
                                            text = currentCard.back,
                                            style = MaterialTheme.typography.titleLarge,
                                            color = colors.textPrimary,
                                            textAlign = TextAlign.Center,
                                            lineHeight = 27.sp
                                        )

                                        Text(
                                            text = "[1] Again (+2) · [2] Hard (+6) · [3] Got It",
                                            fontFamily = JetBrainsMonoFontFamily,
                                            fontSize = 10.sp,
                                            color = colors.textDim
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(9.dp)
                    ) {
                        Surface(
                            onClick = { handleAgain() },
                            shape = RoundedCornerShape(14.dp),
                            color = colors.roseSoft,
                            border = BorderStroke(1.dp, colors.rose.copy(alpha = 0.55f)),
                            modifier = Modifier
                                .weight(1f)
                                .height(62.dp)
                                .testTag("flashcard_again_button")
                        ) {
                            Column(
                                modifier = Modifier.fillMaxSize(),
                                verticalArrangement = Arrangement.Center,
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Replay, contentDescription = "Again", tint = colors.rose, modifier = Modifier.size(15.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Again", style = MaterialTheme.typography.labelLarge, color = colors.rose)
                                }
                                Text(
                                    text = "+2 cards",
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontSize = 10.sp,
                                    color = colors.textMuted
                                )
                            }
                        }

                        Surface(
                            onClick = { handleHard() },
                            shape = RoundedCornerShape(14.dp),
                            color = colors.goldSoft,
                            border = BorderStroke(1.dp, colors.goldBorder),
                            modifier = Modifier
                                .weight(1f)
                                .height(62.dp)
                                .testTag("flashcard_hard_button")
                        ) {
                            Column(
                                modifier = Modifier.fillMaxSize(),
                                verticalArrangement = Arrangement.Center,
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Schedule, contentDescription = "Hard", tint = colors.gold, modifier = Modifier.size(15.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Hard", style = MaterialTheme.typography.labelLarge, color = colors.gold)
                                }
                                Text(
                                    text = "+6 cards",
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontSize = 10.sp,
                                    color = colors.textMuted
                                )
                            }
                        }

                        Surface(
                            onClick = { handleGotIt() },
                            shape = RoundedCornerShape(14.dp),
                            color = colors.emeraldSoft,
                            border = BorderStroke(1.dp, colors.emerald.copy(alpha = 0.55f)),
                            modifier = Modifier
                                .weight(1f)
                                .height(62.dp)
                                .testTag("flashcard_got_it_button")
                        ) {
                            Column(
                                modifier = Modifier.fillMaxSize(),
                                verticalArrangement = Arrangement.Center,
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Check, contentDescription = "Got It", tint = colors.emerald, modifier = Modifier.size(15.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Got It", style = MaterialTheme.typography.labelLarge, color = colors.emerald)
                                }
                                Text(
                                    text = "Mastered",
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontSize = 10.sp,
                                    color = colors.textMuted
                                )
                            }
                        }
                    }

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
    val colors = SscTheme.colors
    var tabIndex by remember { mutableIntStateOf(0) }
    var chosenCategory by remember { mutableStateOf(defaultCategory) }
    var frontText by remember { mutableStateOf("") }
    var backText by remember { mutableStateOf("") }
    var jsonText by remember { mutableStateOf("") }
    var errorMsg by remember { mutableStateOf<String?>(null) }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(22.dp),
            color = colors.surface,
            border = BorderStroke(1.dp, colors.border),
            shadowElevation = 12.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .padding(20.dp)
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
                        fontFamily = FrauncesFontFamily,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = colors.textPrimary
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Close dialog", tint = colors.textMuted)
                    }
                }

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
                    focusedBorderColor = colors.accent,
                    unfocusedBorderColor = colors.border,
                    focusedTextColor = colors.textPrimary,
                    unfocusedTextColor = colors.textPrimary,
                    cursorColor = colors.accent,
                    focusedContainerColor = colors.bg,
                    unfocusedContainerColor = colors.bg
                )

                if (tabIndex == 0) {
                    OutlinedTextField(
                        value = frontText,
                        onValueChange = { frontText = it; errorMsg = null },
                        label = { Text("Front (Prompt / Word / Fact)", color = colors.textMuted) },
                        colors = tfColors,
                        modifier = Modifier.fillMaxWidth().testTag("single_card_front")
                    )
                    OutlinedTextField(
                        value = backText,
                        onValueChange = { backText = it; errorMsg = null },
                        label = { Text("Back (Meaning / Answer)", color = colors.textMuted) },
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
                            color = colors.textMuted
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
                            Text("Insert Sample", style = MaterialTheme.typography.labelMedium, color = colors.accentBright)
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
                                color = colors.textDim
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
                        color = colors.rose
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, colors.border),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Cancel", color = colors.textMuted)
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
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = colors.accent, contentColor = colors.onAccent),
                        modifier = Modifier.weight(1f).testTag("save_flashcard_button")
                    ) {
                        Text(if (tabIndex == 0) "Add Card" else "Import JSON")
                    }
                }
            }
        }
    }
}
