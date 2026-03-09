package com.netflix.trabajofct

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.OpenableColumns
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore
import okhttp3.*
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody.Companion.asRequestBody
import org.json.JSONObject
import java.io.*

class AddUserActivity : AppCompatActivity() {
    private val db = FirebaseFirestore.getInstance()

    private lateinit var ivProfile: ImageView
    private var selectedImageUri: Uri? = null
    private val IMAGE_PICK_CODE = 1001

    // Configuración de Cloudinary
    private val cloudName    = "dkljldkso"
    private val uploadPreset = "android_unsigned"
    private val uploadFolder = "user_photos"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_user)

        val etName         = findViewById<EditText>(R.id.etName)
        val etFirstSurname = findViewById<EditText>(R.id.etFirstSurname)
        val etSecondSurname= findViewById<EditText>(R.id.etSecondSurname)
        val etEmail        = findViewById<EditText>(R.id.etEmail)
        val spinnerGender  = findViewById<Spinner>(R.id.spinnerGender)
        val etExperience   = findViewById<EditText>(R.id.etExperience)
        val btnSave        = findViewById<Button>(R.id.btnSaveUser)
        val btnPhoto       = findViewById<Button>(R.id.btnSelectPhoto)
        ivProfile          = findViewById(R.id.ivProfile)

        // Spinner de género
        val generos = listOf("Selecciona género", "Masculino", "Femenino", "Otro")
        val adapterSpinner = ArrayAdapter(this, android.R.layout.simple_spinner_item, generos)
        adapterSpinner.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerGender.adapter = adapterSpinner

        btnPhoto.setOnClickListener {
            val intent = Intent(Intent.ACTION_GET_CONTENT).apply {
                type = "image/*"
                addCategory(Intent.CATEGORY_OPENABLE)
            }
            startActivityForResult(Intent.createChooser(intent, "Selecciona imagen"), IMAGE_PICK_CODE)
        }

        btnSave.setOnClickListener {
            val name          = etName.text.toString().trim()
            val firstSurname  = etFirstSurname.text.toString().trim()
            val secondSurname = etSecondSurname.text.toString().trim()
            val email         = etEmail.text.toString().trim()
            val gender        = spinnerGender.selectedItem.toString()
            val experience    = etExperience.text.toString().trim()

            if (name.isEmpty()
                || firstSurname.isEmpty()
                || secondSurname.isEmpty()
                || email.isEmpty()
                || gender == "Selecciona género"
                || experience.isEmpty()
                || selectedImageUri == null) {
                Toast.makeText(this, "Completa todos los campos y selecciona foto", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Convertir Uri a File temporal
            val file = getFileFromUri(selectedImageUri!!)
            if (file != null) {
                uploadToCloudinary(file) { imageUrl ->
                    // Una vez subida la imagen, guardamos el usuario en Firestore
                    val userMap = mapOf(
                        "name"          to name,
                        "firstSurname"  to firstSurname,
                        "secondSurname" to secondSurname,
                        "email"         to email,
                        "gender"        to gender,
                        "experience"    to experience,
                        "profileUrl"    to imageUrl
                    )
                    db.collection("users")
                        .add(userMap)
                        .addOnSuccessListener {
                            Toast.makeText(this, "Usuario añadido", Toast.LENGTH_SHORT).show()
                            startActivity(Intent(this, MainActivity::class.java))
                            finish()
                        }
                        .addOnFailureListener { e ->
                            Toast.makeText(this, "Error guardando usuario: ${e.message}", Toast.LENGTH_LONG).show()
                        }
                }
            } else {
                Toast.makeText(this, "No se pudo procesar la imagen", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun getFileFromUri(uri: Uri): File? {
        return try {
            val returnCursor = contentResolver.query(uri, null, null, null, null)
            val nameIndex = returnCursor?.getColumnIndex(OpenableColumns.DISPLAY_NAME)
            returnCursor?.moveToFirst()
            val fileName = nameIndex?.let { returnCursor.getString(it) } ?: "temp_image"
            returnCursor?.close()

            val inputStream = contentResolver.openInputStream(uri) ?: return null
            val tempFile = File.createTempFile("upload_", fileName, cacheDir)
            val outputStream = FileOutputStream(tempFile)
            inputStream.copyTo(outputStream)
            inputStream.close()
            outputStream.close()
            tempFile
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    private fun uploadToCloudinary(file: File, onSuccess: (String) -> Unit) {
        val client = OkHttpClient()
        val requestBody = MultipartBody.Builder()
            .setType(MultipartBody.FORM)
            .addFormDataPart(
                "file", file.name,
                file.asRequestBody("image/*".toMediaTypeOrNull())
            )
            .addFormDataPart("upload_preset", uploadPreset)
            .addFormDataPart("folder", uploadFolder)
            .build()

        val request = Request.Builder()
            .url("https://api.cloudinary.com/v1_1/$cloudName/image/upload")
            .post(requestBody)
            .build()

        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                runOnUiThread {
                    Toast.makeText(applicationContext, "Error al subir imagen", Toast.LENGTH_SHORT).show()
                }
            }
            override fun onResponse(call: Call, response: Response) {
                val body = response.body?.string()
                if (!response.isSuccessful || body == null) {
                    runOnUiThread {
                        Toast.makeText(applicationContext, "Respuesta inválida", Toast.LENGTH_SHORT).show()
                    }
                    return
                }
                val imageUrl = JSONObject(body).getString("secure_url")
                runOnUiThread { onSuccess(imageUrl) }
            }
        })
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == IMAGE_PICK_CODE && resultCode == Activity.RESULT_OK && data?.data != null) {
            selectedImageUri = data.data
            ivProfile.setImageURI(selectedImageUri)
        }
    }
}
