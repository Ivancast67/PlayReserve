package com.example.playreserve


import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.Composable
import androidx.navigation.NavController

@Composable
fun HomeScreen(navController: NavController) {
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
            onClick = { navController.navigate("canchas") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Ver canchas disponibles")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = { navController.navigate("reserva") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Crear reserva")
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = { navController.navigate("admin") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Panel administrador")
        }
    }
}