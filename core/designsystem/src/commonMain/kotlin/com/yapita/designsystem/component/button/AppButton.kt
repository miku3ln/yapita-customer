package com.yapita.designsystem.component.button

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.yapita.designsystem.tokens.AppDimensions
import androidx.compose.ui.unit.dp
enum class AppButtonVariant { Primary, Reward, Outline }
@Composable
fun AppButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier, variant: AppButtonVariant = AppButtonVariant.Primary, enabled: Boolean = true, loading: Boolean = false) {
    val size = modifier.heightIn(min = AppDimensions.buttonHeight)
    val content: @Composable RowScope.() -> Unit = {
        if (loading) { CircularProgressIndicator(Modifier.size(18.dp), color = LocalContentColor.current, strokeWidth = 2.dp); Spacer(Modifier.width(8.dp)) }
        Text(text)
    }
    if (variant == AppButtonVariant.Outline) OutlinedButton(onClick, size, enabled && !loading, content = content)
    else Button(onClick, size, enabled && !loading, colors = if (variant == AppButtonVariant.Reward) ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary, contentColor = MaterialTheme.colorScheme.onSecondary) else ButtonDefaults.buttonColors(), content = content)
}
