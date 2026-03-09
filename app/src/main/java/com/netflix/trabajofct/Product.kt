package com.netflix.trabajofct

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Product(
    val name: String,
    val price: Double,
    val imageResId: Int
) : Parcelable
