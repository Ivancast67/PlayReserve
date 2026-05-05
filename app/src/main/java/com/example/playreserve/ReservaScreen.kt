package com.example.playreserve



import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun ReservaScreen(navController: NavController) {
    var fecha by remember { mutableStateOf("") }
    var horario by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Crear reserva", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        Text("Cancha seleccionada: Fútbol 5")
        Text("Precio: C$ 1,200 por hora")

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = fecha,
            onValueChange = { fecha = it },
            label = { Text("Fecha de reserva") },
            placeholder = { Text("Ej: 05/05/2026") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = horario,
            onValueChange = { horario = it },
            label = { Text("Horario") },
            placeholder = { Text("Ej: 6:00 PM - 7:00 PM") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { navController.navigate("pago") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Confirmar reserva")
        }
    }
}