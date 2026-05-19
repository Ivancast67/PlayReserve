package com.example.playreserve

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * PANTALLA DE ADMINISTRADOR
 * Ajustada con Scaffold para evitar que el botón inferior sea tapado por el sistema.
 */
@Composable
fun AdminScreen(
    onBackClick: () -> Unit
) {
    Scaffold(
        bottomBar = {
            BottomAppBar(containerColor = MaterialTheme.colorScheme.surface) {
                TextButton(
                    onClick = onBackClick,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Cerrar Panel y Volver")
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
            Text("Panel administrador", style = MaterialTheme.typography.headlineMedium)

            Spacer(modifier = Modifier.height(16.dp))

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Reservas pendientes: 3")
                    Text("Ingresos del día: C$ 2,700")
                    Text("Ocupación de canchas: 65%")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Gestionar canchas")
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = { },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Ver reporte diario")
            }
        }
    }
}
