package com.example.playreserve

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

/**
 * PANTALLA DE RESERVA
 * Permite al usuario elegir cuándo quiere jugar.
 */
@Composable
fun ReservaScreen(
    alConfirmarReserva: () -> Unit,
    miViewModel: ReservaViewModel = viewModel()
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Configura tu Reserva", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(24.dp))

        // Entrada de Fecha
        OutlinedTextField(
            value = miViewModel.fechaSeleccionada,
            onValueChange = { miViewModel.alCambiarFecha(it) },
            label = { Text("Fecha (ej. 10/12/2024)") },
            placeholder = { Text("DD/MM/AAAA") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Entrada de Horario
        OutlinedTextField(
            value = miViewModel.horarioSeleccionado,
            onValueChange = { miViewModel.alCambiarHorario(it) },
            label = { Text("Horario (ej. 18:00 - 19:00)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {
                if (miViewModel.esValidaLaReserva()) {
                    alConfirmarReserva()
                }
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = miViewModel.esValidaLaReserva() // El botón se activa solo si hay datos
        ) {
            Text("Ir a pagar")
        }
    }
}
