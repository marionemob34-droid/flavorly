package com.jonathan.flavorly.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val FlavorlyDarkColorScheme = darkColorScheme(
    primary          = FlavorlyGreenLight,
    onPrimary        = FlavorlyBlack,
    primaryContainer = FlavorlyGreenMid,
    onPrimaryContainer = FlavorlyWhite,
    secondary        = FlavorlyGreenAccent,
    onSecondary      = FlavorlyBlack,
    background       = FlavorlyBlack,
    onBackground     = FlavorlyWhite,
    surface          = FlavorlySurface,
    onSurface        = FlavorlyWhite,
    surfaceVariant   = FlavorlyCard,
    onSurfaceVariant = FlavorlyGray,
    outline          = FlavorlyDivider,
    tertiary         = FlavorlyGreenAccent,
    onTertiary       = FlavorlyBlack
)

@Composable
fun FlavorlyTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = FlavorlyDarkColorScheme,
        typography  = Typography,
        content     = content
    )
}
