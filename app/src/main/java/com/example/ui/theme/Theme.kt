package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = ElectricBlue,
    onPrimary = Color.Black,
    secondary = MatteBlack,
    onSecondary = PureWhite,
    tertiary = RadiantRed,
    onTertiary = PureWhite,
    background = Color.Black,
    onBackground = PureWhite,
    surface = Color(0xFF16161A), // Dark surface for cards/lists
    onSurface = PureWhite,
    error = RadiantRed,
    onError = PureWhite
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = true, // Force dark theme for that premium Matte Black & Blue Glow vibe
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography,
        content = content
    )
}
