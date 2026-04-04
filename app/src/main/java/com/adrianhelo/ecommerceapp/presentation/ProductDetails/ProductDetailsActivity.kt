package com.adrianhelo.ecommerceapp.presentation.ProductDetails

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.adrianhelo.ecommerceapp.R
import com.adrianhelo.ecommerceapp.data.Product
import com.adrianhelo.ecommerceapp.databinding.ActivityProductDetailsBinding
import com.adrianhelo.ecommerceapp.domain.ProductModule
import com.adrianhelo.ecommerceapp.presentation.ViewModel.ViewModel
import com.bumptech.glide.Glide
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ProductDetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProductDetailsBinding
    private val viewModel: ViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityProductDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val productName = intent.getStringExtra("PRODUCT_NAME") ?: ""
        val productPrice = intent.getDoubleExtra("PRODUCT_PRICE", 0.0)
        val productImage = intent.getStringExtra("PRODUCT_IMAGE") ?: ""
        val productId = intent.getIntExtra("PRODUCT_ID", 0)

        binding.titleProductDetail.text = productName
        binding.priceProductDetail.text = "$ ${productPrice.toString()}"

        Glide.with(this).load(productImage).into(binding.imageProductDetail)

        binding.addToCartButton.setOnClickListener {
            addToCart(Product(productId, productName, productPrice, productImage))
        }

    }

    private fun addToCart(product: Product) {
        viewModel.insertProductToCart(product)
        Toast.makeText(this, "Added to Cart!", Toast.LENGTH_LONG).show()
    }
}