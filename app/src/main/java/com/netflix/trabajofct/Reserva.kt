package com.netflix.trabajofct

data class Reserva(
    val id: String = "",
    val userId: String = "",
    val pistaId: String = "",
    val fecha: String = "",
    val hora: String = "",
    val totalPagado: Double = 0.0,
    val tipoPista: String = "" // ← Nuevo campo para mostrar imagen
)
