package com.example.nammarailubuddy.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import com.example.nammarailubuddy.ui.splash.SplashScreen
import com.example.nammarailubuddy.ui.auth.LoginScreen
import com.example.nammarailubuddy.ui.auth.SignupScreen
import com.example.nammarailubuddy.ui.home.HomeScreen
import com.example.nammarailubuddy.ui.station.StationScreen
import com.example.nammarailubuddy.ui.platform.PlatformInfoScreen
import com.example.nammarailubuddy.ui.platform.PlatformPingScreen
import com.example.nammarailubuddy.ui.platform.PlatformTrainDetailsScreen
import com.example.nammarailubuddy.ui.coach.CoachScreen
import com.example.nammarailubuddy.ui.alert.DestinationAlertScreen  // ✅ ONLY ALERT SCREEN NOW
import com.example.nammarailubuddy.ui.profile.ProfileScreen
import com.example.nammarailubuddy.ui.screens.AboutUsScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {

        // Splash
        composable("splash") {
            SplashScreen(navController)
        }

        // Auth
        composable("login") {
            LoginScreen(navController)
        }

        composable("signup") {
            SignupScreen(navController)
        }

        // Home
        composable("home") {
            HomeScreen(navController)
        }

        // Station
        composable("station") {
            StationScreen(navController)
        }

        // PLATFORM LIST
        composable("platformInfo/{city}/{stationId}/{stationName}") {
            PlatformInfoScreen(
                navController = navController,
                city = it.arguments?.getString("city") ?: "",
                stationId = it.arguments?.getString("stationId") ?: "",
                stationName = it.arguments?.getString("stationName") ?: ""
            )
        }

        // TRAIN DETAILS
        composable("trainDetails/{city}/{stationId}/{platformId}/{stationName}") {
            PlatformTrainDetailsScreen(
                navController = navController,
                city = it.arguments?.getString("city") ?: "",
                stationId = it.arguments?.getString("stationId") ?: "",
                platformId = it.arguments?.getString("platformId") ?: "",
                stationName = it.arguments?.getString("stationName") ?: ""
            )
        }

        // PLATFORM PING
        composable("platformPing/{city}/{stationId}/{platformId}/{stationName}") {
            PlatformPingScreen(
                city = it.arguments?.getString("city") ?: "",
                stationId = it.arguments?.getString("stationId") ?: "",
                platformId = it.arguments?.getString("platformId") ?: "",
                stationName = it.arguments?.getString("stationName") ?: ""
            )
        }

        // Coach
        composable("coach") {
            CoachScreen()
        }

        // ✅ DESTINATION ALERT (REPLACED OLD ALERT)
        composable("destinationAlert") {
            DestinationAlertScreen()
        }

        // Profile
        composable("profile") {
            ProfileScreen(navController)
        }

        // About
        composable("about_us") {
            AboutUsScreen(navController)
        }
    }
}