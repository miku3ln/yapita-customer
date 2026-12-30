package com.yapita.designsystem.component.input

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role

import com.yapita.designsystem.theme.AppThemeMode
import com.yapita.designsystem.tokens.AppSpacing
import com.yapita.designsystem.accessibility.AppAccessibility

@Composable
fun AppThemeSelector(

    selectedMode: AppThemeMode,

    onModeSelected: (AppThemeMode) -> Unit,

    modifier: Modifier = Modifier,

    title: String = "Apariencia",

    lightLabel: String = "Modo claro",

    darkLabel: String = "Modo oscuro",

    systemLabel: String = "Según el dispositivo"

) {

    val colors = MaterialTheme.colorScheme

    val typography = MaterialTheme.typography

    Column(

        modifier = modifier
            .fillMaxWidth()
            .selectableGroup(),

        verticalArrangement =
            Arrangement.spacedBy(AppSpacing.sm)

    ) {

        Text(

            text = title,

            color = colors.onSurface,

            style = typography.titleMedium
        )

        AppThemeMode.entries.forEach { mode ->

            val selected = selectedMode == mode

            val label = when (mode) {

                AppThemeMode.Light -> lightLabel

                AppThemeMode.Dark -> darkLabel

                AppThemeMode.System -> systemLabel
            }

            Row(

                modifier = Modifier

                    .fillMaxWidth()

                    .heightIn(
                        min = AppAccessibility.minimumTouchTarget
                    )

                    .selectable(

                        selected = selected,

                        onClick = {
                            onModeSelected(mode)
                        },

                        role = Role.RadioButton
                    )

                    .padding(
                        horizontal = AppSpacing.sm
                    ),

                verticalAlignment =
                    Alignment.CenterVertically,

                horizontalArrangement =
                    Arrangement.spacedBy(AppSpacing.md)

            ) {

                RadioButton(

                    selected = selected,

                    onClick = null
                )

                Text(

                    text = label,

                    style = typography.bodyMedium,

                    color = if (selected) {

                        colors.primary

                    } else {

                        colors.onSurface
                    }
                )
            }
        }
    }
}