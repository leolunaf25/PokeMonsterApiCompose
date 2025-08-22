package com.lunatcoms.pokemonsterapicompose.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

object AppGradients {
    val lightGradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFB3E5FC),
            Color(0xFFA5D6A7)
        )
    )

    val darkGradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF1a1a2e),
            Color(0xFF16213e)
        )
    )
}