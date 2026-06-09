package com.lorotradepirata.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.lorotradepirata.app.ui.history.HistoryScreen
import com.lorotradepirata.app.ui.home.HomeScreen
import com.lorotradepirata.app.ui.profile.ProfileScreen
import com.lorotradepirata.app.ui.translation.TranslationScreen

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(navController = navController)
        }
        composable(Screen.Translation.route) {
            TranslationScreen(navController = navController)
        }
        composable(Screen.History.route) {
            HistoryScreen(navController = navController)
        }
        composable(Screen.Profile.route) {
            ProfileScreen(navController = navController)
        }
    }
}
