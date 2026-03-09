package com.netflix.trabajofct

import android.content.Context
import android.content.Intent
import android.graphics.BitmapFactory
import android.os.Bundle
import android.view.MenuItem
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.view.GravityCompat
import androidx.cardview.widget.CardView
import com.google.android.material.navigation.NavigationView
import com.google.firebase.auth.FirebaseAuth
import com.netflix.trabajofct.databinding.ActivityMainBinding
import java.io.File

class MainActivity : AppCompatActivity(), NavigationView.OnNavigationItemSelectedListener {

    private lateinit var binding: ActivityMainBinding
    private lateinit var drawerToggle: ActionBarDrawerToggle

    override fun attachBaseContext(newBase: Context) {
        super.attachBaseContext(IdiomaUtils.aplicarIdioma(newBase))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        // 1) Configurar modo oscuro según SharedPreferences “ajustes”
        val prefsAjustes = getSharedPreferences("ajustes", Context.MODE_PRIVATE)
        AppCompatDelegate.setDefaultNightMode(
            if (prefsAjustes.getBoolean("modo_oscuro", false))
                AppCompatDelegate.MODE_NIGHT_YES
            else
                AppCompatDelegate.MODE_NIGHT_NO
        )

        super.onCreate(savedInstanceState)
        // Inicializar StringsManager (tu clase de manejo de cadenas multilíngües)
        StringsManager.init(this)

        // 2) Inflar layout con ViewBinding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 3) Configurar Toolbar + DrawerToggle
        setSupportActionBar(binding.toolbar)
        drawerToggle = ActionBarDrawerToggle(
            this,
            binding.drawerLayout,
            binding.toolbar,
            R.string.navigation_drawer_open,
            R.string.navigation_drawer_close
        )
        binding.drawerLayout.addDrawerListener(drawerToggle)
        drawerToggle.syncState()

        // 4) Asignar el listener para los clicks en el NavigationView (menu lateral)
        binding.navView.setNavigationItemSelectedListener(this)

        // 5) Cargar en el header del nav los datos de usuario (foto + nombre)
        val header = binding.navView.getHeaderView(0)
        val ivPerfil = header.findViewById<ImageView>(R.id.ivNavHeaderProfile)
        val tvUsuario = header.findViewById<TextView>(R.id.tvNavHeaderName)

        // 5.1) Obtener email de SharedPreferences “UsuarioPrefs”
        val globalPrefs = getSharedPreferences("UsuarioPrefs", MODE_PRIVATE)
        val email = globalPrefs.getString("email", null)

        if (email != null) {
            // 5.2) Si hay email, cargar nombre y foto desde “Perfil_<email>”
            val userPrefs = getSharedPreferences("Perfil_$email", MODE_PRIVATE)
            tvUsuario.text = userPrefs.getString("nombre", "Bienvenido")

            // Intentar cargar foto desde almacenamiento interno (filesDir)
            val fileName = "perfil_${email}.jpg"
            val file = File(filesDir, fileName)
            if (file.exists()) {
                val bitmap = BitmapFactory.decodeFile(file.absolutePath)
                ivPerfil.setImageBitmap(bitmap)
            }
        } else {
            tvUsuario.text = "Bienvenido"
        }

        // 6) Al pulsar la imagen de perfil, ir a PerfilUsuarioActivity
        ivPerfil.setOnClickListener {
            startActivity(Intent(this, PerfilUsuarioActivity::class.java))
        }

        // 7) Configurar icono de notificaciones dentro del Toolbar
        //    (ViewBinding no lo reconoce directo, así que lo buscamos en toolbar)
        val ivNotificaciones = binding.toolbar.findViewById<ImageView>(R.id.ivNotificaciones)
        ivNotificaciones.setOnClickListener {
            startActivity(Intent(this, ActividadNotificaciones::class.java))
        }

        // 8) Configurar OnClickListener para cada CardView
        val cardReserva = findViewById<CardView>(R.id.cardReserva)
        val cardExperiencias = findViewById<CardView>(R.id.cardExperiencias)
        val cardEntrenamiento = findViewById<CardView>(R.id.cardEntrenamiento)
        val cardPersonal = findViewById<CardView>(R.id.cardPersonal)

        cardReserva.setOnClickListener {
            // Al pulsar “Reserva” abrimos ActividadReservarPista
            startActivity(Intent(this, ActividadReservarPista::class.java))
        }

        cardExperiencias.setOnClickListener {
            // Al pulsar “Experiencias” abrimos ActividadExperiencias (o la que tengas creada)
            startActivity(Intent(this, ActividadMenu::class.java))
        }

        cardEntrenamiento.setOnClickListener {
            // Al pulsar “Entrenamiento” abrimos ActividadEntrenamiento (o la que tengas creada)
            startActivity(Intent(this, ActividadAgenda::class.java))
        }

        cardPersonal.setOnClickListener {
            // Al pulsar “Personal” abrimos ActividadPersonal (o la que tengas creada)
            startActivity(Intent(this, MyFriendsActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        // Cada vez que vuelve a esta pantalla, refrescamos nombre e imagen del header
        val header = binding.navView.getHeaderView(0)
        val ivPerfil = header.findViewById<ImageView>(R.id.ivNavHeaderProfile)
        val tvUsuario = header.findViewById<TextView>(R.id.tvNavHeaderName)

        val email = getSharedPreferences("UsuarioPrefs", MODE_PRIVATE)
            .getString("email", null)

        if (email != null) {
            val userPrefs = getSharedPreferences("Perfil_$email", MODE_PRIVATE)
            tvUsuario.text = userPrefs.getString("nombre", "Bienvenido")

            val fileName = "perfil_${email}.jpg"
            val file = File(filesDir, fileName)
            if (file.exists()) {
                val bitmap = BitmapFactory.decodeFile(file.absolutePath)
                ivPerfil.setImageBitmap(bitmap)
            }
        }
    }

    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.nav_reservar -> {
                startActivity(Intent(this, ActividadReservarPista::class.java))
            }
            R.id.nav_mis_pistas -> {
                startActivity(Intent(this, ActividadMisPistas::class.java))
            }
            R.id.nav_empleo -> {
                startActivity(Intent(this, ActividadEmpleo::class.java))
            }
            R.id.nav_info -> {
                startActivity(Intent(this, ActividadInformacionPistas::class.java))
            }
            R.id.nav_soporte -> {
                startActivity(Intent(this, ActividadSoporte::class.java))
            }
            R.id.nav_ajustes -> {
                startActivity(Intent(this, ActividadAjustes::class.java))
            }
            R.id.nav_shop -> {
                startActivity(Intent(this, ShopActivity::class.java))
            }
            R.id.nav_wallet -> {
                startActivity(Intent(this, DigitalWalletActivity::class.java))
            }
            R.id.nav_add_friend -> {
                startActivity(Intent(this, AddFriendActivity::class.java))
            }
            R.id.nav_my_friends -> {
                startActivity(Intent(this, MyFriendsActivity::class.java))
            }
            R.id.nav_add_user -> {
                startActivity(Intent(this, AdminLoginActivity::class.java))
            }
            R.id.nav_delete_user -> {
                startActivity(Intent(this, DeleteUserActivity::class.java))
            }
            R.id.nav_agenda -> {
                startActivity(Intent(this, ActividadAgenda::class.java))
            }
            R.id.nav_menu -> {
                startActivity(Intent(this, ActividadMenu::class.java))
            }
            R.id.nav_logout -> {
                // Cerrar sesión en Firebase, limpiar prefs y volver a Login
                FirebaseAuth.getInstance().signOut()
                getSharedPreferences("UsuarioPrefs", MODE_PRIVATE)
                    .edit()
                    .clear()
                    .apply()

                Intent(this, LoginActivity::class.java).also {
                    it.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(it)
                }
                finish()
            }
        }
        // Cerrar el drawer después de pulsar cualquier opción
        binding.drawerLayout.closeDrawer(GravityCompat.START)
        return true
    }

    override fun onBackPressed() {
        // Si el drawer está abierto, ciérralo primero.
        if (binding.drawerLayout.isDrawerOpen(GravityCompat.START)) {
            binding.drawerLayout.closeDrawer(GravityCompat.START)
        } else {
            super.onBackPressed()
        }
    }
}
