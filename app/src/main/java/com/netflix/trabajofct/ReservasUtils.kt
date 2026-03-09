package com.netflix.trabajofct

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

fun guardarReservas(context: Context, reservas: List<Reserva>) {
    val prefs = context.getSharedPreferences("MisReservas", Context.MODE_PRIVATE)
    val editor = prefs.edit()
    val gson = Gson()
    val json = gson.toJson(reservas)
    editor.putString("reservas_guardadas", json)
    editor.apply()
}

fun cargarReservas(context: Context): List<Reserva> {
    val prefs = context.getSharedPreferences("MisReservas", Context.MODE_PRIVATE)
    val json = prefs.getString("reservas_guardadas", null) ?: return emptyList()
    val gson = Gson()
    val type = object : TypeToken<List<Reserva>>() {}.type
    return gson.fromJson(json, type)
}
