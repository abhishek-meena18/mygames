package com.example

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.GameHubScreen
import com.example.ui.GameHubViewModel
import com.example.ui.GamePlayerScreen
import com.example.ui.theme.MyGameHubTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
        )
        setContent {
            MyGameHubTheme {
                val viewModel: GameHubViewModel = viewModel()
                val uiState by viewModel.uiState.collectAsStateWithLifecycle()

                val activeGame = uiState.activeGame
                if (activeGame == null) {
                    GameHubScreen(
                        state = uiState,
                        onSearchQueryChange = viewModel::updateSearchQuery,
                        onSelectCategory = viewModel::selectCategory,
                        onClearFilters = viewModel::clearFilters,
                        onLaunchGame = viewModel::launchGame,
                        onLaunchRandomGame = viewModel::launchRandomGame,
                    )
                } else {
                    GamePlayerScreen(
                        game = activeGame,
                        onBack = viewModel::closeActiveGame,
                    )
                }
            }
        }
    }
}
