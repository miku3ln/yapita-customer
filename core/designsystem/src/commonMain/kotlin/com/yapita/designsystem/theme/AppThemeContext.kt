package com.yapita.designsystem.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf

internal val LocalAppDarkTheme =
    staticCompositionLocalOf<Boolean> {
        error("AppTheme no ha sido aplicado")
    }

object AppThemeContext {

    val isDark: Boolean
        @Composable
        @ReadOnlyComposable
        get() = LocalAppDarkTheme.current

    val isLight: Boolean
        @Composable
        @ReadOnlyComposable
        get() = !LocalAppDarkTheme.current
}