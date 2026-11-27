package com.kelompok2.jendela.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

object JendelaColors {
    val Primary = Color(0xFF3A6B4C)
    val Gold = Color(0xFFE7C777)
    val Mint = Color(0xFFDFEBE0)
    val Surface = Color(0xFFF8F9F8)
    val Forest = Color(0xFF023616)
    val White = Color.White
    val Heading = Color.Black
    val Ink = Color(0xFF111111)
    val Body = Color(0xFF222222)
    val Muted = Color(0xFF6E7370)
    val Placeholder = Color(0xFF8A8F8C)
    val Inactive = Color(0xFFDEDBD4)
    val Chip = Color(0xFFD9D9D9)
    val Error = Color(0xFFB3261E)
    val Header = Brush.horizontalGradient(listOf(Gold, Primary))
    val Chat = Brush.verticalGradient(listOf(Color(0xFFDFE7E2), Primary))
    // Approximate course stops until the Figma layer values are available.
    val Course = Brush.verticalGradient(listOf(Gold, Forest))
}
