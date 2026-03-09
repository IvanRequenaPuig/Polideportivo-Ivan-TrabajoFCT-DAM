package com.netflix.trabajofct

import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.view.animation.Animation
import android.view.animation.Transformation
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ActividadSoporte : AppCompatActivity() {

    data class FAQ(val question: String, val answer: String)

    private val faqs = listOf(
        FAQ(
            "¿Cuál es la política de cancelación?",
            "Puedes cancelar tu reserva hasta 24 horas antes de la hora reservada sin ningún cargo. Las cancelaciones con menos de 24 horas de antelación no generarán reembolso."
        ),
        FAQ(
            "¿Qué debo llevar para usar las instalaciones?",
            "Debes traer tu propio equipamiento deportivo (raquetas, pelotas, etc.) y ropa adecuada para la práctica deportiva. Disponemos de vestuarios con duchas y taquillas."
        ),
        FAQ(
            "¿Hay clases o entrenadores disponibles?",
            "Sí, ofrecemos clases individuales y grupales con entrenadores certificados. Puedes consultar la disponibilidad y precios en recepción o reservar a través de nuestra aplicación."
        ),
        FAQ(
            "¿Cómo puedo modificar una reserva?",
            "Las reservas no pueden modificarse directamente. Debes cancelar la reserva existente (sujeto a política de cancelación) y crear una nueva reserva."
        ),
        FAQ(
            "¿Existe algún descuento para reservas recurrentes?",
            "Sí, ofrecemos bonos de 10 sesiones con un 15% de descuento y abonos mensuales para usuarios frecuentes. Consulta con nuestro personal para más información."
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_actividad_soporte)

        // Chat WebView
        val webView: WebView = findViewById(R.id.voiceflowWebView)
        webView.settings.javaScriptEnabled = true
        webView.settings.domStorageEnabled = true
        webView.webViewClient = WebViewClient()
        webView.loadUrl("file:///android_asset/chatbot.html")

        // Preguntas frecuentes
        val faqsContainer: LinearLayout = findViewById(R.id.faqsContainer)

        for (faq in faqs) {
            val answerView = TextView(this).apply {
                text = faq.answer
                textSize = 14f
                visibility = View.GONE
                setPadding(32, 8, 16, 16)
                setTextColor(resources.getColor(android.R.color.darker_gray))
            }

            val questionView = TextView(this).apply {
                text = faq.question
                textSize = 16f
                setPadding(16, 16, 16, 8)
                setTextColor(resources.getColor(android.R.color.black))
                setOnClickListener {
                    if (answerView.visibility == View.GONE) {
                        expandView(answerView)
                    } else {
                        collapseView(answerView)
                    }
                }
            }

            faqsContainer.addView(questionView)
            faqsContainer.addView(answerView)
        }

        // Formulario
        val nombreInput = findViewById<EditText>(R.id.editTextNombre)
        val emailInput = findViewById<EditText>(R.id.editTextEmail)
        val mensajeInput = findViewById<EditText>(R.id.editTextMensaje)
        val botonEnviar = findViewById<Button>(R.id.botonEnviar)

        botonEnviar.setOnClickListener {
            val nombre = nombreInput.text.toString()
            val email = emailInput.text.toString()
            val mensaje = mensajeInput.text.toString()

            if (nombre.isBlank() || email.isBlank() || mensaje.isBlank()) {
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show()
            } else {
                // Aquí podrías integrar con Firebase o enviar por API si se desea
                Toast.makeText(this, "Mensaje enviado correctamente", Toast.LENGTH_SHORT).show()
                nombreInput.text.clear()
                emailInput.text.clear()
                mensajeInput.text.clear()
            }
        }
    }

    private fun expandView(v: View) {
        v.measure(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
        val targetHeight = v.measuredHeight
        v.layoutParams.height = 0
        v.visibility = View.VISIBLE
        val animation = object : Animation() {
            override fun applyTransformation(interpolatedTime: Float, t: Transformation) {
                v.layoutParams.height =
                    if (interpolatedTime == 1f) ViewGroup.LayoutParams.WRAP_CONTENT
                    else (targetHeight * interpolatedTime).toInt()
                v.requestLayout()
            }

            override fun willChangeBounds(): Boolean = true
        }
        animation.duration = (targetHeight / v.context.resources.displayMetrics.density).toLong()
        v.startAnimation(animation)
    }

    private fun collapseView(v: View) {
        val initialHeight = v.measuredHeight
        val animation = object : Animation() {
            override fun applyTransformation(interpolatedTime: Float, t: Transformation) {
                if (interpolatedTime == 1f) {
                    v.visibility = View.GONE
                } else {
                    v.layoutParams.height = initialHeight - (initialHeight * interpolatedTime).toInt()
                    v.requestLayout()
                }
            }

            override fun willChangeBounds(): Boolean = true
        }
        animation.duration = (initialHeight / v.context.resources.displayMetrics.density).toLong()
        v.startAnimation(animation)
    }
}
