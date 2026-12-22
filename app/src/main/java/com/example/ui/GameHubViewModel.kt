package com.example.ui

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import com.example.model.GameCatalog
import com.example.model.GameCategory
import com.example.model.GameItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.random.Random

data class GameHubUiState(
    val searchQuery: String = "",
    val selectedCategory: GameCategory = GameCategory.ALL,
    val activeGame: GameItem? = null,
    val recentGameIds: List<String> = emptyList(),
)

class GameHubViewModel(application: Application) : AndroidViewModel(application) {

    private val prefs = application.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    private val _uiState = MutableStateFlow(
        GameHubUiState(recentGameIds = loadRecentIds())
    )
    val uiState: StateFlow<GameHubUiState> = _uiState.asStateFlow()

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun selectCategory(category: GameCategory) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun clearFilters() {
        _uiState.update { it.copy(searchQuery = "", selectedCategory = GameCategory.ALL) }
    }

    fun launchGame(game: GameItem) {
        if (game.isComingSoon || game.assetFile == null) return
        _uiState.update { state ->
            val updatedRecent = (listOf(game.id) + state.recentGameIds.filterNot { it == game.id })
                .take(MAX_RECENT)
            saveRecentIds(updatedRecent)
            state.copy(activeGame = game, recentGameIds = updatedRecent)
        }
    }

    fun launchRandomGame() {
        val playable = GameCatalog.playableGames
        if (playable.isEmpty()) return
        val pick = playable[Random.nextInt(playable.size)]
        launchGame(pick)
    }

    fun closeActiveGame() {
        _uiState.update { it.copy(activeGame = null) }
    }

    private fun loadRecentIds(): List<String> {
        val raw = prefs.getString(KEY_RECENT_IDS, null).orEmpty()
        if (raw.isBlank()) return emptyList()
        return raw.split(",")
            .map { it.trim() }
            .filter { id -> GameCatalog.findById(id)?.let { !it.isComingSoon } == true }
            .distinct()
            .take(MAX_RECENT)
    }

    private fun saveRecentIds(ids: List<String>) {
        prefs.edit().putString(KEY_RECENT_IDS, ids.joinToString(",")).apply()
    }

    companion object {
        private const val PREFS_NAME = "my_game_hub_prefs"
        private const val KEY_RECENT_IDS = "recent_game_ids"
        private const val MAX_RECENT = 6
    }
}
