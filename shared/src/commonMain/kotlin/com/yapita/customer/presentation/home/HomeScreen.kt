package com.yapita.customer.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import com.yapita.designsystem.component.input.AppThemeSelector

import com.yapita.designsystem.theme.AppThemeContext
import com.yapita.designsystem.tokens.AppFloatingTokens
import com.yapita.designsystem.tokens.AppSpacing

@Composable
fun HomeScreen() {

    // ==========================================
    // GLOBAL STATE
    // ==========================================

    val state by AppGlobalState.state.collectAsState()

    val currentProcess = state.activeProcess

    // ==========================================
    // DESIGN SYSTEM
    // ==========================================

    val colors = MaterialTheme.colorScheme

    val typography = MaterialTheme.typography

    val tokens = AppFloatingTokens

    val darkTheme = AppThemeContext.isDark

    val processColors = currentProcess.colors(
        darkTheme
    )

    // ==========================================
    // MAP BACKGROUND
    // ==========================================

    val mapBackground = colors.surfaceVariant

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

                style = typography.bodySmall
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

                .height(tokens.brandBarHeight)

                .background(BrandColors.Blue)
        )

        // ======================================
        // CAPA 3 - HEADER FLOTANTE
        // ======================================

        AppFloatingHeader(

            modifier = Modifier

                .align(Alignment.TopCenter)

                .statusBarsPadding()

                .padding(

                    top = tokens.brandBarHeight +
                            tokens.headerTopPadding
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

                    style = typography.titleLarge,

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

                    start = tokens.bottomNavigationMargin,

                    end = tokens.bottomNavigationMargin,

                    bottom = tokens.floatingBottomMargin
                ),

            horizontalAlignment =
                Alignment.CenterHorizontally,

            verticalArrangement =
                Arrangement.spacedBy(
                    tokens.floatingControlsSpacing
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
                        tokens.snackbarRadius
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

                    AppGlobalState.setSearchQuery("")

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

                    Column(

                        verticalArrangement =
                            Arrangement.spacedBy(
                                AppSpacing.md
                            )

                    ) {

                        Text(

                            text = description,

                            style = typography.bodyMedium
                        )

                        // ==========================
                        // GLOBAL THEME SELECTOR
                        // ==========================

                        if (
                            state.activePanel == AppPanel.Menu
                        ) {

                            HorizontalDivider()

                            AppThemeSelector(

                                selectedMode =
                                    state.themeMode,

                                onModeSelected = { mode ->

                                    AppGlobalState.setThemeMode(
                                        mode = mode,
                                        notify = false
                                    )
                                }
                            )
                        }
                    }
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