package com.example.playreserve

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

/**
 * VIEWMODEL: EL CEREBRO DE LA PANTALLA
 * Para los estudiantes: El ViewModel se encarga de GUARDAR los datos y DECIDIR
 * qué hacer con ellos. Así, si la pantalla se recrea (ej. rotación), los datos NO se pierden.
 */
class LoginViewModel : ViewModel() {

    // ESTADO: Usamos 'mutableStateOf' para que Compose sepa cuándo redibujar la pantalla.
    // 'private set' significa: "Cualquiera puede LEER esto, pero solo YO (el ViewModel) puedo cambiarlo".
    var correo by mutableStateOf("")
        private set

    var password by mutableStateOf("")
        private set

    // FUNCIONES DE EVENTO: La UI llama a estas funciones cuando el usuario escribe.
    fun alCambiarCorreo(nuevoCorreo: String) {
        correo = nuevoCorreo
    }

    fun alCambiarPassword(nuevaPassword: String) {
        password = nuevaPassword
    }

    /**
     * Lógica de inicio de sesión simple.
     * En el futuro, aquí se llamaría a una Base de Datos o a un Servidor.
     */
    fun intentarLogin(): Boolean {
        // Ejemplo didáctico: El login es válido si los campos no están vacíos.
        return correo.isNotBlank() && password.length >= 4
    }
}
