package com.miapp.dosactividades.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val AppColorScheme = darkColorScheme(
    primary          = TealPrimary,
    onPrimary        = DarkBackground,
    secondary        = VioletAccent,
    onSecondary      = Color.White,
    background       = DarkBackground,
    onBackground     = OnDark,
    surface          = DarkSurface,
    onSurface        = OnDark,
    primaryContainer = DarkSurface,
    outline          = Color(0xFF37474F)
)

@Composable
fun MiAppTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = AppColorScheme,
        typography  = AppTypography,
        content     = content
    )
}
