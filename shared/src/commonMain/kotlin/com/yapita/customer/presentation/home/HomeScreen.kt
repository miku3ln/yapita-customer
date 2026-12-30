
package com.yapita.customer.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.text.font.FontWeight

import kotlinx.coroutines.flow.collectLatest

import com.yapita.customer.config.AppConfig
import com.yapita.customer.config.AppProcess

import com.yapita.customer.state.AppGlobalState
import com.yapita.customer.state.AppPanel
import com.yapita.customer.state.AppUiEvent

import com.yapita.designsystem.color.BrandColors
import com.yapita.designsystem.component.navigation.AppFloatingHeader
import com.yapita.designsystem.component.navigation.AppFloatingSearch
import com.yapita.designsystem.component.navigation.AppProcessNavigation
import com.yapita.designsystem.tokens.AppFloatingTokens

@Composable
fun HomeScreen() {

    // ==========================================
    // GLOBAL STATE
    // ==========================================

    val state by AppGlobalState.state.collectAsState()

    val currentProcess = state.activeProcess

    val colors = MaterialTheme.colorScheme

    val darkTheme =
        colors.background.luminance() < 0.5f

    val processColors = currentProcess.colors(
        darkTheme
    )

    // ==========================================
    // MAP BACKGROUND
    // ==========================================

    val mapBackground = if (darkTheme) {

        AppConfig.mapPlaceholderDarkColor

    } else {

        AppConfig.mapPlaceholderColor
    }

    // ==========================================
    // PROCESS NAVIGATION ITEMS
    // ==========================================

    val navigationItems = remember(darkTheme) {

        AppProcess.entries.map { process ->

            process.toNavigationItem(darkTheme)
        }
    }

    // ==========================================
    // SNACKBAR
    // ==========================================

    val snackbarHostState = remember {

        SnackbarHostState()
    }

    // Escuchar eventos globales.
    // El mensaje nuevo reemplaza al anterior.

    LaunchedEffect(Unit) {

        AppGlobalState.events.collectLatest { event ->

            when (event) {

                is AppUiEvent.ShowMessage -> {

                    snackbarHostState
                        .currentSnackbarData
                        ?.dismiss()

                    snackbarHostState.showSnackbar(

                        message = event.message,

                        withDismissAction = true,

                        duration = SnackbarDuration.Short
                    )
                }
            }
        }
    }

    // ==========================================
    // ROOT CONTAINER
    // ==========================================

    Box(

        modifier = Modifier
            .fillMaxSize()
            .background(mapBackground)

    ) {

        // ======================================
        // CAPA 1 - MAPA
        // ======================================

        Box(

            modifier = Modifier.fillMaxSize(),

            contentAlignment = Alignment.Center

        ) {

            // Posteriormente:
            // YapitaMap()

            Text(

                text = "Espacio reservado para el mapa",

                color = colors.onSurfaceVariant,

                style = MaterialTheme.typography.bodySmall
            )
        }

        // ======================================
        // CAPA 2 - BARRA SUPERIOR DE MARCA
        // ======================================

        Box(

            modifier = Modifier

                .align(Alignment.TopCenter)

                .statusBarsPadding()

                .fillMaxWidth()

                .height(
                    AppFloatingTokens.brandBarHeight
                )

                .background(
                    BrandColors.Blue
                )
        )

        // ======================================
        // CAPA 3 - HEADER FLOTANTE
        // ======================================

        AppFloatingHeader(

            modifier = Modifier

                .align(Alignment.TopCenter)

                .statusBarsPadding()

                .padding(

                    top = AppFloatingTokens.brandBarHeight +
                            AppFloatingTokens.headerTopPadding
                ),

            selectedLanguage = state.language,

            languages = AppConfig.languages,

            onLanguageSelected = { language ->

                AppGlobalState.setLanguage(language)
            },

            onAccountClick = {

                AppGlobalState.openPanel(
                    AppPanel.Login
                )
            },

            onMenuClick = {

                AppGlobalState.openPanel(
                    AppPanel.Menu
                )
            },

            logo = {

                Text(

                    text = AppConfig.APP_NAME,

                    color = colors.primary,

                    fontWeight = FontWeight.ExtraBold
                )
            }
        )

        // ======================================
        // CAPA 4 - CONTROLES INFERIORES
        // ======================================

        Column(

            modifier = Modifier

                .align(Alignment.BottomCenter)

                .fillMaxWidth()

                .navigationBarsPadding()

                .imePadding()

                .padding(

                    start =
                        AppFloatingTokens.bottomNavigationMargin,

                    end =
                        AppFloatingTokens.bottomNavigationMargin,

                    bottom =
                        AppFloatingTokens.floatingBottomMargin
                ),

            horizontalAlignment =
                Alignment.CenterHorizontally,

            verticalArrangement = Arrangement.spacedBy(
                AppFloatingTokens.floatingControlsSpacing
            )

        ) {

            // ==================================
            // FEEDBACK - SNACKBAR
            // ==================================

            SnackbarHost(

                hostState = snackbarHostState,

                modifier = Modifier.fillMaxWidth()

            ) { snackbarData ->

                Snackbar(

                    snackbarData = snackbarData,

                    shape = RoundedCornerShape(
                        AppFloatingTokens.snackbarRadius
                    ),

                    containerColor =
                        colors.inverseSurface,

                    contentColor =
                        colors.inverseOnSurface
                )
            }

            // ==================================
            // SEARCH
            // ==================================

            AppFloatingSearch(

                value = state.searchQuery,

                onValueChange = { query ->

                    AppGlobalState.setSearchQuery(
                        query
                    )
                },

                placeholder =
                    currentProcess.searchPlaceholder,

                accentColor =
                    processColors.foreground,

                onSearch = {

                    AppGlobalState.executeSearch()
                },

                onFilterClick = {

                    AppGlobalState.openPanel(
                        AppPanel.Filter
                    )
                },

                onClear = {

                    AppGlobalState.showMessage(
                        "Búsqueda limpiada"
                    )
                }
            )

            // ==================================
            // PROCESS NAVIGATION
            // ==================================

            AppProcessNavigation(

                items = navigationItems,

                selectedId = currentProcess.id,

                onItemClick = { item ->

                    val process = AppProcess.fromId(
                        item.id
                    )

                    process?.let {

                        AppGlobalState.selectProcess(it)
                    }
                }
            )
        }

        // ======================================
        // CAPA 5 - PANELES TEMPORALES
        // ======================================

        if (state.activePanel != AppPanel.None) {

            val title = when (state.activePanel) {

                AppPanel.Menu ->
                    "Menú principal"

                AppPanel.Login ->
                    "Iniciar sesión"

                AppPanel.Filter ->
                    "Filtros de ${currentProcess.label}"

                AppPanel.None ->
                    ""
            }

            val description = when (state.activePanel) {

                AppPanel.Menu ->

                    "Has pulsado el botón del menú principal."

                AppPanel.Login ->

                    "Has pulsado el botón de inicio de sesión."

                AppPanel.Filter ->

                    "Has pulsado los filtros del proceso " +
                            currentProcess.label + "."

                AppPanel.None ->
                    ""
            }

            AlertDialog(

                onDismissRequest = {

                    AppGlobalState.closePanel()
                },

                title = {

                    Text(title)
                },

                text = {

                    Text(description)
                },

                confirmButton = {

                    TextButton(

                        onClick = {

                            AppGlobalState.closePanel()
                        }

                    ) {

                        Text("Cerrar")
                    }
                }
            )
        }
    }
}
