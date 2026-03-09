package com.netflix.trabajofct

import android.animation.ValueAnimator
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AdminLoginActivity : AppCompatActivity() {
    private val adminUser = "admin"
    private val adminPass = "1234"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_login)

        // Hacer que la TextView de animación ajuste su padding a barras de sistema
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.admin_login_root)) { v, insets ->
            val sys = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(sys.left, sys.top, sys.right, sys.bottom)
            insets
        }

        // Configurar animación de texto tipo "stroke → fill"
        val tvAnim = findViewById<TextView>(R.id.tvAnim)
        // Activar dibujado por trazo
        tvAnim.paint.style = Paint.Style.STROKE
        tvAnim.paint.strokeWidth = 5f
        tvAnim.setTextColor(Color.TRANSPARENT)

        ValueAnimator.ofFloat(0f, 1f).apply {
            duration = 3000L
            repeatMode = ValueAnimator.REVERSE
            repeatCount = ValueAnimator.INFINITE
            addUpdateListener { anim ->
                val t = anim.animatedValue as Float
                // Stroke width interpola de 5 → 0
                tvAnim.paint.strokeWidth = 5 * (1 - t)
                // Cuando t < .5 usar STROKE, al resto usar FILL
                tvAnim.paint.style = if (t < 0.5f) Paint.Style.STROKE else Paint.Style.FILL
                // Color de relleno interpola de transparente a azul claro
                val alpha = (255 * t).toInt()
                tvAnim.setTextColor(Color.argb(alpha, 72, 138, 204))
                tvAnim.invalidate()
            }
            start()
        }

        // Login administrador
        val etUser = findViewById<EditText>(R.id.etAdminUser)
        val etPass = findViewById<EditText>(R.id.etAdminPass)
        val btnLogin = findViewById<Button>(R.id.btnLoginAdmin)

        btnLogin.setOnClickListener {
            val u = etUser.text.toString().trim()
            val p = etPass.text.toString().trim()
            if (u == adminUser && p == adminPass) {
                Intent(this, AddUserActivity::class.java).also {
                    startActivity(it)
                    finish()
                }
            } else {
                Toast.makeText(this, "Credenciales inválidas", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
