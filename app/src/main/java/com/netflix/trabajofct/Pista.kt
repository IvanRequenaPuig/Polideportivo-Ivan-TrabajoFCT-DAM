package com.netflix.trabajofct

import java.io.Serializable

data class Pista(
    val id: String,
    val nombre: String,
    val tipo: String,
    val precio: Double,
    val disponible: Boolean,
    val imagenResId: Int // referencia local a drawable
) : Serializable