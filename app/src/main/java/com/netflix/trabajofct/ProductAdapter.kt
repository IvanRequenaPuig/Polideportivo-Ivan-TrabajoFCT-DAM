package com.netflix.trabajofct

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.netflix.trabajofct.databinding.ItemProductBinding

class ProductAdapter(
    private val products: List<Product>,
    private val listener: OnAddToCartListener
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    interface OnAddToCartListener {
        fun onAddToCart(product: Product)
    }

    inner class ProductViewHolder(val binding: ItemProductBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(product: Product) {
            binding.tvName.text = product.name
            binding.tvPrice.text = "%.2f€".format(product.price)
            binding.imgProduct.setImageResource(product.imageResId)
            binding.btnAddToCart.setOnClickListener {
                listener.onAddToCart(product)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val binding = ItemProductBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ProductViewHolder(binding)
    }

    override fun getItemCount(): Int = products.size
    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        holder.bind(products[position])
    }
}
