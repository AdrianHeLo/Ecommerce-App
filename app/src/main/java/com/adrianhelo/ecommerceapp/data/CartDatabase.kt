package com.adrianhelo.ecommerceapp.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Product::class], version = 2)
abstract class CartDatabase: RoomDatabase() {

    abstract fun dao(): CartDao

    companion object{
        @Volatile
        private var INSTANCE: CartDatabase ?= null

        fun instanceDatabase(context: Context): CartDatabase{
            synchronized(this){
                var instance = INSTANCE
                if (instance == null){
                    instance = Room.databaseBuilder(context.applicationContext, CartDatabase::class.java, "cart_items_db").build()
                }
                INSTANCE = instance
                return instance
            }

        }


    }

}