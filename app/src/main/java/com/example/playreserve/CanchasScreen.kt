package com.example.playreserve

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun CanchasScreen(navController: NavController) {
    val canchas = listOf(
        "Cancha Fútbol 5 - C$ 1,200/hora",
        "Cancha Fútbol 7 - C$ 1,800/hora",
        "Cancha Básquetbol - C$ 900/hora"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Text("Canchas disponibles", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        canchas.forEach { cancha ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(cancha, style = MaterialTheme.typography.titleMedium)
                    Text("Estado: Disponible")

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(onClick = { navController.navigate("reserva") }) {
                        Text("Reservar")
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        TextButton(onClick = { navController.navigate("home") }) {
            Text("Volver al inicio")
        }
    }
}