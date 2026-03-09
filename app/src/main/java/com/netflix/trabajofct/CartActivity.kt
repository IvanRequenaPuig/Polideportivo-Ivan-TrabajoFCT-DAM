package com.netflix.trabajofct

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.netflix.trabajofct.databinding.ActivityCartBinding

class CartActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCartBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Aquí usamos .root porque binding.toolbar es ToolbarBinding
        setSupportActionBar(binding.toolbar.root)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Carrito"

        val cartItems = intent.getParcelableArrayListExtra<CartItem>("cartItems") ?: arrayListOf()

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = CartAdapter(cartItems)

        val total = cartItems.sumOf { it.product.price * it.quantity }
        binding.tvTotal.text = "Total: %.2f€".format(total)

        binding.btnCheckout.setOnClickListener {
            // TODO: implementar flujo de pago
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
