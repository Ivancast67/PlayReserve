package com.example.playreserve

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

/**
 * PANTALLA DE CANCHAS
 * Muestra una lista de canchas disponibles.
 */
@Composable
fun CanchasScreen(
    alSeleccionarCancha: (Cancha) -> Unit,
    alVolver: () -> Unit,
    miViewModel: CanchasViewModel = viewModel()
) {
    // Scaffold es una estructura base que ayuda a organizar la pantalla
    Scaffold(
        bottomBar = {
            // Ponemos el botón de volver en una barra inferior para que siempre sea visible
            BottomAppBar(
                containerColor = MaterialTheme.colorScheme.surface,
                contentPadding = PaddingValues(horizontal = 16.dp)
            ) {
                TextButton(
                    onClick = alVolver,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Volver al inicio")
                }
            }
        }
    ) { paddingInterior ->
        // Usamos el paddingInterior que nos da el Scaffold para no chocar con las barras
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingInterior)
                .padding(horizontal = 24.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))
            Text("Canchas Disponibles", style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(miViewModel.listaDeCanchas) { cancha ->
                    CanchaItem(
                        cancha = cancha,
                        alHacerClick = { alSeleccionarCancha(cancha) }
                    )
                }
            }
        }
    }
}

/**
 * COMPONENTE REUTILIZABLE: Tarjeta de Cancha
 */
@Composable
fun CanchaItem(cancha: Cancha, alHacerClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(cancha.nombre, style = MaterialTheme.typography.titleMedium)
            Text("Precio: C$ ${cancha.precioPorHora}/hora")
            
            Spacer(modifier = Modifier.height(8.dp))

            Button(onClick = alHacerClick) {
                Text("Reservar esta cancha")
            }
        }
    }
}
