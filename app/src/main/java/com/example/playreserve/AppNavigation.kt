package com.example.playreserve

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable("login") {
            LoginScreen(navController)
        }

        composable("home") {
            HomeScreen(navController)
        }

        composable("canchas") {
            CanchasScreen(navController)
        }

        composable("reserva") {
            ReservaScreen(navController)
        }

        composable("pago") {
            PagoScreen(navController)
        }

        composable("admin") {
            AdminScreen(navController)
        }
    }
}
