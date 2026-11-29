package com.example.littlelemon.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.littlelemon.data.UserPreferences
import com.example.littlelemon.ui.screens.HomeScreen
import com.example.littlelemon.ui.screens.OnboardingScreen
import com.example.littlelemon.ui.screens.ProfileScreen

@Composable
fun Navigation(
    navController: NavHostController,
    userPreferences: UserPreferences
) {
    val startDestination = if (userPreferences.isRegistered) {
        Destinations.Home.route
    } else {
        Destinations.Onboarding.route
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Destinations.Onboarding.route) {
            OnboardingScreen(
                userPreferences = userPreferences,
                onRegistered = {
                    navController.navigate(Destinations.Home.route) {
                        popUpTo(Destinations.Onboarding.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Destinations.Home.route) {
            HomeScreen(
                onProfileClick = {
                    navController.navigate(Destinations.Profile.route)
                }
            )
        }

        composable(Destinations.Profile.route) {
            ProfileScreen(
                userPreferences = userPreferences,
                onLoggedOut = {
                    navController.navigate(Destinations.Onboarding.route) {
                        popUpTo(Destinations.Home.route) { inclusive = true }
                    }
                }
            )
        }
    }
}
