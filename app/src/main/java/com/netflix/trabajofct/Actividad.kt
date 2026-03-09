package com.netflix.trabajofct

data class Actividad(
    val hora: String,
    val sala: String,
    val colorSala: Int,
    val nombre: String,
    val dia: String, // Lunes, Martes, etc.
    var favorito: Boolean = false
)
