package com.netflix.trabajofct

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class ActividadMenu : AppCompatActivity() {

    private lateinit var comidasLayout: LinearLayout
    private lateinit var btnEntrantes: Button
    private lateinit var btnEnsaladas: Button
    private lateinit var btnBocadillo: Button
    private lateinit var btnBurgers: Button
    private lateinit var btnCarnes: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_actividad_menu)

        comidasLayout = findViewById(R.id.productosLayout)
        btnEntrantes  = findViewById(R.id.btnEntrantes)
        btnEnsaladas  = findViewById(R.id.btnEnsaladas)
        btnBocadillo = findViewById(R.id.btnBocadillo)
        btnBurgers    = findViewById(R.id.btnBurgers)
        btnCarnes     = findViewById(R.id.btnCarnes)


        btnEntrantes.setOnClickListener { cargarComidas(obtenerEntrantes()) }
        btnEnsaladas.setOnClickListener { cargarComidas(obtenerEnsaladas()) }
        btnBocadillo.setOnClickListener { cargarComidas(obtenerBocadillos()) }
        btnBurgers.setOnClickListener { cargarComidas(obtenerBurgers()) }
        btnCarnes.setOnClickListener { cargarComidas(obtenerCarnes()) }

        cargarComidas(obtenerEntrantes())
    }

    private fun cargarComidas(lista: List<Comida>) {
        comidasLayout.removeAllViews()
        val inflater = LayoutInflater.from(this)
        lista.forEach { comida ->
            val vista = inflater.inflate(R.layout.item_comida, comidasLayout, false)
            vista.findViewById<ImageView>(R.id.imgComida).setImageResource(comida.imagenResId)
            vista.findViewById<TextView>(R.id.txtNombre).text       = comida.nombre
            vista.findViewById<TextView>(R.id.txtDescripcion).text  = comida.descripcion

            vista.setOnClickListener {
                startActivity(Intent(this, DetalleComidaActivity::class.java).apply {
                    putExtra("nombre", comida.nombre)
                    putExtra("descripcion", comida.descripcion)
                    putExtra("ingredientes", comida.ingredientes)
                    putExtra("imagen", comida.imagenResId)
                })
            }
            comidasLayout.addView(vista)
        }
    }

    // ▶️ MUCHOS MÁS EJEMPLOS POR SECCIÓN
    private fun obtenerEntrantes() = listOf(
        Comida("Nachos Pulled Pork", "Empieza el show más atrevido", "Nachos, pulled pork, cheddar...", R.drawable.nachos),
        Comida("Lone Star Eggs", "Con un par de ellos", "Huevos fritos, patatas, salsa texana...", R.drawable.huevo),
        Comida("Cheese Fingers", "Esto es para contarlo", "Barritas de queso empanadas...", R.drawable.barritaqueso),
        Comida("Onion Rings", "Cebollas crujientes", "Aros de cebolla rebozados...", R.drawable.cebollascrujientes),
        Comida("Alitas BBQ", "Salsa barbacoa", "Alitas de pollo, BBQ...", R.drawable.alitas),
        Comida("Patatas Bravas", "Picante y sabroso", "Patatas cortadas, salsa brava...", R.drawable.bravas)
    )

    private fun obtenerEnsaladas() = listOf(
        Comida("César Salad", "Clásico saludable", "Lechuga, pollo, parmesano...", R.drawable.ensaladacesar),
        Comida("Ensalada Tex", "Toque mexicano", "Lechuga, maíz, frijoles...", R.drawable.ensaladatex),
        Comida("Greek Salad", "Feta y aceitunas", "Tomate, pepino, queso feta...", R.drawable.fetaaceitunas),
        Comida("Quinoa Bowl", "Superalimentos", "Quinoa, aguacate, espinacas...", R.drawable.quinoa)
    )

    private fun obtenerBocadillos() = listOf(
        Comida("Bocata Lomo", "Sabor ibérico", "Lomo, queso manchego...", R.drawable.bocatalomo),
        Comida("Bocadillo Vegetal", "Ligero y fresco", "Lechuga, tomate, atún...", R.drawable.bocadillovegetal),
        Comida("Bocadillo Calamares", "Marinero", "Calamares fritos, alioli...", R.drawable.bocadillocalamares),
        Comida("Bocata Pollo", "Clásico", "Pollo a la plancha, lechuga...", R.drawable.bocatapollo)
    )

    private fun obtenerBurgers() = listOf(
        Comida("Cheeseburger", "Sencilla y deliciosa", "Carne, cheddar, lechuga...", R.drawable.cheeseburger),
        Comida("Doble Bacon", "Más sabor imposible", "Dos carnes, bacon, salsa BBQ...", R.drawable.burgerbacon),
        Comida("Veggie Burger", "100% vegetal", "Hamburguesa de garbanzos...", R.drawable.hamburguesagarbanzos),
        Comida("BBQ Chicken", "Pollo a la BBQ", "Pollo, salsa barbacoa...", R.drawable.hamburgesabbq)
    )

    private fun obtenerCarnes() = listOf(
        Comida("Costillas BBQ", "Jugosas y ahumadas", "Costillas de cerdo, BBQ...", R.drawable.costillas),
        Comida("Pollo a la Brasa", "Bien dorado", "Pollo, especias, limón...", R.drawable.pollo),
        Comida("Entrecot", "Tierna pieza", "Entrecot de vacuno, sal gruesa...", R.drawable.entrecot),
        Comida("Churrasco", "Directo al carbón", "Tiras de churrasco, chimichurri...", R.drawable.churrasco)
    )
}
