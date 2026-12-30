package com.yapita.designsystem.component.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow

import com.yapita.designsystem.component.icon.*
import com.yapita.designsystem.tokens.AppFloatingTokens

@Composable
fun AppFloatingSearch(
    value: String,
    onValueChange: (String) -> Unit,
    onSearch: () -> Unit,
    onFilterClick: () -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "Buscar lugares y actividades",
    searchDescription: String = "Buscar",
    filterDescription: String = "Filtros",
    accentColor: Color = MaterialTheme.colorScheme.primary,
    onClear: (() -> Unit)? = null
) {

    val colors = MaterialTheme.colorScheme

    Surface(

        modifier = modifier
            .fillMaxWidth()
            .heightIn(
                min = AppFloatingTokens.searchHeight
            ),

        shape = CircleShape,

        color = colors.surface,

        shadowElevation =
            AppFloatingTokens.searchElevation

    ) {

        Row(

            modifier = Modifier.padding(
                horizontal = AppFloatingTokens.headerSpacing
            ),

            verticalAlignment = Alignment.CenterVertically

        ) {

            // SEARCH BUTTON

            IconButton(

                onClick = onSearch,

                modifier = Modifier.semantics {
                    contentDescription = searchDescription
                }

            ) {

                AppNavigationIcon(

                    type = AppNavigationIconType.Search,

                    color = accentColor,

                    iconSize =
                        AppFloatingTokens.searchIconSize
                )
            }

            // SEARCH INPUT

            BasicTextField(

                value = value,

                onValueChange = onValueChange,

                modifier = Modifier
                    .weight(1f)
                    .semantics {
                        contentDescription = placeholder
                    },

                singleLine = true,

                textStyle = MaterialTheme.typography.bodyMedium.copy(
                    color = colors.onSurface
                ),

                cursorBrush = SolidColor(accentColor),

                keyboardOptions = KeyboardOptions(
                    imeAction = ImeAction.Search
                ),

                keyboardActions = KeyboardActions(

                    onSearch = {
                        onSearch()
                    }
                ),

                decorationBox = { innerTextField ->

                    Box(
                        contentAlignment = Alignment.CenterStart
                    ) {

                        if (value.isEmpty()) {

                            Text(

                                text = placeholder,

                                color = colors.onSurfaceVariant,

                                style = MaterialTheme.typography.bodyMedium,

                                maxLines = 1,

                                overflow = TextOverflow.Ellipsis
                            )
                        }

                        innerTextField()
                    }
                }
            )

            // CLEAR BUTTON

            if (value.isNotEmpty()) {

                IconButton(

                    modifier = Modifier.semantics {
                        contentDescription = "Limpiar búsqueda"
                    },

                    onClick = {

                        onValueChange("")

                        onClear?.invoke()
                    }

                ) {

                    AppNavigationIcon(

                        type = AppNavigationIconType.Close,

                        color = colors.onSurfaceVariant
                    )
                }
            }

            // DIVIDER

            Box(

                modifier = Modifier

                    .width(
                        AppFloatingTokens.dividerWidth
                    )

                    .height(
                        AppFloatingTokens.dividerHeight
                    )

                    .background(
                        colors.outlineVariant
                    )
            )

            // FILTER BUTTON

            IconButton(

                onClick = onFilterClick,

                modifier = Modifier

                    .size(
                        AppFloatingTokens.filterButtonSize
                    )

                    .semantics {
                        contentDescription = filterDescription
                    }

            ) {

                AppNavigationIcon(

                    type = AppNavigationIconType.Filter,

                    color = accentColor
                )
            }
        }
    }
}