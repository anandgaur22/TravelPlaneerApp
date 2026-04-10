package com.google.buildwithai

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.google.buildwithai.ui.components.BottomNavBar
import com.google.buildwithai.ui.screens.ExpensesScreen
import com.google.buildwithai.ui.screens.HomeScreen
import com.google.buildwithai.ui.screens.LoginScreen
import com.google.buildwithai.ui.screens.OnboardingScreen
import com.google.buildwithai.ui.screens.SettingsScreen
import com.google.buildwithai.ui.screens.SignupScreen
import com.google.buildwithai.ui.screens.SplashScreen
import com.google.buildwithai.ui.screens.TripsScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Define routes that should exhibit the bottom navigation bar
    val bottomNavRoutes = listOf("home", "trips", "expenses", "settings")
    val showBottomNav = currentRoute in bottomNavRoutes

    Scaffold(
        bottomBar = {
            if (showBottomNav) {
                BottomNavBar(
                    currentRoute = currentRoute,
                    onNavigate = { route ->
                        navController.navigate(route) {
                            popUpTo(navController.graph.startDestinationId) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "splash",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("splash") {
                SplashScreen(
                    onNavigateToOnboarding = {
                        navController.navigate("onboarding") {
                            popUpTo("splash") { inclusive = true }
                        }
                    }
                )
            }
            composable("onboarding") {
                OnboardingScreen(
                    onNavigateToLogin = {
                        navController.navigate("login") {
                            popUpTo("onboarding") { inclusive = true }
                        }
                    }
                )
            }
            composable("login") {
                LoginScreen(
                    onNavigateToSignup = {
                        navController.navigate("signup")
                    },
                    onLoginSuccess = {
                        navController.navigate("home") {
                            popUpTo("login") { inclusive = true }
                        }
                    }
                )
            }
            composable("signup") {
                SignupScreen(
                    onNavigateToLogin = {
                        navController.popBackStack()
                    },
                    onSignupSuccess = {
                        navController.navigate("home") {
                            popUpTo("signup") { inclusive = true }
                        }
                    }
                )
            }
            composable("home") {
                HomeScreen()
            }
            composable("trips") {
                TripsScreen()
            }
            composable("expenses") {
                ExpensesScreen(
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }
            composable("settings") {
                SettingsScreen(
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}
