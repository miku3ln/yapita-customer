package com.yapita.customer.config

import com.yapita.designsystem.color.AppProcessColor
import com.yapita.designsystem.color.AppProcessColors
import com.yapita.designsystem.component.icon.AppNavigationIconType
import com.yapita.designsystem.component.navigation.AppProcessNavigationItem

enum class AppProcess(

    val id: String,

    val label: String,

    val description: String,

    val searchPlaceholder: String,

    val icon: AppNavigationIconType,

    val lightColors: AppProcessColor,

    val darkColors: AppProcessColor

) {

    Shopping(

        id = "shopping",

        label = "Compra",

        description = "Descubre productos y servicios",

        searchPlaceholder = "Buscar productos y servicios",

        icon = AppNavigationIconType.Shopping,

        lightColors = AppProcessColors.Shopping,

        darkColors = AppProcessColors.ShoppingDark
    ),

    Places(

        id = "places",

        label = "Ven",

        description = "Descubre lugares y rutas",

        searchPlaceholder = "Buscar lugares y rutas",

        icon = AppNavigationIconType.Places,

        lightColors = AppProcessColors.Places,

        darkColors = AppProcessColors.PlacesDark
    ),

    Activities(

        id = "activities",

        label = "Haz",

        description = "Descubre eventos y actividades",

        searchPlaceholder = "Buscar eventos y actividades",

        icon = AppNavigationIconType.Activities,

        lightColors = AppProcessColors.Activities,

        darkColors = AppProcessColors.ActivitiesDark
    ),

    Rewards(

        id = "rewards",

        label = "Gana",

        description = "Descubre tareas y gana Yapitas",

        searchPlaceholder = "Buscar tareas y recompensas",

        icon = AppNavigationIconType.Rewards,

        lightColors = AppProcessColors.Rewards,

        darkColors = AppProcessColors.RewardsDark
    );

    fun colors(
        darkTheme: Boolean
    ): AppProcessColor {

        return if (darkTheme) {
            darkColors
        } else {
            lightColors
        }
    }

    fun toNavigationItem(
        darkTheme: Boolean
    ): AppProcessNavigationItem {

        val colors = colors(darkTheme)

        return AppProcessNavigationItem(

            id = id,

            label = label,

            icon = icon,

            foreground = colors.foreground,

            background = colors.background
        )
    }

    companion object {

        val Default = Activities

        fun fromId(id: String): AppProcess? {

            return entries.firstOrNull {
                it.id == id
            }
        }
    }
}