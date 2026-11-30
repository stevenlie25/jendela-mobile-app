package com.kelompok2.jendela.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.text.font.FontFamily

private val scheme = with(JendelaColors) {
    lightColorScheme(
        primary = Primary, onPrimary = White, primaryContainer = Mint, onPrimaryContainer = Forest,
        secondary = Gold, onSecondary = Forest, secondaryContainer = Gold, onSecondaryContainer = Forest,
        tertiary = Forest, onTertiary = White, tertiaryContainer = Mint, onTertiaryContainer = Forest,
        background = Surface, onBackground = Body, surface = Surface, onSurface = Ink,
        surfaceVariant = Mint, onSurfaceVariant = Body, outline = Muted, outlineVariant = Inactive,
        surfaceTint = Primary, surfaceBright = White, surfaceDim = Inactive,
        surfaceContainerLowest = White, surfaceContainerLow = Surface, surfaceContainer = Surface,
        surfaceContainerHigh = Mint, surfaceContainerHighest = Chip,
        inverseSurface = Forest, inverseOnSurface = White, inversePrimary = Mint, scrim = Heading,
        primaryFixed = Mint, primaryFixedDim = Mint, onPrimaryFixed = Forest, onPrimaryFixedVariant = Primary,
        secondaryFixed = Gold, secondaryFixedDim = Gold, onSecondaryFixed = Forest, onSecondaryFixedVariant = Body,
        tertiaryFixed = Mint, tertiaryFixedDim = Mint, onTertiaryFixed = Forest, onTertiaryFixedVariant = Primary
    )
}

@Composable
fun JendelaTheme(
    fontFamily: FontFamily = FontFamily.SansSerif,
    content: @Composable () -> Unit
) {
    MaterialTheme(colorScheme = scheme, typography = remember(fontFamily) {
        jendelaTypography(fontFamily)
    }, shapes = JendelaShape.Material, content = content)
}
