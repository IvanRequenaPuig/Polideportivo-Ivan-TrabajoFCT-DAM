package com.netflix.trabajofct

fun obtenerImagenPista(tipoOriginal: String): Int {
    val tipo = tipoOriginal.lowercase()
        .replace("á", "a")
        .replace("é", "e")
        .replace("í", "i")
        .replace("ó", "o")
        .replace("ú", "u")
        .replace(" ", "")
        .trim()

    return when {
        tipo.contains("padel")             -> R.drawable.padel
        tipo.contains("tenis")             -> R.drawable.tenis
        tipo.contains("futbolsala")        -> R.drawable.futbolsala
        tipo.contains("cesped") || tipo.contains("futbol") -> R.drawable.cesped
        tipo.contains("beisbol")           -> R.drawable.beisbol
        tipo.contains("natacion")          -> R.drawable.piscina
        tipo.contains("patinaje")          -> R.drawable.patinaje
        tipo.contains("baloncesto")        -> R.drawable.baloncesto
        else                               -> R.drawable.iconodeporte
    }
}
