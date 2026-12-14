package com.example.ui

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.ai.HinglishAiService
import com.example.data.DrillId
import com.example.data.Flashcard
import com.example.data.FlashcardCategory
import com.example.data.FlashcardData
import com.example.data.LocalStore
import com.example.data.NavSection
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

private const val TAG = "AppViewModel"

sealed interface HinglishUiState {
    data object Idle : HinglishUiState
    data class Loading(val key: String) : HinglishUiState
    data class Streaming(val key: String, val text: String) : HinglishUiState
    data class Success(val key: String, val text: String, val fromCache: Boolean) : HinglishUiState
    data class Error(val key: String, val message: String) : HinglishUiState
}

class AppViewModel(application: Application) : AndroidViewModel(application) {

    private val localStore = LocalStore(application.applicationContext)
    private val aiService = HinglishAiService()

    private val _selectedSection = MutableStateFlow(NavSection.HOME)
    val selectedSection: StateFlow<NavSection> = _selectedSection.asStateFlow()

    private val _activeDrill = MutableStateFlow<DrillId?>(null)
    val activeDrill: StateFlow<DrillId?> = _activeDrill.asStateFlow()

    val bestTimes: StateFlow<Map<DrillId, Double>> = localStore.bestTimesFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyMap())

    val allFlashcards: StateFlow<List<Flashcard>> = localStore.customFlashcardsFlow
        .combine(MutableStateFlow(FlashcardData.starterCards)) { custom, starter ->
            custom + starter
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), FlashcardData.starterCards)

    val aiCache: StateFlow<Map<String, String>> = localStore.aiCacheFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyMap())

    private val _hinglishState = MutableStateFlow<HinglishUiState>(HinglishUiState.Idle)
    val hinglishState: StateFlow<HinglishUiState> = _hinglishState.asStateFlow()

    private var activeAiJob: Job? = null

    fun selectSection(section: NavSection) {
        _activeDrill.value = null
        _selectedSection.value = section
        resetHinglishState()
    }

    fun launchDrill(drillId: DrillId) {
        _activeDrill.value = drillId
        resetHinglishState()
    }

    fun exitDrill() {
        _activeDrill.value = null
        resetHinglishState()
    }

    fun recordBestAvgTime(drillId: DrillId, avgSeconds: Double) {
        viewModelScope.launch {
            localStore.recordBestTime(drillId, avgSeconds)
        }
    }

    fun addSingleFlashcard(front: String, back: String, category: FlashcardCategory) {
        val card = Flashcard(
            id = "custom_${System.currentTimeMillis()}",
            front = front.trim(),
            back = back.trim(),
            category = category,
            tag = "Custom",
            isCustom = true
        )
        viewModelScope.launch {
            localStore.addCustomFlashcards(listOf(card))
        }
    }

    fun importBulkFlashcards(rawJson: String, defaultCategory: FlashcardCategory): Result<Int> {
        val parsed = FlashcardData.parseBulkJson(rawJson, defaultCategory)
        return parsed.map { cards ->
            viewModelScope.launch {
                localStore.addCustomFlashcards(cards)
            }
            cards.size
        }
    }

    fun resetHinglishState() {
        activeAiJob?.cancel()
        _hinglishState.value = HinglishUiState.Idle
    }

    fun requestHinglishTrick(itemKey: String, itemPrompt: String) {
        activeAiJob?.cancel()
        activeAiJob = viewModelScope.launch {
            // 1. Check in-memory / DataStore cache first — never burn a second API call!
            val cached = aiCache.value[itemKey] ?: localStore.getCachedHinglish(itemKey)
            if (!cached.isNullOrBlank()) {
                _hinglishState.value = HinglishUiState.Success(
                    key = itemKey,
                    text = cached,
                    fromCache = true
                )
                return@launch
            }

            _hinglishState.value = HinglishUiState.Loading(itemKey)
            try {
                val result = aiService.streamHinglishTrick(itemPrompt) { partial ->
                    _hinglishState.value = HinglishUiState.Streaming(itemKey, partial)
                }
                if (result.isNotBlank()) {
                    localStore.saveCachedHinglish(itemKey, result)
                    _hinglishState.value = HinglishUiState.Success(
                        key = itemKey,
                        text = result,
                        fromCache = false
                    )
                } else {
                    _hinglishState.value = HinglishUiState.Error(
                        key = itemKey,
                        message = "Model returned an empty response. Tap to retry."
                    )
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Hinglish AI timed out", e)
                _hinglishState.value = HinglishUiState.Error(
                    key = itemKey,
                    message = "Request timed out. Check connection and try again."
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Hinglish AI request failed", e)
                _hinglishState.value = HinglishUiState.Error(
                    key = itemKey,
                    message = e.localizedMessage ?: "Failed to load Hinglish trick."
                )
            }
        }
    }
}
