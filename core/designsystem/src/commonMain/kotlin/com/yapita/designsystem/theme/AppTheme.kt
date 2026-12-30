package com.yapita.designsystem.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import com.yapita.designsystem.color.*
import com.yapita.designsystem.tokens.AppShapes
import com.yapita.designsystem.typography.AppTypography
@Composable
fun AppTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    CompositionLocalProvider(LocalFeedback provides if (darkTheme) DarkFeedback else LightFeedback) {
        MaterialTheme(colorScheme = if (darkTheme) DarkAppColors else LightAppColors, typography = AppTypography, shapes = AppShapes, content = content)
    }
}
