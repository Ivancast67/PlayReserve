package com.example.playreserve

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

/**
 * NAVEGACIÓN CENTRALIZADA
 * Para los estudiantes: Este archivo es el "mapa" de la aplicación.
 * Define qué pantallas existen y cómo se conectan entre sí.
 */
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login" // Empezamos siempre en el Login
    ) {
        
        // PANTALLA: LOGIN
        composable("login") {
            LoginScreen(
                alIniciarSesion = { navController.navigate("home") },
                alClickEnRegistrar = { navController.navigate("home") }
            )
        }

        // PANTALLA: HOME (Menú Principal)
        composable("home") {
            HomeScreen(
                onVerCanchasClick = { navController.navigate("canchas") },
                onCrearReservaClick = { navController.navigate("reserva") },
                onAdminClick = { navController.navigate("admin") }
            )
        }

        // PANTALLA: LISTADO DE CANCHAS
        composable("canchas") {
            CanchasScreen(
                alSeleccionarCancha = { cancha ->
                    // Por ahora solo navegamos, en el futuro pasaríamos el ID de la cancha
                    navController.navigate("reserva")
                },
                alVolver = { navController.popBackStack() }
            )
        }

        // PANTALLA: CONFIGURAR RESERVA
        composable("reserva") {
            ReservaScreen(
                alConfirmarReserva = { navController.navigate("pago") }
            )
        }

        // PANTALLA: PROCESAR PAGO
        composable("pago") {
            PagoScreen(
                alFinalizarTodo = {
                    // Al terminar el pago, volvemos a la Home y "limpiamos" el historial
                    navController.navigate("home") {
                        popUpTo("home") { inclusive = true }
                    }
                }
            )
        }

        // PANTALLA: ADMINISTRADOR
        composable("admin") {
            AdminScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
