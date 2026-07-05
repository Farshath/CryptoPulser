package com.farshath.cryptopulse.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash_screen")
    object Login : Screen("login_screen")
    object Register : Screen("register_screen")
    object ForgotPassword : Screen("forgot_password_screen")
    object Home : Screen("home_screen")
    object Markets : Screen("markets_screen")
    object CoinDetails : Screen("coin_details_screen/{coinId}") {
        fun createRoute(coinId: String) = "coin_details_screen/$coinId"
    }
    object Watchlist : Screen("watchlist_screen")
    object News : Screen("news_screen")
    object Profile : Screen("profile_screen")
    object Settings : Screen("settings_screen")
}
