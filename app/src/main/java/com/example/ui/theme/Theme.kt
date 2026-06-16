package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = TechPrimary,
    secondary = TechSecondary,
    tertiary = TechTertiary,
    background = TechBlack,
    surface = TechSurface,
    onBackground = TechOnBackground,
    onSurface = TechOnSurface,
    surfaceVariant = TechCard,
    onSurfaceVariant = Color.White
)

private val LightColorScheme = lightColorScheme(
    primary = TechPrimary,
    secondary = TechSecondary,
    tertiary = TechTertiary,
    background = TechBlack,
    surface = TechSurface,
    onBackground = TechOnBackground,
    onSurface = TechOnSurface,
    surfaceVariant = TechCard,
    onSurfaceVariant = Color.White
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = true, // Consistently dark for tech workspace aesthetic
    content: @Composable () -> Unit
) {
    val colorScheme = DarkColorScheme // Default to high-tech dark theme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
