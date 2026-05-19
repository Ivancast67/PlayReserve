package com.example.playreserve

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

/**
 * PANTALLA DE LOGIN (La Interfaz de Usuario)
 * Para los estudiantes: Esta función @Composable es la "cara" de la app.
 * No decide NADA, solo le pide al ViewModel que guarde los cambios y ejecute acciones.
 */
@Composable
fun LoginScreen(
    alIniciarSesion: () -> Unit,
    alClickEnRegistrar: () -> Unit,
    miViewModel: LoginViewModel = viewModel() // Acceso al cerebro de la pantalla
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("PlayReserve", style = MaterialTheme.typography.headlineLarge)
        Text("Reserva tus canchas de forma rápida")

        Spacer(modifier = Modifier.height(24.dp))

        // Campo para el Correo
        OutlinedTextField(
            value = miViewModel.correo,
            onValueChange = { miViewModel.alCambiarCorreo(it) },
            label = { Text("Correo electrónico") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Campo para la Contraseña
        OutlinedTextField(
            value = miViewModel.password,
            onValueChange = { miViewModel.alCambiarPassword(it) },
            label = { Text("Contraseña") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Botón principal
        Button(
            onClick = {
                // Le preguntamos al ViewModel si el login es válido
                if (miViewModel.intentarLogin()) {
                    alIniciarSesion() // Notificamos a la navegación que tuvimos éxito
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Iniciar sesión")
        }

        // Enlace para registrarse
        TextButton(
            onClick = alClickEnRegistrar,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("¿No tienes cuenta? Regístrate aquí")
        }
    }
}
