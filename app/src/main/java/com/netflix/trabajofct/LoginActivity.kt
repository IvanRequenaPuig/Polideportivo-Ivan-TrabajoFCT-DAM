package com.netflix.trabajofct

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class LoginActivity : AppCompatActivity() {
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        auth = FirebaseAuth.getInstance()

        val emailEt = findViewById<EditText>(R.id.emailEditText)
        val passEt  = findViewById<EditText>(R.id.passwordEditText)
        val loginBtn= findViewById<Button>(R.id.loginButton)
        val regBtn  = findViewById<Button>(R.id.registerButton)
        val forgot  = findViewById<TextView>(R.id.forgotPasswordTextView)

        loginBtn.setOnClickListener {
            val email = emailEt.text.toString().trim()
            val pass  = passEt.text.toString().trim()
            if (email.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Introduce email y contraseña", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            auth.signInWithEmailAndPassword(email, pass)
                .addOnCompleteListener(this) { task ->
                    if (task.isSuccessful) {
                        // Guardamos solo las prefs globales de usuario:
                        getSharedPreferences("UsuarioPrefs", MODE_PRIVATE)
                            .edit()
                            .putString("email", email)
                            .putString("nombreUsuario", email.substringBefore("@"))
                            .apply()

                        startActivity(Intent(this, MainActivity::class.java))
                        finish()
                    } else {
                        Toast.makeText(this, "Error: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                    }
                }
        }

        regBtn.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        forgot.setOnClickListener {
            val email = emailEt.text.toString().trim()
            if (email.isEmpty()) {
                Toast.makeText(this, "Introduce tu correo para restablecer", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            auth.sendPasswordResetEmail(email)
                .addOnCompleteListener { t ->
                    val msg = if (t.isSuccessful) "Email de restablecimiento enviado" else "Error: ${t.exception?.message}"
                    Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
                }
        }
    }
}
