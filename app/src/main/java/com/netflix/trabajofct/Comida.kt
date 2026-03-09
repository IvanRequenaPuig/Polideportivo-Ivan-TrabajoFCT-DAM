package com.netflix.trabajofct

import java.io.Serializable

data class Comida(
    val nombre: String,
    val descripcion: String,
    val ingredientes: String,
    val imagenResId: Int
): Serializable