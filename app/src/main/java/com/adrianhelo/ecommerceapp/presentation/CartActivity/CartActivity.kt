package com.adrianhelo.ecommerceapp.presentation.CartActivity

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.adrianhelo.ecommerceapp.data.Product
import com.adrianhelo.ecommerceapp.databinding.ActivityCartBinding
import com.adrianhelo.ecommerceapp.presentation.ViewModel.ViewModel
import com.adrianhelo.ecommerceapp.util.CartAdapter
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class CartActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCartBinding
    private lateinit var cartAdapter: CartAdapter

    private val viewModel: ViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityCartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        cartAdapter = CartAdapter(){ cartListener ->
            removeItem(cartListener)
        }

        binding.recyclerContainerCartItems.apply {
            adapter = cartAdapter
            layoutManager = LinearLayoutManager(this@CartActivity)
        }

        viewModel.getCartItems().observe(this){ cartItems ->
            cartAdapter.submitList(cartItems)
        }

        binding.clearCartItem.setOnClickListener {
            viewModel.clearCartItems()
            cartAdapter.submitList(emptyList())
        }

        binding.checkOutCartItem.setOnClickListener {
            savePurchase()
        }

    }

    private fun removeItem(item:Product){
        viewModel.deleteProductOfCart(item.productId)
        val updateCartItems = viewModel.getCartItems().value?.toMutableList()
        cartAdapter.submitList(updateCartItems)
    }

    private fun savePurchase(){
        viewModel.getCartItems().observe(this){ purchasedItems ->
            for (item in purchasedItems){
                viewModel.savePurchase(item)
            }
        }
    }


}