package com.example.playreserve

/**
 * CLASE DE DATOS (Data Class)
 * Para los estudiantes: Esta clase es como una "ficha" que contiene la información
 * básica de un objeto de la vida real. No contiene lógica, solo datos.
 */
data class Cancha(
    val id: Int,
    val nombre: String,
    val precioPorHora: Double,
    val estaDisponible: Boolean = true
)
