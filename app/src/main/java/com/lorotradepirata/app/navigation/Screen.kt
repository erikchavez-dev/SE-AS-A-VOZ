package com.lorotradepirata.app.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Translation : Screen("translation")
    object History : Screen("history")
    object Profile : Screen("profile")
}
