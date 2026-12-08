package com.dapsom.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Paleta provisória da fase 2.1. A identidade definitiva fica em
// core:designsystem a partir da fase 2.2 e é refinada na fase 2.8.
private val Gold = Color(0xFFE8B04B)
private val GoldDeep = Color(0xFF8A5A00)
private val Ink = Color(0xFF0E0E12)
private val InkRaised = Color(0xFF1A1A21)
private val Paper = Color(0xFFFAF8F5)
private val PaperRaised = Color(0xFFFFFFFF)

private val DarkColors =
    darkColorScheme(
        primary = Gold,
        onPrimary = Ink,
        background = Ink,
        onBackground = Paper,
        surface = Ink,
        onSurface = Paper,
        surfaceVariant = InkRaised,
        onSurfaceVariant = Color(0xFFB9B6C2),
    )

private val LightColors =
    lightColorScheme(
        primary = GoldDeep,
        onPrimary = PaperRaised,
        background = Paper,
        onBackground = Ink,
        surface = Paper,
        onSurface = Ink,
        surfaceVariant = PaperRaised,
        onSurfaceVariant = Color(0xFF55535C),
    )

/** Tema escuro por padrão (segue o sistema), com variante clara. */
@Composable
fun DapsomTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        content = content,
    )
}
