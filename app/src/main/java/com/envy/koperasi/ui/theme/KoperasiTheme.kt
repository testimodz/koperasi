package com.envy.koperasi.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Color(0xFF006C4C),
    onPrimary = Color.White,
    primaryContainer = Color(0xFF8FF7C8),
    onPrimaryContainer = Color(0xFF002117),
    secondary = Color(0xFF4B6358),
    onSecondary = Color.White,
    background = Color(0xFFFBFDF8),
    onBackground = Color(0xFF191C1A),
    surface = Color(0xFFFBFDF8),
    onSurface = Color(0xFF191C1A)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF71DBAB),
    onPrimary = Color(0xFF003829),
    primaryContainer = Color(0xFF00513A),
    onPrimaryContainer = Color(0xFF8FF7C8),
    secondary = Color(0xFFB3CCBC),
    onSecondary = Color(0xFF1E352B),
    background = Color(0xFF191C1A),
    onBackground = Color(0xFFE1E3DD),
    surface = Color(0xFF191C1A),
    onSurface = Color(0xFFE1E3DD)
)

@Composable
fun KoperasiTheme(
    useDarkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (useDarkTheme) DarkColors else LightColors,
        typography = Typography,
        shapes = Shapes,
        content = content
    )
}
