package com.example

import android.graphics.Color as AndroidColor
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Extension
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Spellcheck
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material.icons.outlined.Dashboard
import androidx.compose.material.icons.outlined.Extension
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material.icons.outlined.Spellcheck
import androidx.compose.material.icons.outlined.Style
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ai.configureAppCheck
import com.example.data.DrillId
import com.example.data.NavSection
import com.example.ui.AppViewModel
import com.example.ui.screens.ChronologyScreen
import com.example.ui.screens.FlashcardScreen
import com.example.ui.screens.HomeDashboardScreen
import com.example.ui.screens.MatchPairScreen
import com.example.ui.screens.OpenDiceDrillScreen
import com.example.ui.screens.StandardDrillScreen
import com.example.ui.theme.DimText
import com.example.ui.theme.ElectricIndigo
import com.example.ui.theme.IndigoBright
import com.example.ui.theme.IndigoMutedBg
import com.example.ui.theme.InterFontFamily
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.PrimaryText
import com.example.ui.theme.SscSprintTheme
import com.example.ui.theme.SubtleBorder
import com.example.ui.theme.SurfaceCard

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // STEP 1: Configure App Check with launch intent BEFORE UI, ViewModels, or Firebase operations
        configureAppCheck(this, intent)

        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT)
        )

        setContent {
            SscSprintTheme {
                SscSprintApp()
            }
        }
    }
}

