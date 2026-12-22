package com.example.model

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AllInclusive
import androidx.compose.material.icons.rounded.Apps
import androidx.compose.material.icons.rounded.BubbleChart
import androidx.compose.material.icons.rounded.ContentCut
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material.icons.rounded.DirectionsRun
import androidx.compose.material.icons.rounded.FlightTakeoff
import androidx.compose.material.icons.rounded.Grid4x4
import androidx.compose.material.icons.rounded.GridOn
import androidx.compose.material.icons.rounded.Layers
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.SportsBasketball
import androidx.compose.material.icons.rounded.SportsHockey
import androidx.compose.material.icons.rounded.SportsTennis
import androidx.compose.material.icons.rounded.TrackChanges
import androidx.compose.material.icons.rounded.Traffic
import androidx.compose.material.icons.rounded.ViewModule
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material.icons.rounded.Workspaces
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.R
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonEmerald
import com.example.ui.theme.NeonGold
import com.example.ui.theme.NeonIndigo
import com.example.ui.theme.NeonLime
import com.example.ui.theme.NeonOrange
import com.example.ui.theme.NeonPink
import com.example.ui.theme.NeonPurple
import com.example.ui.theme.NeonRose
import com.example.ui.theme.NeonSky
import com.example.ui.theme.NeonViolet

enum class GameCategory(@StringRes val labelRes: Int) {
    ALL(R.string.cat_all),
    ARCADE(R.string.cat_arcade),
    ACTION(R.string.cat_action),
    SPORTS(R.string.cat_sports),
    PUZZLE(R.string.cat_puzzle),
    BOARD(R.string.cat_board),
    REFLEX(R.string.cat_reflex),
}

@Immutable
data class GameItem(
    val id: String,
    @StringRes val titleRes: Int,
    @StringRes val badgeRes: Int,
    @StringRes val descriptionRes: Int,
    val assetFile: String?,
    val icon: ImageVector,
    val accent: Color,
    val accentSecondary: Color,
    val category: GameCategory,
    val isComingSoon: Boolean = false,
)

