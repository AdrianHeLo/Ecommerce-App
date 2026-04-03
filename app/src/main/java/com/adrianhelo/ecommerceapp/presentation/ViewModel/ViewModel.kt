package com.adrianhelo.ecommerceapp.presentation.ViewModel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.adrianhelo.ecommerceapp.di.RepositoryModule
import com.adrianhelo.ecommerceapp.domain.CategoryModel
import com.adrianhelo.ecommerceapp.domain.ProductModule
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ViewModel @Inject constructor(private val repositoryModule: RepositoryModule): ViewModel() {

    fun getCategoriesList(): MutableLiveData<List<CategoryModel>>{
        return repositoryModule.fetchCategories()
    }

    fun getProductsList(categoryName: String): MutableLiveData<List<ProductModule>>{
        return repositoryModule.fetchProducts(categoryName)
    }


}