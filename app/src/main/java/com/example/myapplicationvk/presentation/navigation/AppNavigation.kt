package com.example.myapplicationvk.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.myapplicationvk.presentation.screens.AppDetailScreen
import com.example.myapplicationvk.presentation.screens.AppListScreen

sealed class Screen(val route: String) {
    object AppList : Screen("app_list")
    object AppDetail : Screen("app_detail/{appId}") {
        fun passId(id: Int): String = "app_detail/$id"
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.AppList.route
    ) {
        composable(Screen.AppList.route) {
            AppListScreen(
                onAppClick = { appId ->
                    navController.navigate(Screen.AppDetail.passId(appId))
                }
            )
        }

        composable(
            route = Screen.AppDetail.route,
            arguments = listOf(navArgument("appId") { type = NavType.IntType })
        ) { backStackEntry ->
            val appId = backStackEntry.arguments?.getInt("appId") ?: 0
            AppDetailScreen(
                appId = appId,
                onBackClick = { navController.navigateUp() }
            )
        }
    }
}