package com.netflix.trabajofct

import android.content.Context
import android.content.res.Configuration
import android.os.Build
import java.util.*

object IdiomaUtils {
    fun aplicarIdioma(context: Context): Context {
        val prefs = context.getSharedPreferences("ajustes", Context.MODE_PRIVATE)
        val idiomaSeleccionado = prefs.getString("idioma", "es") ?: "es"
        val locale = Locale(idiomaSeleccionado)
        Locale.setDefault(locale)

        val config = Configuration(context.resources.configuration).apply {
            setLocale(locale)
        }

        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            context.createConfigurationContext(config)
        } else {
            context.resources.updateConfiguration(config, context.resources.displayMetrics)
            context
        }
    }
}
