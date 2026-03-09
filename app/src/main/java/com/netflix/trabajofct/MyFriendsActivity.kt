package com.netflix.trabajofct

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class MyFriendsActivity : AppCompatActivity() {

    private val db = FirebaseFirestore.getInstance()
    private lateinit var adapter: FriendAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_friends)

        val rv = findViewById<RecyclerView>(R.id.rvFriends).apply {
            layoutManager = LinearLayoutManager(this@MyFriendsActivity)
        }

        adapter = FriendAdapter(
            onChat = { usuario ->
                // Abre chat
                val intent = Intent(this, ChatActivity::class.java).apply {
                    putExtra("USER_ID", usuario.id)
                    putExtra("USER_NAME", "${usuario.nombre} ${usuario.apellidos}")
                    putExtra("USER_PHOTO", usuario.profileUrl)
                }
                startActivity(intent)
            },
            onDelete = { usuario ->
                // Borra de Firestore
                val currentUid = FirebaseAuth.getInstance().currentUser!!.uid
                db.collection("users")
                    .document(currentUid)
                    .collection("friends")
                    .document(usuario.id)
                    .delete()
                    .addOnSuccessListener {
                        Toast.makeText(this,
                            "${usuario.nombre} eliminado de tus amigos",
                            Toast.LENGTH_SHORT).show()
                        loadFriends()
                    }
                    .addOnFailureListener { e ->
                        Toast.makeText(this,
                            "Error al eliminar: ${e.message}",
                            Toast.LENGTH_LONG).show()
                    }
            }
        )
        rv.adapter = adapter

        loadFriends()
    }

    private fun loadFriends() {
        val currentUid = FirebaseAuth.getInstance().currentUser!!.uid
        db.collection("users")
            .document(currentUid)
            .collection("friends")
            .get()
            .addOnSuccessListener { snap ->
                val list = mutableListOf<Usuario>()
                snap.documents.forEach { docFriend ->
                    val fid = docFriend.id
                    // Recupera perfil completo
                    db.collection("users").document(fid)
                        .get()
                        .addOnSuccessListener { userDoc ->
                            val name   = userDoc.getString("name") ?: ""
                            val first  = userDoc.getString("firstSurname") ?: ""
                            val second = userDoc.getString("secondSurname") ?: ""
                            val url    = userDoc.getString("profileUrl") ?: ""

                            list.add( Usuario(
                                id        = fid,
                                nombre    = name,
                                apellidos = listOf(first, second)
                                    .filter { it.isNotBlank() }
                                    .joinToString(" "),
                                profileUrl = url
                            ))
                            // Cuando ya hayamos añadido todos, refresca
                            if (list.size == snap.size()) {
                                adapter.setAll(list)
                            }
                        }
                }
                if (snap.isEmpty) {
                    adapter.setAll(emptyList())
                }
            }
            .addOnFailureListener { e ->
                Toast.makeText(this,
                    "Error cargando amigos: ${e.message}",
                    Toast.LENGTH_LONG).show()
            }
    }
}
