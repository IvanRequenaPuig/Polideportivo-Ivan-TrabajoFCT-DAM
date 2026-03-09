package com.netflix.trabajofct

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddCardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_card)

        val etCardNumber = findViewById<EditText>(R.id.etCardNumber)
        val etDni = findViewById<EditText>(R.id.etDni)
        val btnSave = findViewById<Button>(R.id.btnSave)

        btnSave.setOnClickListener {
            val cardNumber = etCardNumber.text.toString().trim()
            val dni = etDni.text.toString().trim()

            if (cardNumber.isNotEmpty() && dni.isNotEmpty()) {
                // Guardar la tarjeta (simulado)
                Toast.makeText(this, "Tarjeta añadida", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show()
            }
        }
    }
}