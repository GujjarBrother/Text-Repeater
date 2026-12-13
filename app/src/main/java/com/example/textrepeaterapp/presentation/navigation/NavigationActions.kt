package com.example.textrepeaterapp.presentation.navigation

import androidx.navigation.NavHostController

class NavigationActions(
    private val navHostController: NavHostController
) {
    val goBack = {
        navHostController.popBackStack()
    }

    val navigateToHomeScreen = {
        navHostController.navigate(route = AppRoutes.HomeRoute) {
            popUpTo(AppRoutes.SplashRoute) {
                inclusive = true
            }
        }
    }

    val navigateToTextRepeaterScreen: (String?) -> Unit = {
        navHostController.navigate(route = AppRoutes.TextRepeaterRoute(it))
    }

    val navigateToQuickRepliesScreen = {
        navHostController.navigate(route = AppRoutes.QuickRepliesRoute)
    }
}