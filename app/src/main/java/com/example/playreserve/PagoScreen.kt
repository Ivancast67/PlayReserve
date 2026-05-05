package com.example.playreserve

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun PagoScreen(navController: NavController) {
    var metodoPago by remember { mutableStateOf("") }
    var monto by remember { mutableStateOf("") }
    var referencia by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Registrar pago de seña", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Resumen de reserva")
                Text("Cancha: Fútbol 5")
                Text("Fecha: 05/05/2026")
                Text("Horario: 6:00 PM - 7:00 PM")
                Text("Precio total: C$ 1,200")
                Text("Seña requerida: C$ 300")
                Text("Estado: Pendiente de pago")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = metodoPago,
            onValueChange = { metodoPago = it },
            label = { Text("Método de pago") },
            placeholder = { Text("Efectivo / Transferencia") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = monto,
            onValueChange = { monto = it },
            label = { Text("Monto entregado") },
            placeholder = { Text("Ej: 300") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = referencia,
            onValueChange = { referencia = it },
            label = { Text("Referencia del pago") },
            placeholder = { Text("Ej: BAC-20391") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                val montoNumero = monto.toIntOrNull()

                mensaje = when {
                    metodoPago.isBlank() -> "Seleccione un método de pago"
                    montoNumero == null -> "Ingrese un monto válido"
                    montoNumero < 300 -> "La seña mínima es de C$ 300"
                    else -> "Pago registrado correctamente. Reserva confirmada."
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Registrar pago")
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (mensaje.isNotBlank()) {
            Text(mensaje)
        }

        TextButton(onClick = { navController.navigate("home") }) {
            Text("Volver al inicio")
        }
    }
}