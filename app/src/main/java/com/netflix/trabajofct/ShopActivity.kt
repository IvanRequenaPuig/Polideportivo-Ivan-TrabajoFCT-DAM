package com.netflix.trabajofct

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.netflix.trabajofct.databinding.ActivityShopBinding

class ShopActivity : AppCompatActivity(), ProductAdapter.OnAddToCartListener {

    private lateinit var binding: ActivityShopBinding
    private val cartItems = mutableListOf<CartItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityShopBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar.root)
        supportActionBar?.title = "Tienda"

        // Listado de productos de ejemplo
        val products = listOf(
            Product("Zapatos cómodos",    6.50, R.drawable.zapatos),
            Product("Raqueta Tenis", 5.26, R.drawable.raquetatenis),
            Product("Bolsa deporte",   1.50, R.drawable.bolsagym)
        )

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = ProductAdapter(products, this)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_shop, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_cart -> {
                val intent = Intent(this, CartActivity::class.java)
                intent.putParcelableArrayListExtra("cartItems", ArrayList(cartItems))
                startActivity(intent)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    override fun onAddToCart(product: Product) {
        val existing = cartItems.find { it.product.name == product.name }
        if (existing != null) existing.quantity++
        else cartItems.add(CartItem(product, 1))
    }
}
