package com.adrianhelo.ecommerceapp.domain

data class ProductModel(
    var id: String = "",
    var productName: String = "",
    var productPrice: Double = 0.0,
    var imageUrl: String = ""
)
