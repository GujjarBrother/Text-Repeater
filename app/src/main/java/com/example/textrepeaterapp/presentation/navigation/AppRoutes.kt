package com.example.textrepeaterapp.presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class AppRoutes {

    @Serializable
    data object SplashRoute : AppRoutes()

    @Serializable
    data object HomeRoute : AppRoutes()

    @Serializable
    data class TextRepeaterRoute(val quickRepliesData: String? = null) : AppRoutes()

    @Serializable
    data object QuickRepliesRoute : AppRoutes()
}