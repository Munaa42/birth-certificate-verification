package com.example.birthverificationsystem1.navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.birthverificationsystem1.screens.*

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {

        // Splash Screen
        composable("splash") {
            SplashScreen(navController)
        }


        // Login Screen
        composable(Routes.LOGIN) {
            LoginScreen(navController)
        }


        // Register Screen
        composable(Routes.REGISTER) {
            RegisterScreen(navController)
        }


        // Home Screen
        composable(Routes.HOME) {
            HomeScreen(navController)
        }


        // Upload Birth Certificate Screen
        composable(Routes.UPLOAD) {
            UploadScreen(navController)
        }


        // Verification Status Screen
        composable(Routes.STATUS) {
            StatusScreen(navController)
        }


        // Profile Screen
        composable(Routes.PROFILE) {
            ProfileScreen(navController)
        }
    }
}
