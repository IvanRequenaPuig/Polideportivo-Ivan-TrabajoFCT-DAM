package com.netflix.trabajofct

data class Usuario(
    val id: String = "",
    val nombre: String = "",
    val apellidos: String = "",  // <-- Añadido
    val profileUrl: String = ""
)
