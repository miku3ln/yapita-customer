package com.yapita.designsystem.theme

import androidx.compose.runtime.Composable
import androidx.compose.material3.MaterialTheme
import com.yapita.designsystem.color.LocalFeedback
import com.yapita.designsystem.tokens.*
object AppDesignSystem {
    val spacing = AppSpacing
    val radius = AppRadius
    val elevation = AppElevation
    val dimensions = AppDimensions
    val colors @Composable get() = MaterialTheme.colorScheme
    val feedback @Composable get() = LocalFeedback.current
}
