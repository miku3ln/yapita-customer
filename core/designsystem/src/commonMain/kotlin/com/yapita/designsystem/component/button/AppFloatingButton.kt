package com.yapita.designsystem.component.button

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics

import com.yapita.designsystem.color.BrandColors
import com.yapita.designsystem.tokens.AppFloatingTokens
import com.yapita.designsystem.component.icon.AppNavigationIcon
import com.yapita.designsystem.component.icon.AppNavigationIconType

enum class AppFloatingButtonVariant {

    Default,
    Brand,
    Primary
}

@Composable
fun AppFloatingButton(
    icon: AppNavigationIconType,
    description: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: AppFloatingButtonVariant =
        AppFloatingButtonVariant.Default,
    enabled: Boolean = true
) {

    val colors = MaterialTheme.colorScheme

    val backgroundColor = when (variant) {

        AppFloatingButtonVariant.Default ->
            colors.surface

        AppFloatingButtonVariant.Brand ->
            BrandColors.Yellow

        AppFloatingButtonVariant.Primary ->
            colors.primary
    }

    val iconColor = when (variant) {

        AppFloatingButtonVariant.Default ->
            colors.primary

        AppFloatingButtonVariant.Brand ->
            BrandColors.Blue

        AppFloatingButtonVariant.Primary ->
            colors.onPrimary
    }

    Surface(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier
            .size(AppFloatingTokens.buttonSize)
            .semantics {
                contentDescription = description
            },
        shape = CircleShape,
        color = backgroundColor,
        shadowElevation = AppFloatingTokens.buttonElevation
    ) {

        Box(
            contentAlignment = Alignment.Center
        ) {

            AppNavigationIcon(
                type = icon,
                color = iconColor,
                iconSize = AppFloatingTokens.buttonIconSize
            )
        }
    }
}