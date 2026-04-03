package com.adrianhelo.ecommerceapp.presentation

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.adrianhelo.ecommerceapp.R
import com.adrianhelo.ecommerceapp.databinding.ActivityCategoryItemsBinding
import com.adrianhelo.ecommerceapp.databinding.ItemProductBinding
import com.adrianhelo.ecommerceapp.domain.ProductModule
import com.adrianhelo.ecommerceapp.presentation.ProductDetails.ProductDetailsActivity
import com.adrianhelo.ecommerceapp.presentation.ViewModel.ViewModel
import com.adrianhelo.ecommerceapp.util.ProductAdapter
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class CategoryItems : AppCompatActivity() {

    private lateinit var binding: ActivityCategoryItemsBinding
    private lateinit var adapter: ProductAdapter

    private val viewModel: ViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityCategoryItemsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = ProductAdapter{ selectProduct ->
            onClickedProduct(selectProduct)
        }

        binding.recyclerContainerCategoryItems.layoutManager = LinearLayoutManager(this)
        binding.recyclerContainerCategoryItems.adapter = adapter

        var categoryName = intent.getStringExtra("CategoryName") ?: ""

        val productsList = viewModel.getProductsList(categoryName)
        productsList.observe(this){newProducts ->
            if (newProducts.isNotEmpty()){
                adapter.submitList(newProducts)
            }else{
                Log.e("ERROR", "Something went wrong!")
            }

        }

    }

    private fun onClickedProduct(selectProduct: ProductModule) {
        var intent = Intent(this, ProductDetailsActivity::class.java)
        intent.putExtra("PRODUCT_NAME", selectProduct.productName)
        intent.putExtra("PRODUCT_PRICE", selectProduct.productPrice)
        intent.putExtra("PRODUCT_IMAGE", selectProduct.imageUrl)
        intent.putExtra("PRODUCT_ID", selectProduct.id)
        startActivity(intent)
    }
}