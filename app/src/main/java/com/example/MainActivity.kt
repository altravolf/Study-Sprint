package com.example

import android.graphics.Color as AndroidColor
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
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
import androidx.compose.runtime.DisposableEffect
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
import com.example.ui.theme.AppThemeMode
import com.example.ui.theme.PlusJakartaFontFamily
import com.example.ui.theme.SscSprintTheme
import com.example.ui.theme.SscTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // STEP 1: Configure App Check with launch intent BEFORE UI, ViewModels, or Firebase operations
        configureAppCheck(this, intent)

        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.auto(AndroidColor.TRANSPARENT, AndroidColor.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.auto(AndroidColor.TRANSPARENT, AndroidColor.TRANSPARENT)
        )

        setContent {
            val viewModel: AppViewModel = viewModel()
            val themeMode by viewModel.themeMode.collectAsStateWithLifecycle()
            val systemDark = isSystemInDarkTheme()
            val isDark = when (themeMode) {
                AppThemeMode.DARK -> true
                AppThemeMode.LIGHT -> false
                AppThemeMode.SYSTEM -> systemDark
            }

            DisposableEffect(isDark) {
                enableEdgeToEdge(
                    statusBarStyle = if (isDark) {
                        SystemBarStyle.dark(AndroidColor.TRANSPARENT)
                    } else {
                        SystemBarStyle.light(AndroidColor.TRANSPARENT, AndroidColor.TRANSPARENT)
                    },
                    navigationBarStyle = if (isDark) {
                        SystemBarStyle.dark(AndroidColor.TRANSPARENT)
                    } else {
                        SystemBarStyle.light(AndroidColor.TRANSPARENT, AndroidColor.TRANSPARENT)
                    }
                )
                onDispose {}
            }

            SscSprintTheme(darkTheme = isDark) {
                SscSprintApp(
                    viewModel = viewModel,
                    isDark = isDark,
                    onToggleTheme = {
                        viewModel.setThemeMode(if (isDark) AppThemeMode.LIGHT else AppThemeMode.DARK)
                    }
                )
            }
        }
    }
}

@Composable
private fun SscSprintApp(
    viewModel: AppViewModel,
    isDark: Boolean,
    onToggleTheme: () -> Unit
) {
    val colors = SscTheme.colors
    val selectedSection by viewModel.selectedSection.collectAsStateWithLifecycle()
    val activeDrill by viewModel.activeDrill.collectAsStateWithLifecycle()
    val bestTimes by viewModel.bestTimes.collectAsStateWithLifecycle()
    val allFlashcards by viewModel.allFlashcards.collectAsStateWithLifecycle()
    val masteredFlashcardIds by viewModel.masteredFlashcardIds.collectAsStateWithLifecycle()
    val hinglishState by viewModel.hinglishState.collectAsStateWithLifecycle()
    val aiCache by viewModel.aiCache.collectAsStateWithLifecycle()

    if (activeDrill != null) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(colors.bg)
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
                    masteredIds = masteredFlashcardIds,
                    hinglishState = hinglishState,
                    aiCache = aiCache,
                    onRequestHinglish = viewModel::requestHinglishTrick,
                    onResetHinglish = viewModel::resetHinglishState,
                    onMarkMastered = viewModel::markCardMastered,
                    onResetCategoryMastery = viewModel::resetCategoryMastery,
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

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.bg)
    ) {
        val useRail = maxWidth >= 700.dp

        if (useRail) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .windowInsetsPadding(WindowInsets.safeDrawing)
            ) {
                NavigationRail(
                    containerColor = colors.surface,
                    contentColor = colors.textPrimary,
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
                                    fontFamily = PlusJakartaFontFamily,
                                    fontSize = 11.sp,
                                    fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium
                                )
                            },
                            colors = NavigationRailItemDefaults.colors(
                                selectedIconColor = colors.accent,
                                selectedTextColor = colors.textPrimary,
                                indicatorColor = colors.accentSoft,
                                unselectedIconColor = colors.textDim,
                                unselectedTextColor = colors.textDim
                            ),
                            modifier = Modifier.testTag("nav_${section.name.lowercase()}")
                        )
                    }
                }
                VerticalDivider(color = colors.border, thickness = 1.dp)
                HomeDashboardScreen(
                    selectedSection = selectedSection,
                    bestTimes = bestTimes,
                    totalFlashcardsCount = allFlashcards.size,
                    masteredFlashcardsCount = masteredFlashcardIds.size,
                    isDark = isDark,
                    onToggleTheme = onToggleTheme,
                    onLaunchDrill = viewModel::launchDrill,
                    modifier = Modifier.weight(1f)
                )
            }
        } else {
            Scaffold(
                containerColor = colors.bg,
                contentWindowInsets = WindowInsets.safeDrawing,
                bottomBar = {
                    Column {
                        HorizontalDivider(color = colors.border, thickness = 1.dp)
                        NavigationBar(
                            containerColor = colors.surface,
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
                                            fontFamily = PlusJakartaFontFamily,
                                            fontSize = 10.sp,
                                            maxLines = 1,
                                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                                        )
                                    },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = colors.accent,
                                        selectedTextColor = colors.textPrimary,
                                        indicatorColor = colors.accentSoft,
                                        unselectedIconColor = colors.textDim,
                                        unselectedTextColor = colors.textDim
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
                    masteredFlashcardsCount = masteredFlashcardIds.size,
                    isDark = isDark,
                    onToggleTheme = onToggleTheme,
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
