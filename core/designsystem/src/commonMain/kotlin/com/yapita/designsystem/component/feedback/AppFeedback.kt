package com.yapita.designsystem.component.feedback

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import com.yapita.designsystem.theme.AppDesignSystem
import com.yapita.designsystem.tokens.AppSpacing
enum class FeedbackType { Success, Error, Warning, Info }
@Composable
fun AppFeedback(message: String, label: String, type: FeedbackType, modifier: Modifier = Modifier) {
    val colors = AppDesignSystem.feedback
    val color = when(type) { FeedbackType.Success -> colors.success; FeedbackType.Error -> colors.error; FeedbackType.Warning -> colors.warning; FeedbackType.Info -> colors.info }
    Surface(modifier, color = color, contentColor = colors.onFeedback, shape = MaterialTheme.shapes.medium) { Text("$label: $message", Modifier.padding(AppSpacing.md)) }
}
