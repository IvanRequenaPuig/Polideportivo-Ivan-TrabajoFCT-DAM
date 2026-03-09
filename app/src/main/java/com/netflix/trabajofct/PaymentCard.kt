package com.netflix.trabajofct

data class PaymentCard(
    val cardNumber: String,
    val expiryMonth: Int,
    val expiryYear: Int,
    val cvv: String,
    val cardType: String
)
