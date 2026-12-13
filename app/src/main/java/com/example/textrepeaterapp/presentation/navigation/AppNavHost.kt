package com.example.textrepeaterapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.example.textrepeaterapp.domain.models.History
import com.example.textrepeaterapp.presentation.home.HomeScreen
import com.example.textrepeaterapp.presentation.quickReplies.QuickRepliesScreen
import com.example.textrepeaterapp.presentation.splash.SplashScreen
import com.example.textrepeaterapp.presentation.textRepeater.TextRepeaterScreen
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

@Composable
fun AppNavHost(
    navHostController: NavHostController
) {
    val navigationActions = NavigationActions(navHostController = navHostController)

    NavHost(
        navController = navHostController,
        startDestination = AppRoutes.SplashRoute
    ) {
        composable<AppRoutes.SplashRoute> {
            SplashScreen(
                navigateToNext = {
                    navigationActions.navigateToHomeScreen.invoke()
                }
            )
        }

        composable<AppRoutes.HomeRoute> {
            HomeScreen(
                textRepeaterCallback = {
                    navigationActions.navigateToTextRepeaterScreen.invoke(it)
                },
                quickRepliesCallback = {
                    navigationActions.navigateToQuickRepliesScreen.invoke()
                }
            )
        }

        composable<AppRoutes.TextRepeaterRoute> {
            val currentRoute = it.toRoute<AppRoutes.TextRepeaterRoute>()
            val data: Pair<History, Int>? = currentRoute.quickRepliesData?.let { jsonData ->
                val type = object : TypeToken<Pair<History, Int>>() {}.type
                Gson().fromJson(jsonData, type)
            }
            TextRepeaterScreen(
                history = data?.first,
                tabName = data?.second,
                onBackClickCallBack = {
                    navigationActions.goBack.invoke()
                }
            )
        }

        composable<AppRoutes.QuickRepliesRoute> {
            QuickRepliesScreen(
                onBackClickCallBack = {
                    navigationActions.goBack.invoke()
                },
                onItemClickCallback = { history, tabName ->
                    val quickRepliesData = Gson().toJson(Pair(history, tabName))
                    navigationActions.navigateToTextRepeaterScreen.invoke(quickRepliesData)
                }
            )
        }
    }
}