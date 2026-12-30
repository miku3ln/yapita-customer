package com.yapita.designsystem.component.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import com.yapita.designsystem.component.icon.*
import com.yapita.designsystem.tokens.AppFloatingTokens

data class AppLanguageOption(

    val code: String,

    val label: String,

    val flag: String
)

@Composable
fun AppLanguageButton(
    selectedLanguage: AppLanguageOption,
    languages: List<AppLanguageOption>,
    onLanguageSelected: (AppLanguageOption) -> Unit,
    modifier: Modifier = Modifier
) {

    var expanded by remember {
        mutableStateOf(false)
    }

    Box(modifier = modifier) {

        Surface(
            onClick = {
                expanded = true
            },
            shape = CircleShape,
            color = MaterialTheme.colorScheme.surface,
            shadowElevation = AppFloatingTokens.buttonElevation
        ) {

            Row(
                modifier = Modifier
                    .height(AppFloatingTokens.languageHeight)
                    .padding(
                        horizontal =
                            AppFloatingTokens.languageHorizontalPadding
                    ),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(5.dp)
            ) {

                Text(selectedLanguage.flag)

                Text(
                    text = selectedLanguage.code.uppercase(),
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.labelLarge
                )

                AppNavigationIcon(
                    type = AppNavigationIconType.ChevronDown,
                    color = MaterialTheme.colorScheme.primary,
                    iconSize = 16.dp
                )
            }
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = {
                expanded = false
            }
        ) {

            languages.forEach { language ->

                DropdownMenuItem(
                    text = {

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {

                            Text(language.flag)

                            Text(language.label)
                        }
                    },
                    onClick = {

                        expanded = false

                        onLanguageSelected(language)
                    }
                )
            }
        }
    }
}