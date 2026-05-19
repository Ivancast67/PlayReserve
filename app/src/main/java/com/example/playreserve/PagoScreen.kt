package com.example.playreserve

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

/**
 * PANTALLA DE PAGO
 * Refactorizada para usar Scaffold y asegurar visibilidad de los botones inferiores.
 */
@Composable
fun PagoScreen(
    alFinalizarTodo: () -> Unit,
    miViewModel: PagoViewModel = viewModel()
) {
    Scaffold(
        bottomBar = {
            // El botón de volver se coloca aquí para que el sistema no lo tape
            BottomAppBar(containerColor = MaterialTheme.colorScheme.surface) {
                TextButton(
                    onClick = alFinalizarTodo,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Cancelar y volver al inicio")
                }
            }
        }
    ) { paddingInterior ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingInterior)
                .padding(24.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text("Completar Pago", style = MaterialTheme.typography.headlineMedium)

            Spacer(modifier = Modifier.height(16.dp))

            // Método de pago
            OutlinedTextField(
                value = miViewModel.metodoPago,
                onValueChange = { miViewModel.alCambiarMetodo(it) },
                label = { Text("Método (Efectivo / Tarjeta)") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Monto
            OutlinedTextField(
                value = miViewModel.montoIngresado,
                onValueChange = { miViewModel.alCambiarMonto(it) },
                label = { Text("Monto de la seña (C$)") },
                modifier = Modifier.fillMaxWidth()
            )

            // Mostrar mensaje si hay error o éxito
            if (miViewModel.mensajeResultado.isNotBlank()) {
                Text(
                    text = miViewModel.mensajeResultado,
                    color = if (miViewModel.mensajeResultado.contains("éxito")) 
                        MaterialTheme.colorScheme.primary 
                    else 
                        MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    if (miViewModel.procesarPago()) {
                        alFinalizarTodo()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Confirmar Pago")
            }
        }
    }
}
