package com.netflix.trabajofct

import android.content.Context
import android.media.MediaPlayer
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class ChatActivity : AppCompatActivity() {

    private lateinit var rvMessages: RecyclerView
    private lateinit var etMessage: EditText
    private lateinit var btnSend: ImageView
    private lateinit var adapter: ChatAdapter
    private val messages = mutableListOf<ChatMessage>()

    private val sharedPrefsKey = "chat_messages"
    private val gson = Gson()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chat)

        val userName = intent.getStringExtra("USER_NAME")
        val userPhoto = intent.getStringExtra("USER_PHOTO")

        val ivChatPhoto = findViewById<ImageView>(R.id.ivChatPhoto)
        val tvChatName = findViewById<TextView>(R.id.tvChatName)
        rvMessages = findViewById(R.id.rvMessages)
        etMessage = findViewById(R.id.etMessage)
        btnSend = findViewById(R.id.btnSend)

        // Nombre y foto del usuario
        tvChatName.text = userName ?: "Chat"
        Glide.with(this)
            .load(userPhoto)
            .circleCrop()
            .into(ivChatPhoto)

        // Iconos
        findViewById<ImageView>(R.id.ivCall).setOnClickListener {
            Toast.makeText(this, "Llamada", Toast.LENGTH_SHORT).show()
        }
        findViewById<ImageView>(R.id.ivVideo).setOnClickListener {
            Toast.makeText(this, "Videollamada", Toast.LENGTH_SHORT).show()
        }
        findViewById<ImageView>(R.id.ivMenu).setOnClickListener {
            Toast.makeText(this, "Menú", Toast.LENGTH_SHORT).show()
        }

        // Cargar mensajes guardados
        loadMessages()

        adapter = ChatAdapter(messages)
        rvMessages.layoutManager = LinearLayoutManager(this)
        rvMessages.adapter = adapter

        // Enviar mensaje
        btnSend.setOnClickListener {
            val msgText = etMessage.text.toString().trim()
            if (msgText.isNotEmpty()) {
                val message = ChatMessage(msgText, true)
                messages.add(message)
                adapter.notifyItemInserted(messages.size - 1)
                rvMessages.scrollToPosition(messages.size - 1)
                etMessage.text.clear()

                // Guardar mensajes
                saveMessages()

                // Sonido
                val mediaPlayer = MediaPlayer.create(this, R.raw.sonidomensaje)
                mediaPlayer.start()
                mediaPlayer.setOnCompletionListener { it.release() }
            }
        }
    }

    private fun saveMessages() {
        val prefs = getSharedPreferences("ChatPrefs", Context.MODE_PRIVATE)
        val json = gson.toJson(messages)
        prefs.edit().putString(sharedPrefsKey, json).apply()
    }

    private fun loadMessages() {
        val prefs = getSharedPreferences("ChatPrefs", Context.MODE_PRIVATE)
        val json = prefs.getString(sharedPrefsKey, null)
        if (json != null) {
            val type = object : TypeToken<MutableList<ChatMessage>>() {}.type
            val loadedMessages: MutableList<ChatMessage> = gson.fromJson(json, type)
            messages.addAll(loadedMessages)
        }
    }
}
