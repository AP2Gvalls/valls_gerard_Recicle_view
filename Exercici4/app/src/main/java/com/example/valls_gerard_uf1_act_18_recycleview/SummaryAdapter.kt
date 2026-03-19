package com.example.valls_gerard_uf1_act_18_recycleview

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.util.Locale

class SummaryAdapter(
    private val products: List<Product>
) : RecyclerView.Adapter<SummaryAdapter.SummaryViewHolder>() {

    inner class SummaryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivImage: ImageView = itemView.findViewById(R.id.ivSummaryImage)
        val tvName: TextView = itemView.findViewById(R.id.tvSummaryName)
        val tvQuantity: TextView = itemView.findViewById(R.id.tvSummaryQuantity)
        val tvSubtotal: TextView = itemView.findViewById(R.id.tvSummarySubtotal)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SummaryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.itemsummary, parent, false)
        return SummaryViewHolder(view)
    }

    override fun onBindViewHolder(holder: SummaryViewHolder, position: Int) {
        val product = products[position]
        holder.ivImage.setImageResource(product.imageResId)
        holder.tvName.text = product.name
        holder.tvQuantity.text = "x${product.quantity} unitat${if (product.quantity != 1) "s" else ""}"
        holder.tvSubtotal.text = String.format(Locale("ca", "ES"), "%.2f €", product.subtotal)
    }

    override fun getItemCount(): Int = products.size
}