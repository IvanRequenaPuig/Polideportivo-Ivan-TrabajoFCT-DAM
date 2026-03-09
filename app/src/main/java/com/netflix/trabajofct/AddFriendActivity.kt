package com.netflix.trabajofct

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class AddFriendActivity : AppCompatActivity() {

    private val db = FirebaseFirestore.getInstance()
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: AdaptadorUsuario

    // IDs de amigos ya añadidos
    private val amigosIds = mutableSetOf<String>()
    // Lista completa de usuarios para mostrar (sin amigos)
    private val listaUsuarios = mutableListOf<Usuario>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_friend)

        recyclerView = findViewById(R.id.rvUsuarios)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = AdaptadorUsuario { usuario ->
            val currentUid = FirebaseAuth.getInstance().currentUser?.uid
                ?: return@AdaptadorUsuario

            // Añadir relación en Firestore
            db.collection("users")
                .document(currentUid)
                .collection("friends")
                .document(usuario.id)
                .set(mapOf("timestamp" to System.currentTimeMillis()))
                .addOnSuccessListener {
                    Toast.makeText(
                        this,
                        "${usuario.nombre} añadido como amigo",
                        Toast.LENGTH_SHORT
                    ).show()
                    // Actualizar conjuntos
                    amigosIds.add(usuario.id)
                    listaUsuarios.removeAll { it.id == usuario.id }
                    adapter.submitList(listaUsuarios.toList())
                }
                .addOnFailureListener { e ->
                    Toast.makeText(
                        this,
                        "Error al añadir amigo: ${e.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
        }
        recyclerView.adapter = adapter

        cargarAmigosYEUsuarios()
    }

    private fun cargarAmigosYEUsuarios() {
        val currentUid = FirebaseAuth.getInstance().currentUser?.uid ?: return

        // 1️⃣ Cargar IDs de amigos
        db.collection("users")
            .document(currentUid)
            .collection("friends")
            .get()
            .addOnSuccessListener { snapFriends ->
                amigosIds.clear()
                snapFriends.documents.map { it.id }
                    .toCollection(amigosIds)

                // 2️⃣ Tras cargar amigos, cargar usuarios filtrados
                db.collection("users")
                    .get()
                    .addOnSuccessListener { snapUsers ->
                        listaUsuarios.clear()
                        snapUsers.documents.mapNotNullTo(listaUsuarios) { doc ->
                            val uid = doc.id
                            // Filtrar: no mostrarte a ti ni a tus amigos
                            if (uid == currentUid) return@mapNotNullTo null
                            if (amigosIds.contains(uid)) return@mapNotNullTo null

                            val name   = doc.getString("name") ?: return@mapNotNullTo null
                            val first  = doc.getString("firstSurname") ?: ""
                            val second = doc.getString("secondSurname") ?: ""
                            val url    = doc.getString("profileUrl") ?: ""

                            Usuario(
                                id         = uid,
                                nombre     = name,
                                apellidos  = listOf(first, second)
                                    .filter { it.isNotBlank() }
                                    .joinToString(" "),
                                profileUrl = url
                            )
                        }
                        // Eliminar duplicados por si acaso y actualizar adaptador
                        val distinct = listaUsuarios.distinctBy { it.id }
                        listaUsuarios.clear()
                        listaUsuarios.addAll(distinct)
                        adapter.submitList(listaUsuarios.toList())
                    }
                    .addOnFailureListener { e ->
                        Toast.makeText(
                            this,
                            "Error al cargar usuarios: ${e.message}",
                            Toast.LENGTH_LONG
                        ).show()
                    }
            }
            .addOnFailureListener {
                Toast.makeText(this,
                    "Error al cargar amigos: ${it.message}",
                    Toast.LENGTH_LONG).show()
            }
    }
}
