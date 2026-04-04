package com.adrianhelo.ecommerceapp.di

import android.util.Log
import androidx.lifecycle.MutableLiveData
import com.adrianhelo.ecommerceapp.R
import com.adrianhelo.ecommerceapp.data.CartDao
import com.adrianhelo.ecommerceapp.data.Product
import com.adrianhelo.ecommerceapp.domain.CategoryModel
import com.adrianhelo.ecommerceapp.domain.ProductModule
import com.google.firebase.firestore.FirebaseFirestore
import javax.inject.Inject

class RepositoryModule @Inject constructor(private val firestore: FirebaseFirestore, private val cartDao: CartDao){

    fun fetchCategories(): MutableLiveData<List<CategoryModel>>{

        var categoriesList = MutableLiveData<List<CategoryModel>>()
        val catImages = mapOf(
            "Electronics" to R.drawable.electronic,
            "Jewelry" to R.drawable.jewellery,
            "Men" to R.drawable.mens,
            "Women" to R.drawable.womens
        )

        firestore.collection("categories").get().addOnSuccessListener { documents ->
            var category = documents.map{ document ->
                val imageRes = catImages[document.id] ?: R.drawable.ic_launcher_background
                CategoryModel(categoryName = document.id, imageCategory = imageRes)
            }
            categoriesList.postValue(category)
            Log.i("TAGY", "Category: ${fetchCategories()}")
        }.addOnFailureListener { error ->
            Log.e("TAGY", error.message.toString())
        }
        Log.i("TAGY", categoriesList.toString())
        return categoriesList
    }

    fun fetchProducts(categoryName: String): MutableLiveData<List<ProductModule>>{
        var productList = MutableLiveData<List<ProductModule>>()
        firestore.collection("categories").document(categoryName).collection("products").get().addOnSuccessListener { documents ->
            val product = documents.map{ document ->
                ProductModule(
                    id = document.id,
                    productName = document.getString("productName") ?: "",
                    productPrice = document.getDouble("productPrice") ?: 0.0,
                    imageUrl = document.getString("imageUrl") ?: ""
                )
            }
            productList.postValue(product)
        }.addOnFailureListener { error ->
            Log.e("Error", error.message.toString())
        }
        return productList
    }

    suspend fun insertProductToCart(cartItem: Product){
        return cartDao.insertProductToCart(cartItem)
    }

    suspend fun getCartItems(): List<Product>{
        return cartDao.getCartItems()
    }

    suspend fun deleteProductOfCart(productId: String){
        return cartDao.deleteProductOfCart(productId)
    }

    suspend fun clearCartItems(){
        return cartDao.clearCartItems()
    }

}