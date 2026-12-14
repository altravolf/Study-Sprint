package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import org.json.JSONObject

private val Context.sscDataStore: DataStore<Preferences> by preferencesDataStore(name = "ssc_sprint_local_store")

class LocalStore(private val context: Context) {

    private val customCardsKey = stringPreferencesKey("custom_flashcards_json")
    private val aiCacheKey = stringPreferencesKey("hinglish_ai_cache_json")

    private fun bestTimeKey(drillId: DrillId) = doublePreferencesKey("best_avg_${drillId.name}")

    val bestTimesFlow: Flow<Map<DrillId, Double>> = context.sscDataStore.data.map { prefs ->
        buildMap {
            DrillId.entries.forEach { id ->
                prefs[bestTimeKey(id)]?.let { put(id, it) }
            }
        }
    }

    val customFlashcardsFlow: Flow<List<Flashcard>> = context.sscDataStore.data.map { prefs ->
        FlashcardData.deserializeCustomCards(prefs[customCardsKey].orEmpty())
    }

    val aiCacheFlow: Flow<Map<String, String>> = context.sscDataStore.data.map { prefs ->
        decodeStringMap(prefs[aiCacheKey].orEmpty())
    }

    suspend fun recordBestTime(drillId: DrillId, avgSeconds: Double) {
        if (avgSeconds <= 0.0) return
        context.sscDataStore.edit { prefs ->
            val current = prefs[bestTimeKey(drillId)]
            if (current == null || avgSeconds < current) {
                prefs[bestTimeKey(drillId)] = avgSeconds
            }
        }
    }

    suspend fun addCustomFlashcards(newCards: List<Flashcard>) {
        if (newCards.isEmpty()) return
        context.sscDataStore.edit { prefs ->
            val existing = FlashcardData.deserializeCustomCards(prefs[customCardsKey].orEmpty())
            val merged = newCards + existing
            prefs[customCardsKey] = FlashcardData.serializeCustomCards(merged)
        }
    }

    suspend fun getCachedHinglish(key: String): String? {
        val prefs = context.sscDataStore.data.first()
        return decodeStringMap(prefs[aiCacheKey].orEmpty())[key]
    }

    suspend fun saveCachedHinglish(key: String, response: String) {
        if (response.isBlank()) return
        context.sscDataStore.edit { prefs ->
            val map = decodeStringMap(prefs[aiCacheKey].orEmpty()).toMutableMap()
            map[key] = response
            prefs[aiCacheKey] = encodeStringMap(map)
        }
    }

    private fun decodeStringMap(raw: String): Map<String, String> {
        if (raw.isBlank()) return emptyMap()
        return runCatching {
            val obj = JSONObject(raw)
            buildMap {
                val keys = obj.keys()
                while (keys.hasNext()) {
                    val k = keys.next()
                    put(k, obj.optString(k, ""))
                }
            }
        }.getOrDefault(emptyMap())
    }

    private fun encodeStringMap(map: Map<String, String>): String {
        val obj = JSONObject()
        map.forEach { (k, v) -> obj.put(k, v) }
        return obj.toString()
    }
}
