package com.example.nammarailubuddy.ui.splash

import androidx.compose.runtime.*
import androidx.navigation.NavController
import kotlinx.coroutines.delay
import com.google.firebase.auth.FirebaseAuth

@Composable
fun SplashScreen(navController: NavController) {

    LaunchedEffect(Unit) {

        delay(1500)

        val user = FirebaseAuth.getInstance().currentUser

        if (user != null) {
            // ✅ Already logged in → go to home
            navController.navigate("home") {
                popUpTo("splash") { inclusive = true }
            }
        } else {
            // ❌ Not logged in → go to login
            navController.navigate("login") {
                popUpTo("splash") { inclusive = true }
            }
        }
    }
}