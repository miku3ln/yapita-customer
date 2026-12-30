package com.yapita.designsystem.component.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

import com.yapita.designsystem.component.button.*
import com.yapita.designsystem.component.icon.*
import com.yapita.designsystem.tokens.AppFloatingTokens

@Composable
fun AppFloatingHeader(
    selectedLanguage: AppLanguageOption,
    languages: List<AppLanguageOption>,
    onLanguageSelected: (AppLanguageOption) -> Unit,
    onAccountClick: () -> Unit,
    onMenuClick: () -> Unit,
    modifier: Modifier = Modifier,
    accountDescription: String = "Iniciar sesión",
    menuDescription: String = "Menú principal",
    logo: @Composable () -> Unit
) {

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(
                horizontal =
                    AppFloatingTokens.headerHorizontalPadding
            ),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(
            AppFloatingTokens.headerSpacing
        )
    ) {

        Box(
            modifier = Modifier.size(
                AppFloatingTokens.logoSize
            ),
            contentAlignment = Alignment.Center
        ) {

            logo()
        }

        Spacer(
            modifier = Modifier.weight(1f)
        )

        AppLanguageButton(
            selectedLanguage = selectedLanguage,
            languages = languages,
            onLanguageSelected = onLanguageSelected
        )

        AppFloatingButton(
            icon = AppNavigationIconType.Account,
            description = accountDescription,
            onClick = onAccountClick
        )

        AppFloatingButton(
            icon = AppNavigationIconType.Menu,
            description = menuDescription,
            onClick = onMenuClick,
            variant = AppFloatingButtonVariant.Brand
        )
    }
}