package com.example.valls_gerard_uf1_act_18_recycleview

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.content.Intent

import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.util.Locale

class MainActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var tvTotalPrice: TextView
    private lateinit var btnCheckout: Button
    private lateinit var adapter: ProductAdapter

    private val products = mutableListOf(
        Product(1, "Pokemon Rojo", 7.99, android.R.drawable.ic_menu_gallery),//el ic es la img default
        Product(2, "Pokemon Azul", 6.49, android.R.drawable.ic_menu_gallery),
        Product(3, "Pokemon Verde", 7.25, android.R.drawable.ic_menu_gallery),
        Product(4, "Pokemon Amarillo", 7.99, android.R.drawable.ic_menu_gallery),
        Product(5, "Pokemon Oro", 6.49, android.R.drawable.ic_menu_gallery),
        Product(6, "Pokemon Plata", 7.25, android.R.drawable.ic_menu_gallery),
        Product(7, "Pokemon Cristal", 7.99, android.R.drawable.ic_menu_gallery),
        Product(8, "Pokemon Rubi", 6.49, android.R.drawable.ic_menu_gallery),
        Product(9, "Pokemon Zafiro", 7.25, android.R.drawable.ic_menu_gallery),
        Product(10, "Pokemon Esmeralda", 7.25, android.R.drawable.ic_menu_gallery),
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerViewProducts)
        tvTotalPrice = findViewById(R.id.tvTotalPrice)
        btnCheckout = findViewById(R.id.btnCheckout)

        //el recilce wiev
        adapter = ProductAdapter(products) {
            updateTotalPrice()
        }
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        //buton
        btnCheckout.setOnClickListener {
            val selectedProducts = products.filter { it.quantity > 0 }
            if (selectedProducts.isEmpty()) {
                Toast.makeText(this, "Afegeix almenys un producte!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val intent = Intent(this, SummaryActivity::class.java)
            intent.putParcelableArrayListExtra(
                SummaryActivity.EXTRA_PRODUCTS,
                ArrayList(selectedProducts)
            )
            startActivity(intent)
        }

        updateTotalPrice()
    }

    private fun updateTotalPrice() {
        val total = products.sumOf { it.subtotal }
        tvTotalPrice.text = String.format(Locale("ca", "ES"), "%.2f €", total)
    }
}