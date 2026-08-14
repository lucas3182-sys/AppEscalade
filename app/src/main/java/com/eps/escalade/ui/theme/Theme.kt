package com.eps.escalade.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val AppColorScheme = darkColorScheme(
    primary = CarabinerOrange,
    secondary = RopeTeal,
    background = StoneDark,
    surface = Chalk,
    onPrimary = Chalk,
    onBackground = Chalk,
    onSurface = StoneDark
)

@Composable
fun EscaladeAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = AppColorScheme,
        typography = AppTypography,
        content = content
    )
}
