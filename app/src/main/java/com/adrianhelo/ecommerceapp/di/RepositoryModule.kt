package com.adrianhelo.ecommerceapp.di

import android.util.Log
import androidx.lifecycle.MutableLiveData
import com.adrianhelo.ecommerceapp.R
import com.adrianhelo.ecommerceapp.data.CartDao
import com.adrianhelo.ecommerceapp.data.Product
import com.adrianhelo.ecommerceapp.domain.CategoryModel
import com.adrianhelo.ecommerceapp.domain.ProductModel
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

class RepositoryModule @Inject constructor(private val firestore: FirebaseFirestore, private val cartDao: CartDao){

    fun fetchCategories(): MutableLiveData<List<CategoryModel>>{

        val categoriesList = MutableLiveData<List<CategoryModel>>()
        val catImages = mapOf(
            "Electronics" to R.drawable.electronic,
            "Jewelry" to R.drawable.jewellery,
            "Men" to R.drawable.mens,
            "Women" to R.drawable.womens
        )

        firestore.collection("categories").get().addOnSuccessListener { documents ->
            val category = documents.map{ document ->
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

    fun fetchProducts(categoryName: String): MutableLiveData<List<ProductModel>>{
        val productList = MutableLiveData<List<ProductModel>>()
        firestore.collection("categories").document(categoryName).collection("products").get().addOnSuccessListener { documents ->
            val product = documents.map{ document ->
                ProductModel(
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

    fun savePurchase(product: Product){
        firestore.collection("purchases").add(product).addOnSuccessListener {
            CoroutineScope(Dispatchers.IO).launch {
                clearCartItems()
            }
        }
    }

    suspend fun insertProductToCart(cartItem: Product){
        return cartDao.insertProductToCart(cartItem)
    }

    suspend fun getCartItems(): List<Product>{
        return cartDao.getCartItems()
    }

    suspend fun deleteProductOfCart(productId: Int){
        return cartDao.deleteProductOfCart(productId)
    }

    suspend fun clearCartItems(){
        return cartDao.clearCartItems()
    }

}