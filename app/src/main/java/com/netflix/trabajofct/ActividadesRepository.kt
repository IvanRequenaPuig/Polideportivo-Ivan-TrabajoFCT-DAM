package com.netflix.trabajofct

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object ActividadesRepository {
    private const val KEY_FAVORITOS = "favoritos"
    private lateinit var prefs: SharedPreferences
    private val gson = Gson()
    private val listaFavoritas = mutableListOf<Actividad>()

    /** Llama esto en cada fragmento antes de usar el repo, pasando context */
    fun init(context: Context) {
        // Obtén el email del usuario actual
        val email = context
            .getSharedPreferences("UsuarioPrefs", Context.MODE_PRIVATE)
            .getString("email", "") ?: ""

        // Prefs específicas para este usuario
        prefs = context.getSharedPreferences("Favoritos_$email", Context.MODE_PRIVATE)
        // Carga JSON
        prefs.getString(KEY_FAVORITOS, null)?.let { json ->
            val type = object : TypeToken<List<Actividad>>() {}.type
            val saved: List<Actividad> = gson.fromJson(json, type)
            listaFavoritas.clear()
            listaFavoritas.addAll(saved)
        }
    }

    private fun save() {
        val json = gson.toJson(listaFavoritas)
        prefs.edit().putString(KEY_FAVORITOS, json).apply()
    }

    fun agregar(actividad: Actividad) {
        if (!listaFavoritas.contains(actividad)) {
            listaFavoritas.add(actividad)
            save()
        }
    }

    fun eliminar(actividad: Actividad) {
        if (listaFavoritas.remove(actividad)) {
            save()
        }
    }

    fun obtener(): List<Actividad> = listaFavoritas.toList()

    fun limpiarHistoricas() {
        listaFavoritas.clear()
        save()
    }
}
