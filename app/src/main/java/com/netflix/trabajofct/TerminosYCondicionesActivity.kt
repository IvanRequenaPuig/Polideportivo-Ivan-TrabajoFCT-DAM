package com.netflix.trabajofct

import android.animation.ObjectAnimator
import android.animation.PropertyValuesHolder
import android.animation.ValueAnimator
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.netflix.trabajofct.databinding.ActivityTerminosBinding

class TerminosYCondicionesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTerminosBinding
    private var pulseAnim: ObjectAnimator? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTerminosBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnAceptarContinuar.isEnabled = false

        // Configura la animación pero no la inicies aún
        pulseAnim = ObjectAnimator.ofPropertyValuesHolder(
            binding.btnAceptarContinuar,
            PropertyValuesHolder.ofFloat("scaleX", 1f, 1.1f),
            PropertyValuesHolder.ofFloat("scaleY", 1f, 1.1f)
        ).apply {
            duration = 800
            repeatMode = ValueAnimator.REVERSE
            repeatCount = ValueAnimator.INFINITE
        }

        // Escucha el scroll para habilitar botón y arrancar/parar animación
        binding.scrollView.viewTreeObserver.addOnScrollChangedListener {
            val scrollY = binding.scrollView.scrollY
            val contentHeight = binding.scrollView.getChildAt(0).measuredHeight
            val scrollViewHeight = binding.scrollView.height
            val hasReachedBottom = scrollY + scrollViewHeight >= contentHeight

            if (hasReachedBottom && binding.btnAceptarContinuar.isEnabled.not()) {
                binding.btnAceptarContinuar.isEnabled = true
                pulseAnim?.start()
            }
        }

        binding.btnAceptarContinuar.setOnClickListener {
            // Detén la animación antes de navegar
            pulseAnim?.cancel()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        pulseAnim?.cancel()
    }
}
