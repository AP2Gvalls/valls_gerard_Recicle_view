package com.example.valls_gerard_uf1_act_18_recycleview

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.util.Locale

class SummaryActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_PRODUCTS = "extra_products"
        private const val TAG = "SummaryActivity"
    }

    private lateinit var recyclerView: RecyclerView
    private lateinit var tvTotal: TextView
    private lateinit var btnBack: Button
    private lateinit var btnConfirm: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_summary)

        recyclerView = findViewById(R.id.recyclerViewSummary)
        tvTotal = findViewById(R.id.tvTotalSummary)
        btnBack = findViewById(R.id.btnBack)
        btnConfirm = findViewById(R.id.btnConfirm)

        val products: List<Product> = intent.getParcelableArrayListExtra(EXTRA_PRODUCTS) ?: emptyList()

        val adapter = SummaryAdapter(products)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        val total = products.sumOf { it.subtotal }
        tvTotal.text = String.format(Locale("ca", "ES"), "%.2f €", total)

        btnBack.setOnClickListener {
            finish()
        }

        btnConfirm.setOnClickListener {
            confirmPurchase(products, total)
        }
    }

    private fun confirmPurchase(products: List<Product>, total: Double) {
        Log.d(TAG, "========================================")
        Log.d(TAG, "         COMPRA CONFIRMADA              ")
        Log.d(TAG, "========================================")
        products.forEach { product ->
            Log.d(
                TAG,
                "  • ${product.name} x${product.quantity}  →  " +
                        String.format(Locale("ca", "ES"), "%.2f €", product.subtotal)
            )
        }
        Log.d(TAG, "----------------------------------------")
        Log.d(TAG, "  TOTAL: ${String.format(Locale("ca", "ES"), "%.2f €", total)}")
        Log.d(TAG, "========================================")

        Toast.makeText(
            this,
            "Compra confirmada! Gràcies per la teva comanda.",
            Toast.LENGTH_LONG
        ).show()

        finish()
    }
}