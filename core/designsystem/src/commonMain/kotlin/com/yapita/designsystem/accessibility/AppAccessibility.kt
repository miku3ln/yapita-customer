package com.yapita.designsystem.accessibility

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.unit.dp
object AppAccessibility {
    val minimumTouchTarget = 48.dp
    fun contrastRatio(foreground: Color, background: Color): Float {
        val a = foreground.luminance(); val b = background.luminance()
        return (maxOf(a,b) + 0.05f) / (minOf(a,b) + 0.05f)
    }
    fun meetsAA(foreground: Color, background: Color, largeText: Boolean = false): Boolean = contrastRatio(foreground, background) >= if (largeText) 3f else 4.5f
}
