package com.adrianhelo.ecommerceapp.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface CartDao {

    @Insert
    suspend fun insertProductToCart(cartItem: Product)

    @Query("SELECT * FROM cart_items")
    suspend fun getCartItems(): List<Product>

    @Query("DELETE FROM cart_items WHERE productId = :productId")
    suspend fun deleteProductOfCart(productId: String)

    @Query("DELETE FROM cart_items")
    suspend fun clearCartItems()

}