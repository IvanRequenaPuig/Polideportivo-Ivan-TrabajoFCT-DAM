package com.netflix.trabajofct

/**
 * Modelo de tarjeta bancaria, se agrupa en una sola clase.
 */
data class BankCard(
    val number: String,
    val balance: Double,
    val dni: String,
    val license: String
)
