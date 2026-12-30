package com.yapita.designsystem.color

import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.staticCompositionLocalOf
 data class FeedbackColors(val success: Color, val error: Color, val warning: Color, val info: Color, val onFeedback: Color)
val LightFeedback = FeedbackColors(Color(0xFF15803D), Color(0xFFB91C1C), Color(0xFF92400E), Color(0xFF1D4ED8), Color.White)
val DarkFeedback = FeedbackColors(Color(0xFF86EFAC), Color(0xFFFCA5A5), Color(0xFFFDE68A), Color(0xFFBFDBFE), NeutralColors.N900)
val LocalFeedback = staticCompositionLocalOf { LightFeedback }
