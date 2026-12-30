package com.yapita.designsystem.color

import androidx.compose.ui.graphics.Color

data class AppProcessColor(
    val foreground: Color,
    val background: Color
)

object AppProcessColors {

    // COMPRA

    val Shopping = AppProcessColor(
        foreground = Color(0xFFA91D59),
        background = Color(0xFFFCE7F0)
    )

    val ShoppingDark = AppProcessColor(
        foreground = Color(0xFFFFA8CC),
        background = Color(0xFF482035)
    )

    // VEN

    val Places = AppProcessColor(
        foreground = Color(0xFF1645BA),
        background = Color(0xFFE4ECFF)
    )

    val PlacesDark = AppProcessColor(
        foreground = Color(0xFFB9C7FF),
        background = Color(0xFF1D3060)
    )

    // HAZ

    val Activities = AppProcessColor(
        foreground = Color(0xFF946000),
        background = Color(0xFFFFF3CD)
    )

    val ActivitiesDark = AppProcessColor(
        foreground = Color(0xFFFFD875),
        background = Color(0xFF493714)
    )

    // GANA

    val Rewards = AppProcessColor(
        foreground = Color(0xFF6941B5),
        background = Color(0xFFEEE6FF)
    )

    val RewardsDark = AppProcessColor(
        foreground = Color(0xFFD4BFFF),
        background = Color(0xFF382456)
    )
}