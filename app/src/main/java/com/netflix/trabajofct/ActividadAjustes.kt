package com.netflix.trabajofct

import android.content.Context
import android.content.SharedPreferences
import android.content.pm.ActivityInfo
import android.os.Bundle
import android.view.MenuItem
import android.widget.AdapterView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.netflix.trabajofct.databinding.ActivityAjustesBinding

class ActividadAjustes : AppCompatActivity() {
    private lateinit var binding: ActivityAjustesBinding
    private lateinit var prefs: SharedPreferences

    override fun attachBaseContext(newBase: Context) {
        super.attachBaseContext(IdiomaUtils.aplicarIdioma(newBase))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        StringsManager.init(this) // Inicializamos el gestor de strings
        binding = ActivityAjustesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = StringsManager.get("ajustes_titulo")
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        prefs = getSharedPreferences("ajustes", Context.MODE_PRIVATE)

        val idiomas = listOf("es", "ca", "en", "fr", "de", "zh")
        val idiomaActual = prefs.getString("idioma", "es") ?: "es"
        binding.spinnerIdioma.setSelection(idiomas.indexOf(idiomaActual))
        binding.spinnerIdioma.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: android.view.View?, position: Int, id: Long) {
                val nuevo = idiomas[position]
                if (nuevo != idiomaActual) {
                    prefs.edit().putString("idioma", nuevo).apply()
                    recreate() // Recarga la actividad para aplicar idioma
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        binding.switchModoOscuro.text = StringsManager.get("modo_oscuro")
        binding.switchModoOscuro.isChecked = prefs.getBoolean("modo_oscuro", false)
        binding.switchModoOscuro.setOnCheckedChangeListener { _, checked ->
            prefs.edit().putBoolean("modo_oscuro", checked).apply()
            AppCompatDelegate.setDefaultNightMode(
                if (checked) AppCompatDelegate.MODE_NIGHT_YES
                else AppCompatDelegate.MODE_NIGHT_NO
            )
        }

        binding.switchRotacion.text = StringsManager.get("rotacion")
        binding.switchRotacion.isChecked = prefs.getBoolean("rotacion", true)
        binding.switchRotacion.setOnCheckedChangeListener { _, checked ->
            prefs.edit().putBoolean("rotacion", checked).apply()
            requestedOrientation = if (checked)
                ActivityInfo.SCREEN_ORIENTATION_FULL_SENSOR
            else
                ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
        }

        binding.switchVibracion.text = StringsManager.get("vibracion")
        binding.switchVibracion.isChecked = prefs.getBoolean("vibracion", true)
        binding.switchVibracion.setOnCheckedChangeListener { _, checked ->
            prefs.edit().putBoolean("vibracion", checked).apply()
        }

        binding.switchNotificaciones.text = StringsManager.get("notificaciones")
        binding.switchNotificaciones.isChecked = prefs.getBoolean("notificaciones", true)
        binding.switchNotificaciones.setOnCheckedChangeListener { _, checked ->
            prefs.edit().putBoolean("notificaciones", checked).apply()
        }

        binding.switchBarraEstado.text = StringsManager.get("barra_estado")
        binding.switchBarraEstado.isChecked = prefs.getBoolean("barra_estado", true)
        binding.switchBarraEstado.setOnCheckedChangeListener { _, checked ->
            prefs.edit().putBoolean("barra_estado", checked).apply()
        }

        binding.switchModoSilencioso.text = StringsManager.get("modo_silencioso")
        binding.switchModoSilencioso.isChecked = prefs.getBoolean("modo_silencioso", false)
        binding.switchModoSilencioso.setOnCheckedChangeListener { _, checked ->
            prefs.edit().putBoolean("modo_silencioso", checked).apply()
        }

        binding.switchRestablecer.text = StringsManager.get("restablecer")
        binding.switchRestablecer.setOnClickListener {
            prefs.edit()
                .putBoolean("modo_oscuro", false)
                .putBoolean("rotacion", true)
                .putBoolean("vibracion", true)
                .putBoolean("notificaciones", true)
                .putBoolean("barra_estado", true)
                .putBoolean("modo_silencioso", false)
                .putString("idioma", "es")
                .apply()

            binding.switchModoOscuro.isChecked = false
            binding.switchRotacion.isChecked = true
            binding.switchVibracion.isChecked = true
            binding.switchNotificaciones.isChecked = true
            binding.switchBarraEstado.isChecked = true
            binding.switchModoSilencioso.isChecked = false
            binding.spinnerIdioma.setSelection(0)

            recreate()
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return if (item.itemId == android.R.id.home) {
            finish()
            true
        } else super.onOptionsItemSelected(item)
    }
}
