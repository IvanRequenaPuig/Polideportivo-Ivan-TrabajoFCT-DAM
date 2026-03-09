package com.netflix.trabajofct

data class Notificacion(
    val titulo: String,
    val mensaje: String,
    var leido: Boolean = false
)
