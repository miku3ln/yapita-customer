package com.yapita.designsystem.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider

import com.yapita.designsystem.color.*
import com.yapita.designsystem.tokens.AppShapes
import com.yapita.designsystem.typography.AppTypography

// ==========================================
// THEME MODE CONTROLLER
// ==========================================

@Composable
fun AppTheme(
    mode: AppThemeMode,
    content: @Composable () -> Unit
) {

    val systemDarkTheme = isSystemInDarkTheme()

    val darkTheme = when (mode) {

        AppThemeMode.System -> systemDarkTheme

        AppThemeMode.Light -> false

        AppThemeMode.Dark -> true
    }

    AppTheme(
        darkTheme = darkTheme,
        content = content
    )
}

// ==========================================
// DESIGN SYSTEM THEME
// ==========================================

@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {

    val colorScheme = if (darkTheme) {

        DarkAppColors

    } else {

        LightAppColors
    }

    val feedbackColors = if (darkTheme) {

        DarkFeedback

    } else {

        LightFeedback
    }

    CompositionLocalProvider(

        LocalAppDarkTheme provides darkTheme,

        LocalFeedback provides feedbackColors

    ) {

        MaterialTheme(

            colorScheme = colorScheme,

            typography = AppTypography,

            shapes = AppShapes,

            content = content
        )
    }
}