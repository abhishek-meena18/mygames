package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val ArcadeDarkColorScheme = darkColorScheme(
    primary = NeonPurple,
    onPrimary = ArcadeTextPrimary,
    primaryContainer = NeonPurpleDark,
    onPrimaryContainer = ArcadeTextPrimary,
    secondary = NeonCyan,
    onSecondary = ArcadeVoid,
    secondaryContainer = NeonCyanDark,
    onSecondaryContainer = NeonCyan,
    tertiary = NeonPink,
    onTertiary = ArcadeTextPrimary,
    tertiaryContainer = NeonPinkDark,
    onTertiaryContainer = NeonPink,
    background = ArcadeVoid,
    onBackground = ArcadeTextPrimary,
    surface = ArcadeSurface,
    onSurface = ArcadeTextPrimary,
    surfaceVariant = ArcadeCard,
    onSurfaceVariant = ArcadeTextSecondary,
    surfaceContainerLowest = ArcadeVoid,
    surfaceContainerLow = ArcadeNight,
    surfaceContainer = ArcadeSurface,
    surfaceContainerHigh = ArcadeCard,
    surfaceContainerHighest = ArcadeCardHigh,
    outline = ArcadeOutline,
    outlineVariant = ArcadeOutlineBright,
)

private val ArcadeShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

@Composable
fun MyGameHubTheme(
    content: @Composable () -> Unit,
) {
    // Deliberately enforce the dark neon arcade aesthetic to match the game hub identity.
    MaterialTheme(
        colorScheme = ArcadeDarkColorScheme,
        typography = ArcadeTypography,
        shapes = ArcadeShapes,
        content = content,
    )
}
