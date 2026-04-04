package com.adrianhelo.ecommerceapp.di

import android.content.Context
import androidx.room.Room
import com.adrianhelo.ecommerceapp.data.CartDao
import com.adrianhelo.ecommerceapp.data.CartDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun providesDatabase(@ApplicationContext context: Context): CartDatabase{
        return Room.databaseBuilder(context, CartDatabase::class.java, "cart_items_db").build()
    }

    @Provides
    @Singleton
    fun providesDao(database: CartDatabase): CartDao{
        return database.dao()
    }

}