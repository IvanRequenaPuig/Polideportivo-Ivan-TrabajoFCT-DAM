package com.netflix.trabajofct

import android.content.Context
import android.content.SharedPreferences

object StringsManager {
    private lateinit var prefs: SharedPreferences

    fun init(context: Context) {
        prefs = context.getSharedPreferences("ajustes", Context.MODE_PRIVATE)
    }

    fun getIdioma(): String {
        return prefs.getString("idioma", "es") ?: "es"
    }

    fun get(key: String): String {
        val idioma = getIdioma()
        return strings[idioma]?.get(key) ?: strings["es"]?.get(key) ?: key
    }

    private val strings: Map<String, Map<String, String>> = mapOf(
        "es" to mapOf(
            "ajustes_titulo" to "Ajustes",
            "modo_oscuro" to "Modo oscuro",
            "rotacion" to "Rotación de pantalla",
            "vibracion" to "Vibración",
            "notificaciones" to "Notificaciones",
            "barra_estado" to "Barra de estado",
            "modo_silencioso" to "Modo silencioso",
            "idioma" to "Idioma",
            "restablecer" to "Restablecer ajustes"
        ),
        "en" to mapOf(
            "ajustes_titulo" to "Settings",
            "modo_oscuro" to "Dark mode",
            "rotacion" to "Screen rotation",
            "vibracion" to "Vibration",
            "notificaciones" to "Notifications",
            "barra_estado" to "Status bar",
            "modo_silencioso" to "Silent mode",
            "idioma" to "Language",
            "restablecer" to "Reset settings"
        ),
        "fr" to mapOf(
            "ajustes_titulo" to "Paramètres",
            "modo_oscuro" to "Mode sombre",
            "rotacion" to "Rotation écran",
            "vibracion" to "Vibration",
            "notificaciones" to "Notifications",
            "barra_estado" to "Barre d'état",
            "modo_silencioso" to "Mode silencieux",
            "idioma" to "Langue",
            "restablecer" to "Réinitialiser"
        ),
        "de" to mapOf(
            "ajustes_titulo" to "Einstellungen",
            "modo_oscuro" to "Dunkelmodus",
            "rotacion" to "Bildschirmrotation",
            "vibracion" to "Vibration",
            "notificaciones" to "Benachrichtigungen",
            "barra_estado" to "Statusleiste",
            "modo_silencioso" to "Lautlosmodus",
            "idioma" to "Sprache",
            "restablecer" to "Zurücksetzen"
        ),
        "zh" to mapOf(
            "ajustes_titulo" to "设置",
            "modo_oscuro" to "深色模式",
            "rotacion" to "屏幕旋转",
            "vibracion" to "震动",
            "notificaciones" to "通知",
            "barra_estado" to "状态栏",
            "modo_silencioso" to "静音模式",
            "idioma" to "语言",
            "restablecer" to "重置"
        ),
        "ca" to mapOf(
            "ajustes_titulo" to "Ajustos",
            "modo_oscuro" to "Mode fosc",
            "rotacion" to "Rotació de pantalla",
            "vibracion" to "Vibració",
            "notificaciones" to "Notificacions",
            "barra_estado" to "Barra d'estat",
            "modo_silencioso" to "Mode silenciós",
            "idioma" to "Idioma",
            "restablecer" to "Restablir"
        )
    )
}
