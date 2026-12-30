package com.yapita.designsystem.component.navigation

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign

import com.yapita.designsystem.component.icon.AppNavigationIcon
import com.yapita.designsystem.component.icon.AppNavigationIconType
import com.yapita.designsystem.tokens.AppFloatingTokens

data class AppProcessNavigationItem(

    val id: String,

    val label: String,

    val icon: AppNavigationIconType,

    val foreground: Color,

    val background: Color
)

@Composable
fun AppProcessNavigation(
    items: List<AppProcessNavigationItem>,
    selectedId: String,
    onItemClick: (AppProcessNavigationItem) -> Unit,
    modifier: Modifier = Modifier
) {

    Surface(

        modifier = modifier.fillMaxWidth(),

        shape = RoundedCornerShape(
            AppFloatingTokens.bottomNavigationRadius
        ),

        color = MaterialTheme.colorScheme.surface,

        shadowElevation =
            AppFloatingTokens.bottomNavigationElevation

    ) {

        Row(

            modifier = Modifier
                .fillMaxWidth()
                .selectableGroup()
                .padding(
                    AppFloatingTokens.bottomNavigationPadding
                ),

            horizontalArrangement = Arrangement.spacedBy(
                AppFloatingTokens.bottomNavigationSpacing
            ),

            verticalAlignment = Alignment.CenterVertically

        ) {

            items.forEach { item ->

                AppProcessNavigationButton(

                    item = item,

                    selected = selectedId == item.id,

                    onClick = {
                        onItemClick(item)
                    },

                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun AppProcessNavigationButton(
    item: AppProcessNavigationItem,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    val borderColor by animateColorAsState(

        targetValue = if (selected) {

            item.foreground

        } else {

            Color.Transparent
        }
    )

    Surface(

        modifier = modifier.heightIn(
            min = AppFloatingTokens.bottomNavigationHeight
        ),

        shape = RoundedCornerShape(
            AppFloatingTokens.processButtonRadius
        ),

        color = item.background,

        border = BorderStroke(
            AppFloatingTokens.processSelectedBorder,
            borderColor
        )

    ) {

        Column(

            modifier = Modifier
                .fillMaxWidth()
                .heightIn(
                    min = AppFloatingTokens.bottomNavigationHeight
                )
                .selectable(
                    selected = selected,
                    onClick = onClick,
                    role = Role.Tab
                )
                .padding(
                    AppFloatingTokens.processButtonPadding
                ),

            horizontalAlignment = Alignment.CenterHorizontally,

            verticalArrangement = Arrangement.spacedBy(
                AppFloatingTokens.processButtonSpacing,
                Alignment.CenterVertically
            )

        ) {

            AppNavigationIcon(

                type = item.icon,

                color = item.foreground,

                iconSize =
                    AppFloatingTokens.processButtonIconSize
            )

            Text(

                text = item.label,

                color = item.foreground,

                style = MaterialTheme.typography.labelMedium,

                fontWeight = if (selected) {

                    FontWeight.Bold

                } else {

                    FontWeight.Medium
                },

                textAlign = TextAlign.Center,

                maxLines = 2
            )
        }
    }
}