package com.yapita.customer.config

import com.yapita.designsystem.component.navigation.AppLanguageOption
import com.yapita.designsystem.theme.AppThemeMode

object AppConfig {

    // ==========================================
    // APPLICATION
    // ==========================================

    const val APP_NAME = "Yapita"

    const val DEFAULT_LANGUAGE = "es"

    // ==========================================
    // THEME
    // ==========================================

    val DEFAULT_THEME_MODE = AppThemeMode.System

    // ==========================================
    // MAP
    // ==========================================

    const val DEFAULT_LATITUDE = 0.2343

    const val DEFAULT_LONGITUDE = -78.2625

    const val DEFAULT_MAP_ZOOM = 14f

    // ==========================================
    // LANGUAGES
    // ==========================================

    val languages = listOf(

        AppLanguageOption(

            code = "es",

            label = "Español",

            flag = "🇪🇨"
        ),

        AppLanguageOption(

            code = "ki",

            label = "Kichwa",

            flag = "🇪🇨"
        ),

        AppLanguageOption(

            code = "en",

            label = "English",

            flag = "🇺🇸"
        )
    )
}