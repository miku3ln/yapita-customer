package com.yapita.designsystem.brush

import androidx.compose.ui.graphics.Brush
import com.yapita.designsystem.color.BrandColors
object AppBrushes {
    val brand = Brush.horizontalGradient(listOf(BrandColors.BlueDark, BrandColors.Blue))
    val reward = Brush.horizontalGradient(listOf(BrandColors.YellowSoft, BrandColors.Yellow))
}
