package com.kelompok2.jendela.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

internal fun jendelaTypography(family: FontFamily): Typography {
    fun style(size: Int, height: Int, weight: FontWeight) = TextStyle(
        fontFamily = family, fontSize = size.sp, lineHeight = height.sp,
        fontWeight = weight, letterSpacing = 0.sp
    )
    val bold = FontWeight.Bold
    val regular = FontWeight.Normal
    val medium = FontWeight.Medium
    return Typography(
        displayLarge = style(40, 48, bold),
        displayMedium = style(36, 44, bold),
        displaySmall = style(32, 40, bold),

        headlineLarge = style(30, 38, bold),
        headlineMedium = style(23, 30, bold),
        headlineSmall = style(22, 28, bold),

        titleLarge = style(19, 26, bold),
        titleMedium = style(16, 22, FontWeight.SemiBold),
        titleSmall = style(14, 20, FontWeight.SemiBold),

        bodyLarge = style(16, 24, regular),
        bodyMedium = style(13, 20, regular),
        bodySmall = style(12, 16, regular),

        labelLarge = style(14, 20, medium),
        labelMedium = style(12, 16, medium),
        labelSmall = style(11, 16, medium)
        )
}
