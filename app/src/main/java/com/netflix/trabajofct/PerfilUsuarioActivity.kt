package com.netflix.trabajofct

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.netflix.trabajofct.databinding.ActivityPerfilUsuarioBinding
import java.io.File
import java.io.FileOutputStream

class PerfilUsuarioActivity : AppCompatActivity() {
    private lateinit var binding: ActivityPerfilUsuarioBinding
    private lateinit var email: String

    private val pickImage = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            try {
                val inputStream = contentResolver.openInputStream(it)
                val bitmap = BitmapFactory.decodeStream(inputStream)
                inputStream?.close()
                binding.ivPerfil.setImageBitmap(bitmap)
                saveProfileImage(bitmap)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPerfilUsuarioBinding.inflate(layoutInflater)
        setContentView(binding.root)

        email = getSharedPreferences("UsuarioPrefs", MODE_PRIVATE)
            .getString("email", "")!!

        val prefs = getSharedPreferences("Perfil_$email", MODE_PRIVATE)
        binding.etNombreUsuario.setText(prefs.getString("nombre", ""))
        binding.etApodo.setText(prefs.getString("apodo", ""))
        binding.etExperiencia.setText(prefs.getString("experiencia", "")) // ✅ CARGAR experiencia

        // Cargar imagen desde almacenamiento interno
        loadProfileImage()

        binding.ivPerfil.setOnClickListener {
            pickImage.launch("image/*")
        }

        binding.btnGuardar.setOnClickListener {
            prefs.edit()
                .putString("nombre", binding.etNombreUsuario.text.toString())
                .putString("apodo", binding.etApodo.text.toString())
                .putString("experiencia", binding.etExperiencia.text.toString()) // ✅ GUARDAR experiencia
                .apply()
            finish()
        }
    }

    private fun saveProfileImage(bitmap: Bitmap) {
        try {
            val fileName = "perfil_${email}.jpg"
            val file = File(filesDir, fileName)
            val outputStream = FileOutputStream(file)
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, outputStream)
            outputStream.flush()
            outputStream.close()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun loadProfileImage() {
        try {
            val fileName = "perfil_${email}.jpg"
            val file = File(filesDir, fileName)
            if (file.exists()) {
                val bitmap = BitmapFactory.decodeFile(file.absolutePath)
                binding.ivPerfil.setImageBitmap(bitmap)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
