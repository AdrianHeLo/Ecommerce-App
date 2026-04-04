package com.adrianhelo.ecommerceapp.presentation.MainActivity

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.adrianhelo.ecommerceapp.databinding.ActivityMainBinding
import com.adrianhelo.ecommerceapp.presentation.CartActivity.CartActivity
import com.adrianhelo.ecommerceapp.presentation.CategoryActivity.CategoryItems
import com.adrianhelo.ecommerceapp.presentation.ViewModel.ViewModel
import com.adrianhelo.ecommerceapp.util.CategoryAdapter
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: CategoryAdapter

    private val viewModel: ViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = CategoryAdapter { categoryName ->
            var intent = Intent(this, CategoryItems::class.java)
            intent.putExtra("CategoryName", categoryName)
            startActivity(intent)
        }

        binding.viewCartButtonMainActivity.setOnClickListener {
            val intent = Intent(this, CartActivity::class.java)
            startActivity(intent)
        }

        binding.recyclerContainerMainActivity.layoutManager = GridLayoutManager(this, 2)
        binding.recyclerContainerMainActivity.adapter = adapter

        var getCategoriesList = viewModel.getCategoriesList()
        getCategoriesList.observe(this){ newCategoryList ->
            if (newCategoryList.isNotEmpty()){
                adapter.submitList(newCategoryList)
            }else{
                Toast.makeText(this, "Something went wrong!", Toast.LENGTH_SHORT).show()
            }
        }

    }

}