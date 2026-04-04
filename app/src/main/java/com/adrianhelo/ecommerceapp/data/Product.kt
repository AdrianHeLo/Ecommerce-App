package com.adrianhelo.ecommerceapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cart_items")
data class Product(
    @PrimaryKey
    val productId: String = "",
    var productName: String = "",
    var productPrice: Double = 0.0,
    var imageUrl: String = ""
)
