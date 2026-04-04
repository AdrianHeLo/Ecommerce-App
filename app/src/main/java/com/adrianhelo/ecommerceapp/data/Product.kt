package com.adrianhelo.ecommerceapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cart_items")
data class Product(
    @PrimaryKey(autoGenerate = true)
    val productId: Int = 0,
    var productName: String = "",
    var productPrice: Double = 0.0,
    var imageUrl: String = ""
)
