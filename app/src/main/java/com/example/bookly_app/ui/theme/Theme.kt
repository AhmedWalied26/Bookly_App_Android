package com.example.bookly_app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val BooklyColorScheme = darkColorScheme(
    primary = Coral,
    onPrimary = White,
    secondary = Coral,
    onSecondary = White,
    background = DarkNavy,
    onBackground = White,
    surface = DarkNavy,
    onSurface = White,
    surfaceVariant = White10,
    onSurfaceVariant = White70,
    outline = White20
)

@Composable
fun Bookly_AppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = BooklyColorScheme,
        typography = BooklyTypography,
        content = content
    )
}
