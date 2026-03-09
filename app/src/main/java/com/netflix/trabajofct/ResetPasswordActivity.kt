package com.netflix.trabajofct

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ResetPasswordActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    // Configura tus credenciales de EmailJS aquí
    private val emailjsServiceId = "service_3ty6yqg"
    private val emailjsTemplateId = "template_ABC123"
    private val emailjsUserId = "user_XYZ789"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reset_password)

        auth = FirebaseAuth.getInstance()

        val emailEditText = findViewById<EditText>(R.id.emailResetEditText)
        val sendButton = findViewById<Button>(R.id.sendResetButton)

        sendButton.setOnClickListener {
            val email = emailEditText.text.toString().trim()
            if (email.isEmpty()) {
                Toast.makeText(this, "Introduce tu correo electrónico", Toast.LENGTH_SHORT).show()
            } else {
                // 1️⃣ Enviar email de reseteo con Firebase
                auth.sendPasswordResetEmail(email)
                    .addOnCompleteListener { task ->
                        if (task.isSuccessful) {
                            Toast.makeText(this, "Correo de restablecimiento enviado", Toast.LENGTH_LONG).show()
                        } else {
                            Toast.makeText(this, "Error Firebase: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                        }
                    }

                // 2️⃣ Enviar notificación mediante EmailJS
                sendEmailJSNotification(email)
            }
        }
    }

    private fun sendEmailJSNotification(toEmail: String) {
        val params = mapOf(
            "to_email" to toEmail,
            "reset_link" to "https://yourapp.com/reset?email=$toEmail"
        )
        val request = EmailRequest(
            service_id = emailjsServiceId,
            template_id = emailjsTemplateId,
            user_id = emailjsUserId,
            template_params = params
        )

        EmailJSApi.service.sendEmail(request)
            .enqueue(object : Callback<EmailResponse> {
                override fun onResponse(call: Call<EmailResponse>, response: Response<EmailResponse>) {
                    if (response.isSuccessful) {
                        Toast.makeText(this@ResetPasswordActivity, "Notificación enviada por EmailJS", Toast.LENGTH_SHORT).show()
                        finish()
                    } else {
                        Toast.makeText(this@ResetPasswordActivity, "Error EmailJS: ${response.errorBody()?.string()}", Toast.LENGTH_LONG).show()
                    }
                }
                override fun onFailure(call: Call<EmailResponse>, t: Throwable) {
                    Toast.makeText(this@ResetPasswordActivity, "Fallo EmailJS: ${t.message}", Toast.LENGTH_SHORT).show()
                }
            })
    }
}