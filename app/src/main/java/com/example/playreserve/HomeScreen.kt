package com.example.playreserve

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    onVerCanchasClick: () -> Unit,
    onCrearReservaClick: () -> Unit,
    onAdminClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Bienvenido a PlayReserve", style = MaterialTheme.typography.headlineMedium)
        Text("Gestioná tus reservas deportivas fácilmente.")

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onVerCanchasClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Ver canchas disponibles")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = onCrearReservaClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Crear reserva")
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = onAdminClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Panel administrador")
        }
    }
}
