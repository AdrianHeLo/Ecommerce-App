package com.adrianhelo.ecommerceapp.presentation.ViewModel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.adrianhelo.ecommerceapp.data.Product
import com.adrianhelo.ecommerceapp.di.RepositoryModule
import com.adrianhelo.ecommerceapp.domain.CategoryModel
import com.adrianhelo.ecommerceapp.domain.ProductModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ViewModel @Inject constructor(private val repositoryModule: RepositoryModule): ViewModel() {

    fun getCategoriesList(): MutableLiveData<List<CategoryModel>>{
        return repositoryModule.fetchCategories()
    }

    fun getProductsList(categoryName: String): MutableLiveData<List<ProductModel>>{
        return repositoryModule.fetchProducts(categoryName)
    }

    fun insertProductToCart(cartItem: Product) = viewModelScope.launch {
        repositoryModule.insertProductToCart(cartItem)
    }

    fun getCartItems(): MutableLiveData<List<Product>>{
        val itemList = MutableLiveData<List<Product>>()
        viewModelScope.launch {
            val getItems = repositoryModule.getCartItems()
             itemList.postValue(getItems)
        }
        return itemList
    }

    fun deleteProductOfCart(productId: Int) = viewModelScope.launch {
        repositoryModule.deleteProductOfCart(productId)
    }

    fun clearCartItems() = viewModelScope.launch {
        repositoryModule.clearCartItems()
    }

    fun savePurchase(product: Product){
        repositoryModule.savePurchase(product)
    }


}