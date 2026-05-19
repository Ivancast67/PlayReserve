package com.example.playreserve

import androidx.lifecycle.ViewModel

/**
 * VIEWMODEL PARA LA LISTA DE CANCHAS
 * Para los estudiantes: Este ViewModel provee la información que la pantalla
 * de "Canchas" necesita mostrar. Centraliza la "fuente de verdad".
 */
class CanchasViewModel : ViewModel() {

    // Lista de canchas (Simulamos una base de datos)
    val listaDeCanchas = listOf(
        Cancha(id = 1, nombre = "Cancha Fútbol 5 - 'La Bombonera'", precioPorHora = 1200.0),
        Cancha(id = 2, nombre = "Cancha Fútbol 7 - 'Camp Nou'", precioPorHora = 1800.0),
        Cancha(id = 3, nombre = "Cancha Básquetbol - 'Madison Square'", precioPorHora = 900.0)
    )
    
    // Aquí podríamos tener funciones para filtrar canchas por precio o disponibilidad
}
