package com.example.valls_gerard_uf1_act_18_recycleview

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val imageResId: Int,
    var quantity: Int = 0
) : Parcelable {
    val subtotal: Double get() = price * quantity
}