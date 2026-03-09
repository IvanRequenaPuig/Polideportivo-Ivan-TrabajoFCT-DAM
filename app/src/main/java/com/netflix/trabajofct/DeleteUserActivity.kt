package com.netflix.trabajofct

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class DeleteUserActivity : AppCompatActivity() {

    private val db = FirebaseFirestore.getInstance()
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: AdaptadorUsuario
    private val listaUsuarios = mutableListOf<Usuario>()
    private val listaAmigos   = mutableSetOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_delete_user)

        recyclerView = findViewById(R.id.rvUsuariosEliminar)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = AdaptadorUsuario { usuario ->
            // Al eliminar un usuario "no-amigo", borramos de Firestore
            db.collection("users").document(usuario.id)
                .delete()
                .addOnSuccessListener {
                    Toast.makeText(this, "${usuario.nombre} eliminado", Toast.LENGTH_SHORT).show()
                    cargarUsuarios()  // recarga la lista excluyendo amigos
                }
                .addOnFailureListener {
                    Toast.makeText(this, "Error al eliminar usuario", Toast.LENGTH_SHORT).show()
                }
        }
        recyclerView.adapter = adapter

        // Primero cargamos tu lista de amigos
        val currentUid = FirebaseAuth.getInstance().currentUser?.uid ?: ""
        db.collection("users").document(currentUid)
            .collection("friends")
            .get()
            .addOnSuccessListener { snap ->
                listaAmigos.clear()
                snap.documents.map { it.id }.toCollection(listaAmigos)
                // Después de tener amigos, cargamos todos los usuarios
                cargarUsuarios()
            }
            .addOnFailureListener {
                Toast.makeText(this, "Error al cargar amigos", Toast.LENGTH_SHORT).show()
                // Aun así cargamos usuarios para eliminación total
                cargarUsuarios()
            }
    }

    private fun cargarUsuarios() {
        db.collection("users")
            .get()
            .addOnSuccessListener { result ->
                listaUsuarios.clear()
                result.documents.mapNotNullTo(listaUsuarios) { doc ->
                    val uid  = doc.id
                    // Filtrar: NO muestres si es tu mismo usuario o ya es amigo
                    if (uid == FirebaseAuth.getInstance().currentUser?.uid) return@mapNotNullTo null
                    if (listaAmigos.contains(uid)) return@mapNotNullTo null

                    val name    = doc.getString("name") ?: return@mapNotNullTo null
                    val first   = doc.getString("firstSurname") ?: ""
                    val second  = doc.getString("secondSurname") ?: ""
                    val profile = doc.getString("profileUrl") ?: ""
                    Usuario(
                        id         = uid,
                        nombre     = name,
                        apellidos  = listOf(first, second)
                            .filter { it.isNotBlank() }.joinToString(" "),
                        profileUrl = profile
                    )
                }
                adapter.submitList(listaUsuarios.toList())
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Error al cargar usuarios: ${e.message}", Toast.LENGTH_LONG).show()
            }
    }
}
