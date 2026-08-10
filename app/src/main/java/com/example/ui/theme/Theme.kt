package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = TechCyanPrimary,
    onPrimary = TechDarkBackground,
    primaryContainer = TechSurfaceVariant,
    onPrimaryContainer = TechCyanPrimary,
    secondary = TechBlueSecondary,
    onSecondary = TechDarkBackground,
    secondaryContainer = TechSurfaceVariant,
    onSecondaryContainer = TechBlueSecondary,
    tertiary = TechAccentGlow,
    background = TechDarkBackground,
    onBackground = TechTextPrimary,
    surface = TechSurface,
    onSurface = TechTextPrimary,
    surfaceVariant = TechSurfaceVariant,
    onSurfaceVariant = TechTextSecondary
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = true, // Default to professional dark theme
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography,
        content = content
    )
}
