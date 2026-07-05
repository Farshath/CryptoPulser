package com.farshath.cryptopulse.navigation

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.farshath.cryptopulse.ui.screens.*
import com.farshath.cryptopulse.ui.viewmodel.*

@Composable
fun NavGraph(navController: NavHostController) {
    val context = LocalContext.current
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            val viewModel: AuthViewModel = hiltViewModel()
            SplashScreen(onNavigateToLogin = {
                val startRoute = if (viewModel.isUserLoggedIn()) Screen.Home.route else Screen.Login.route
                navController.navigate(startRoute) {
                    popUpTo(Screen.Splash.route) { inclusive = true }
                }
            })
        }
        composable(Screen.Login.route) {
            val viewModel: AuthViewModel = hiltViewModel()
            LoginScreen(
                viewModel = viewModel,
                onNavigateToRegister = { navController.navigate(Screen.Register.route) },
                onNavigateToHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.Register.route) {
            val viewModel: AuthViewModel = hiltViewModel()
            RegisterScreen(
                viewModel = viewModel,
                onNavigateToLogin = { navController.popBackStack() },
                onNavigateToHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Register.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.ForgotPassword.route) {
            val viewModel: AuthViewModel = hiltViewModel()
            ForgotPasswordScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Home.route) {
            val viewModel: MarketViewModel = hiltViewModel()
            HomeScreen(
                viewModel = viewModel,
                onNavigateToDetails = { coinId ->
                    navController.navigate(Screen.CoinDetails.createRoute(coinId))
                }
            )
        }
        composable(Screen.Markets.route) {
            val viewModel: MarketViewModel = hiltViewModel()
            MarketsScreen(
                viewModel = viewModel,
                onNavigateToDetails = { coinId ->
                    navController.navigate(Screen.CoinDetails.createRoute(coinId))
                }
            )
        }
        composable(Screen.CoinDetails.route) {
            val viewModel: CoinDetailViewModel = hiltViewModel()
            CoinDetailScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Watchlist.route) {
            val viewModel: WatchlistViewModel = hiltViewModel()
            WatchlistScreen(
                viewModel = viewModel,
                onNavigateToDetails = { coinId ->
                    navController.navigate(Screen.CoinDetails.createRoute(coinId))
                }
            )
        }
        composable(Screen.News.route) {
            val viewModel: NewsViewModel = hiltViewModel()
            NewsScreen(
                viewModel = viewModel,
                onNewsClick = { url ->
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                    context.startActivity(intent)
                }
            )
        }
        composable(Screen.Profile.route) {
            val viewModel: AuthViewModel = hiltViewModel()
            ProfileScreen(
                viewModel = viewModel,
                onNavigateToSettings = { navController.navigate(Screen.Settings.route) },
                onLogout = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(navController.graph.startDestinationId) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.Settings.route) {
            SettingsScreen(onNavigateBack = { navController.popBackStack() })
        }
    }
}
