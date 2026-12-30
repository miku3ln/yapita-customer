package com.yapita.customer.state

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.channels.BufferOverflow

import com.yapita.customer.config.AppConfig
import com.yapita.customer.config.AppProcess
import com.yapita.designsystem.component.navigation.AppLanguageOption
import com.yapita.designsystem.theme.AppThemeMode

// ==========================================
// PANELS
// ==========================================

enum class AppPanel {

    None,
    Menu,
    Login,
    Filter
}

// ==========================================
// GLOBAL UI STATE
// ==========================================

data class AppUiState(

    val language: AppLanguageOption =
        AppConfig.languages.first(),

    val searchQuery: String = "",

    val activePanel: AppPanel =
        AppPanel.None,

    val activeProcess: AppProcess =
        AppProcess.Default,

    val isAuthenticated: Boolean = false,

    val yapitas: Int = 0,

    val latitude: Double =
        AppConfig.DEFAULT_LATITUDE,

    val longitude: Double =
        AppConfig.DEFAULT_LONGITUDE,

    val zoom: Float =
        AppConfig.DEFAULT_MAP_ZOOM,

    // GLOBAL THEME

    val themeMode: AppThemeMode =
        AppConfig.DEFAULT_THEME_MODE
)

// ==========================================
// GLOBAL UI EVENTS
// ==========================================

sealed interface AppUiEvent {

    data class ShowMessage(
        val message: String
    ) : AppUiEvent
}

// ==========================================
// GLOBAL STATE CONTROLLER
// ==========================================

object AppGlobalState {

    // ==========================================
    // GLOBAL STATE
    // ==========================================

    private val _state = MutableStateFlow(
        AppUiState()
    )

    val state = _state.asStateFlow()

    // ==========================================
    // GLOBAL UI EVENTS
    // ==========================================

    private val _events = MutableSharedFlow<AppUiEvent>(

        replay = 0,

        extraBufferCapacity = 16,

        onBufferOverflow = BufferOverflow.DROP_OLDEST
    )

    val events = _events.asSharedFlow()

    // ==========================================
    // MESSAGE
    // ==========================================

    fun showMessage(message: String) {

        _events.tryEmit(
            AppUiEvent.ShowMessage(message)
        )
    }

    // ==========================================
    // LANGUAGE
    // ==========================================

    fun setLanguage(
        language: AppLanguageOption
    ) {

        _state.update {

            it.copy(language = language)
        }

        showMessage(
            "Idioma seleccionado: ${language.label}"
        )
    }

    // ==========================================
    // SEARCH
    // ==========================================

    fun setSearchQuery(query: String) {

        _state.update {

            it.copy(searchQuery = query)
        }
    }

    fun executeSearch() {

        val current = _state.value

        val query = current.searchQuery.trim()

        if (query.isEmpty()) {

            showMessage(
                "Buscar en ${current.activeProcess.label}"
            )

        } else {

            showMessage(
                "Buscando \"$query\" en " +
                        current.activeProcess.label
            )
        }

        // Posteriormente:
        // Ejecutar servicio según activeProcess.
    }

    // ==========================================
    // PROCESS NAVIGATION
    // ==========================================

    fun selectProcess(process: AppProcess) {

        _state.update { current ->

            if (current.activeProcess == process) {

                current

            } else {

                current.copy(

                    activeProcess = process,

                    searchQuery = "",

                    activePanel = AppPanel.None
                )
            }
        }

        // Mostrar feedback incluso cuando
        // el proceso ya estaba seleccionado.

        showMessage(
            "${process.label}: ${process.description}"
        )
    }

    // ==========================================
    // PANELS
    // ==========================================

    fun openPanel(panel: AppPanel) {

        _state.update {

            it.copy(activePanel = panel)
        }
    }

    fun closePanel() {

        _state.update {

            it.copy(activePanel = AppPanel.None)
        }
    }

    // ==========================================
    // AUTHENTICATION
    // ==========================================

    fun setAuthenticated(
        authenticated: Boolean
    ) {

        _state.update {

            it.copy(
                isAuthenticated = authenticated
            )
        }
    }

    // ==========================================
    // YAPITAS
    // ==========================================

    fun setYapitas(points: Int) {

        _state.update {

            it.copy(yapitas = points)
        }
    }

    // ==========================================
    // MAP
    // ==========================================

    fun updateMapPosition(

        latitude: Double,

        longitude: Double,

        zoom: Float

    ) {

        _state.update {

            it.copy(

                latitude = latitude,

                longitude = longitude,

                zoom = zoom
            )
        }
    }

    // ==========================================
    // GLOBAL THEME MANAGEMENT
    // ==========================================

    fun setThemeMode(
        mode: AppThemeMode,
        notify: Boolean = true
    ) {

        _state.update { current ->

            current.copy(
                themeMode = mode
            )
        }

        if (notify) {

            val message = when (mode) {

                AppThemeMode.Light ->
                    "Tema claro activado"

                AppThemeMode.Dark ->
                    "Tema oscuro activado"

                AppThemeMode.System ->
                    "Tema automático activado"
            }

            showMessage(message)
        }
    }

    fun setDarkTheme(
        notify: Boolean = true
    ) {

        setThemeMode(
            mode = AppThemeMode.Dark,
            notify = notify
        )
    }

    fun setLightTheme(
        notify: Boolean = true
    ) {

        setThemeMode(
            mode = AppThemeMode.Light,
            notify = notify
        )
    }

    fun setSystemTheme(
        notify: Boolean = true
    ) {

        setThemeMode(
            mode = AppThemeMode.System,
            notify = notify
        )
    }

    fun toggleTheme(
        currentlyDark: Boolean,
        notify: Boolean = true
    ) {

        val nextMode = if (currentlyDark) {

            AppThemeMode.Light

        } else {

            AppThemeMode.Dark
        }

        setThemeMode(
            mode = nextMode,
            notify = notify
        )
    }

    fun getThemeMode(): AppThemeMode {

        return _state.value.themeMode
    }
}