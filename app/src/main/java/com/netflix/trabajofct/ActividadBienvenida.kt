package com.netflix.trabajofct

import android.content.Intent
import android.os.Bundle
import android.view.MotionEvent
import androidx.appcompat.app.AppCompatActivity
import com.netflix.trabajofct.databinding.ActivityBienvenidaBinding

class ActividadBienvenida : AppCompatActivity() {
    private lateinit var binding: ActivityBienvenidaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBienvenidaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Animación al tocar el botón (agrandar y volver)
        binding.btnComencemos.setOnTouchListener { v, event ->
            when (event.action) {
                MotionEvent.ACTION_DOWN -> {
                    v.animate().scaleX(1.1f).scaleY(1.1f).setDuration(200).start()
                }
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                    v.animate().scaleX(1f).scaleY(1f).setDuration(200).start()
                    if (event.action == MotionEvent.ACTION_UP) {
                        binding.btnComencemos.performClick()
                    }
                }
            }
            true
        }

        binding.btnComencemos.setOnClickListener {
            startActivity(Intent(this, TerminosYCondicionesActivity::class.java))
            finish()
        }
    }
}