object GameCatalog {
    val allGames: List<GameItem> = listOf(
        GameItem(
            id = "race",
            titleRes = R.string.game_race_title,
            badgeRes = R.string.game_race_badge,
            descriptionRes = R.string.game_race_desc,
            assetFile = "race.html",
            icon = Icons.Rounded.DirectionsCar,
            accent = NeonPink,
            accentSecondary = NeonOrange,
            category = GameCategory.ACTION,
        ),
        GameItem(
            id = "air",
            titleRes = R.string.game_air_title,
            badgeRes = R.string.game_air_badge,
            descriptionRes = R.string.game_air_desc,
            assetFile = "air.html",
            icon = Icons.Rounded.SportsHockey,
            accent = NeonCyan,
            accentSecondary = NeonSky,
            category = GameCategory.SPORTS,
        ),
        GameItem(
            id = "blockblast",
            titleRes = R.string.game_blockblast_title,
            badgeRes = R.string.game_blockblast_badge,
            descriptionRes = R.string.game_blockblast_desc,
            assetFile = "blockblast.html",
            icon = Icons.Rounded.ViewModule,
            accent = NeonPurple,
            accentSecondary = NeonCyan,
            category = GameCategory.PUZZLE,
        ),
        GameItem(
            id = "brick",
            titleRes = R.string.game_brick_title,
            badgeRes = R.string.game_brick_badge,
            descriptionRes = R.string.game_brick_desc,
            assetFile = "brick.html",
            icon = Icons.Rounded.GridOn,
            accent = NeonOrange,
            accentSecondary = NeonGold,
            category = GameCategory.ARCADE,
        ),
        GameItem(
            id = "bubble",
            titleRes = R.string.game_bubble_title,
            badgeRes = R.string.game_bubble_badge,
            descriptionRes = R.string.game_bubble_desc,
            assetFile = "bubble.html",
            icon = Icons.Rounded.BubbleChart,
            accent = NeonSky,
            accentSecondary = NeonPink,
            category = GameCategory.PUZZLE,
        ),
        GameItem(
            id = "piano",
            titleRes = R.string.game_piano_title,
            badgeRes = R.string.game_piano_badge,
            descriptionRes = R.string.game_piano_desc,
            assetFile = "piano.html",
            icon = Icons.Rounded.MusicNote,
            accent = NeonViolet,
            accentSecondary = NeonCyan,
            category = GameCategory.REFLEX,
        ),
        GameItem(
            id = "slice",
            titleRes = R.string.game_slice_title,
            badgeRes = R.string.game_slice_badge,
            descriptionRes = R.string.game_slice_desc,
            assetFile = "slice.html",
            icon = Icons.Rounded.ContentCut,
            accent = NeonRose,
            accentSecondary = NeonGold,
            category = GameCategory.REFLEX,
        ),
        GameItem(
            id = "basket",
            titleRes = R.string.game_basket_title,
            badgeRes = R.string.game_basket_badge,
            descriptionRes = R.string.game_basket_desc,
            assetFile = "basket.html",
            icon = Icons.Rounded.SportsBasketball,
            accent = NeonOrange,
            accentSecondary = NeonPink,
            category = GameCategory.SPORTS,
        ),
        GameItem(
            id = "arch",
            titleRes = R.string.game_arch_title,
            badgeRes = R.string.game_arch_badge,
            descriptionRes = R.string.game_arch_desc,
            assetFile = "arch.html",
            icon = Icons.Rounded.TrackChanges,
            accent = NeonEmerald,
            accentSecondary = NeonCyan,
            category = GameCategory.SPORTS,
        ),
        GameItem(
            id = "archery",
            titleRes = R.string.game_archery_title,
            badgeRes = R.string.game_archery_badge,
            descriptionRes = R.string.game_archery_desc,
            assetFile = "archery.html",
            icon = Icons.Rounded.AllInclusive,
            accent = NeonLime,
            accentSecondary = NeonEmerald,
            category = GameCategory.SPORTS,
        ),
        GameItem(
            id = "sky",
            titleRes = R.string.game_sky_title,
            badgeRes = R.string.game_sky_badge,
            descriptionRes = R.string.game_sky_desc,
            assetFile = "sky.html",
            icon = Icons.Rounded.FlightTakeoff,
            accent = NeonSky,
            accentSecondary = NeonEmerald,
            category = GameCategory.ARCADE,
        ),
        GameItem(
            id = "highway",
            titleRes = R.string.game_highway_title,
            badgeRes = R.string.game_highway_badge,
            descriptionRes = R.string.game_highway_desc,
            assetFile = "highway.html",
            icon = Icons.Rounded.Traffic,
            accent = NeonGold,
            accentSecondary = NeonOrange,
            category = GameCategory.ACTION,
        ),
        GameItem(
            id = "stack",
            titleRes = R.string.game_stack_title,
            badgeRes = R.string.game_stack_badge,
            descriptionRes = R.string.game_stack_desc,
            assetFile = "stack.html",
            icon = Icons.Rounded.Layers,
            accent = NeonIndigo,
            accentSecondary = NeonPink,
            category = GameCategory.ARCADE,
        ),
        GameItem(
            id = "pin",
            titleRes = R.string.game_pin_title,
            badgeRes = R.string.game_pin_badge,
            descriptionRes = R.string.game_pin_desc,
            assetFile = "pin.html",
            icon = Icons.Rounded.Workspaces,
            accent = NeonCyan,
            accentSecondary = NeonPurple,
            category = GameCategory.ARCADE,
        ),
        GameItem(
            id = "pong",
            titleRes = R.string.game_pong_title,
            badgeRes = R.string.game_pong_badge,
            descriptionRes = R.string.game_pong_desc,
            assetFile = "pong.html",
            icon = Icons.Rounded.SportsTennis,
            accent = NeonEmerald,
            accentSecondary = NeonSky,
            category = GameCategory.SPORTS,
        ),
        GameItem(
            id = "connect",
            titleRes = R.string.game_connect_title,
            badgeRes = R.string.game_connect_badge,
            descriptionRes = R.string.game_connect_desc,
            assetFile = "connect.html",
            icon = Icons.Rounded.Apps,
            accent = NeonGold,
            accentSecondary = NeonRose,
            category = GameCategory.BOARD,
        ),
        GameItem(
            id = "tic",
            titleRes = R.string.game_tic_title,
            badgeRes = R.string.game_tic_badge,
            descriptionRes = R.string.game_tic_desc,
            assetFile = "tic.html",
            icon = Icons.Rounded.Grid4x4,
            accent = NeonPurple,
            accentSecondary = NeonPink,
            category = GameCategory.BOARD,
        ),
        GameItem(
            id = "mine",
            titleRes = R.string.game_mine_title,
            badgeRes = R.string.game_mine_badge,
            descriptionRes = R.string.game_mine_desc,
            assetFile = "mine.html",
            icon = Icons.Rounded.Warning,
            accent = NeonRose,
            accentSecondary = NeonOrange,
            category = GameCategory.PUZZLE,
        ),
        GameItem(
            id = "dino",
            titleRes = R.string.game_dino_title,
            badgeRes = R.string.game_dino_badge,
            descriptionRes = R.string.game_dino_desc,
            assetFile = null,
            icon = Icons.Rounded.DirectionsRun,
            accent = NeonLime,
            accentSecondary = NeonGold,
            category = GameCategory.ACTION,
            isComingSoon = true,
        ),
    )

    val playableGames: List<GameItem> = allGames.filter { !it.isComingSoon }

    fun findById(id: String): GameItem? = allGames.firstOrNull { it.id == id }
}
