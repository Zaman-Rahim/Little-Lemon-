package com.example.littlelemon.navigation

sealed class Destinations(val route: String) {
    data object Onboarding : Destinations("onboarding")
    data object Home : Destinations("home")
    data object Profile : Destinations("profile")
}
