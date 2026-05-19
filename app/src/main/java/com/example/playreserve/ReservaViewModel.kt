package com.example.playreserve

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

/**
 * VIEWMODEL PARA GESTIONAR UNA RESERVA
 */
class ReservaViewModel : ViewModel() {

    var fechaSeleccionada by mutableStateOf("")
        private set

    var horarioSeleccionado by mutableStateOf("")
        private set

    fun alCambiarFecha(nuevaFecha: String) {
        fechaSeleccionada = nuevaFecha
    }

    fun alCambiarHorario(nuevoHorario: String) {
        horarioSeleccionado = nuevoHorario
    }

    fun esValidaLaReserva(): Boolean {
        // Didáctico: La reserva es válida si ambos campos tienen texto
        return fechaSeleccionada.isNotBlank() && horarioSeleccionado.isNotBlank()
    }
}