@Composable
private fun SscSprintApp(
    viewModel: AppViewModel = viewModel()
) {
    val selectedSection by viewModel.selectedSection.collectAsStateWithLifecycle()
    val activeDrill by viewModel.activeDrill.collectAsStateWithLifecycle()
    val bestTimes by viewModel.bestTimes.collectAsStateWithLifecycle()
    val allFlashcards by viewModel.allFlashcards.collectAsStateWithLifecycle()
    val hinglishState by viewModel.hinglishState.collectAsStateWithLifecycle()
    val aiCache by viewModel.aiCache.collectAsStateWithLifecycle()

    if (activeDrill != null) {
        // Fullscreen distraction-free drill arena respecting safeDrawing insets
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(ObsidianBg)
                .windowInsetsPadding(WindowInsets.safeDrawing)
        ) {
            when (val drill = activeDrill!!) {
                DrillId.OPEN_DICE -> OpenDiceDrillScreen(
                    hinglishState = hinglishState,
                    aiCache = aiCache,
                    onRequestHinglish = viewModel::requestHinglishTrick,
                    onResetHinglish = viewModel::resetHinglishState,
                    onRecordBestAvg = viewModel::recordBestAvgTime,
                    onExit = viewModel::exitDrill
                )
                DrillId.MATCH_PAIR_BOARD -> MatchPairScreen(
                    hinglishState = hinglishState,
                    aiCache = aiCache,
                    onRequestHinglish = viewModel::requestHinglishTrick,
                    onResetHinglish = viewModel::resetHinglishState,
                    onRecordBestAvg = viewModel::recordBestAvgTime,
                    onExit = viewModel::exitDrill
                )
                DrillId.HISTORY_CHRONOLOGY -> ChronologyScreen(
                    hinglishState = hinglishState,
                    aiCache = aiCache,
                    onRequestHinglish = viewModel::requestHinglishTrick,
                    onResetHinglish = viewModel::resetHinglishState,
                    onRecordBestAvg = viewModel::recordBestAvgTime,
                    onExit = viewModel::exitDrill
                )
                DrillId.FLASHCARD_DECK -> FlashcardScreen(
                    allCards = allFlashcards,
                    hinglishState = hinglishState,
                    aiCache = aiCache,
                    onRequestHinglish = viewModel::requestHinglishTrick,
                    onResetHinglish = viewModel::resetHinglishState,
                    onAddSingleCard = viewModel::addSingleFlashcard,
                    onImportBulkJson = viewModel::importBulkFlashcards,
                    onRecordBestPace = viewModel::recordBestAvgTime,
                    onExit = viewModel::exitDrill
                )
                else -> StandardDrillScreen(
                    drillId = drill,
                    hinglishState = hinglishState,
                    aiCache = aiCache,
                    onRequestHinglish = viewModel::requestHinglishTrick,
                    onResetHinglish = viewModel::resetHinglishState,
                    onRecordBestAvg = viewModel::recordBestAvgTime,
                    onExit = viewModel::exitDrill
                )
            }
        }
        return
    }

    // Adaptive Dashboard Shell: NavigationRail on wide screens, NavigationBar on phones
    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBg)
    ) {
        val useRail = maxWidth >= 700.dp

        if (useRail) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .windowInsetsPadding(WindowInsets.safeDrawing)
            ) {
                NavigationRail(
                    containerColor = SurfaceCard,
                    contentColor = PrimaryText,
                    modifier = Modifier.fillMaxHeight()
                ) {
                    NavSection.entries.forEach { section ->
                        val selected = section == selectedSection
                        NavigationRailItem(
                            selected = selected,
                            onClick = { viewModel.selectSection(section) },
                            icon = {
                                Icon(
                                    imageVector = navIcon(section, selected),
                                    contentDescription = section.label
                                )
                            },
                            label = {
                                Text(
                                    text = section.shortLabel,
                                    fontFamily = InterFontFamily,
                                    fontSize = 11.sp,
                                    fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal
                                )
                            },
                            colors = NavigationRailItemDefaults.colors(
                                selectedIconColor = IndigoBright,
                                selectedTextColor = PrimaryText,
                                indicatorColor = IndigoMutedBg,
                                unselectedIconColor = DimText,
                                unselectedTextColor = DimText
                            ),
                            modifier = Modifier.testTag("nav_${section.name.lowercase()}")
                        )
                    }
                }
                VerticalDivider(color = SubtleBorder, thickness = 1.dp)
                HomeDashboardScreen(
                    selectedSection = selectedSection,
                    bestTimes = bestTimes,
                    totalFlashcardsCount = allFlashcards.size,
                    onLaunchDrill = viewModel::launchDrill,
                    modifier = Modifier.weight(1f)
                )
            }
        } else {
            Scaffold(
                containerColor = ObsidianBg,
                contentWindowInsets = WindowInsets.safeDrawing,
                bottomBar = {
                    androidx.compose.foundation.layout.Column {
                        HorizontalDivider(color = SubtleBorder, thickness = 1.dp)
                        NavigationBar(
                            containerColor = SurfaceCard,
                            tonalElevation = 0.dp
                        ) {
                            NavSection.entries.forEach { section ->
                                val selected = section == selectedSection
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { viewModel.selectSection(section) },
                                    icon = {
                                        Icon(
                                            imageVector = navIcon(section, selected),
                                            contentDescription = section.label
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = section.shortLabel,
                                            fontFamily = InterFontFamily,
                                            fontSize = 10.sp,
                                            maxLines = 1,
                                            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal
                                        )
                                    },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = IndigoBright,
                                        selectedTextColor = PrimaryText,
                                        indicatorColor = IndigoMutedBg,
                                        unselectedIconColor = DimText,
                                        unselectedTextColor = DimText
                                    ),
                                    modifier = Modifier.testTag("nav_${section.name.lowercase()}")
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                HomeDashboardScreen(
                    selectedSection = selectedSection,
                    bestTimes = bestTimes,
                    totalFlashcardsCount = allFlashcards.size,
                    onLaunchDrill = viewModel::launchDrill,
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
    }
}

private fun navIcon(section: NavSection, selected: Boolean): ImageVector = when (section) {
    NavSection.HOME -> if (selected) Icons.Filled.Dashboard else Icons.Outlined.Dashboard
    NavSection.QUANT -> if (selected) Icons.Filled.Calculate else Icons.Outlined.Calculate
    NavSection.REASONING -> if (selected) Icons.Filled.Extension else Icons.Outlined.Extension
    NavSection.ENGLISH -> if (selected) Icons.Filled.Spellcheck else Icons.Outlined.Spellcheck
    NavSection.GA -> if (selected) Icons.Filled.Public else Icons.Outlined.Public
    NavSection.FLASHCARDS -> if (selected) Icons.Filled.Style else Icons.Outlined.Style
}
