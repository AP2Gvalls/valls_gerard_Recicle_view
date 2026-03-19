package com.example.valls_gerard_uf1_act_18_recycleview

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.util.Locale

class ProductAdapter(
    private val products: List<Product>,
    private val onTotalChanged: () -> Unit
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    inner class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivImage: ImageView = itemView.findViewById(R.id.ivProductImage)
        val tvName: TextView = itemView.findViewById(R.id.tvProductName)
        val tvPrice: TextView = itemView.findViewById(R.id.tvProductPrice)
        val tvSubtotal: TextView = itemView.findViewById(R.id.tvSubtotal)
        val tvQuantity: TextView = itemView.findViewById(R.id.tvQuantity)
        val btnAdd: Button = itemView.findViewById(R.id.btnAdd)
        val btnRemove: Button = itemView.findViewById(R.id.btnRemove)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.itemproduct, parent, false)
        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = products[position]
        holder.ivImage.setImageResource(product.imageResId)
        holder.tvName.text = product.name
        holder.tvPrice.text = String.format(Locale("ca", "ES"), "%.2f € / unitat", product.price)
        
        fun updateSummary() {
            holder.tvQuantity.text = product.quantity.toString()
            holder.tvSubtotal.text = String.format(Locale("ca", "ES"), "Subtotal: %.2f €", product.subtotal)
        }
        
        updateSummary()

        holder.btnAdd.setOnClickListener {
            product.quantity++
            updateSummary()
            onTotalChanged()
        }

        holder.btnRemove.setOnClickListener {
            if (product.quantity > 0) {
                product.quantity--
                updateSummary()
                onTotalChanged()
            }
        }
    }

    override fun getItemCount(): Int = products.size
}