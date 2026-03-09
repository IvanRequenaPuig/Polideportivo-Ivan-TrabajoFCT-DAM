package com.netflix.trabajofct

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.netflix.trabajofct.databinding.ActivityDetalleComidaBinding

class DetalleComidaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetalleComidaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetalleComidaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val nombre = intent.getStringExtra("nombre")
        val descripcion = intent.getStringExtra("descripcion")
        val ingredientes = intent.getStringExtra("ingredientes")
        val imagen = intent.getIntExtra("imagen", R.drawable.placeholder)

        binding.imagenComida.setImageResource(imagen)
        binding.textoNombre.text = nombre
        binding.textoDescripcion.text = descripcion
        binding.textoIngredientes.text = ingredientes
    }
}
