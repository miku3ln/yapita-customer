package com.yapita.customer.config

import androidx.compose.ui.graphics.Color

import com.yapita.designsystem.component.navigation.AppLanguageOption

object AppConfig {

    const val APP_NAME = "Yapita"

    const val DEFAULT_LANGUAGE = "es"

    const val DEFAULT_LATITUDE = 0.2343

    const val DEFAULT_LONGITUDE = -78.2625

    const val DEFAULT_MAP_ZOOM = 14f

    // FONDO TEMPORAL DEL MAPA

    val mapPlaceholderColor = Color(0xFFF0F2F5)

    val mapPlaceholderDarkColor = Color(0xFF1E293B)

    // IDIOMAS DISPONIBLES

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