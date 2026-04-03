package com.adrianhelo.ecommerceapp.util

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.adrianhelo.ecommerceapp.databinding.ItemProductBinding
import com.adrianhelo.ecommerceapp.domain.ProductModule
import com.bumptech.glide.Glide

class ProductAdapter(private val onProductListener: (ProductModule) -> Unit): ListAdapter<ProductModule, ProductAdapter.ProductViewHolder>(ProductDiffCallback){

        object ProductDiffCallback: DiffUtil.ItemCallback<ProductModule>() {
            override fun areItemsTheSame(oldItem: ProductModule, newItem: ProductModule): Boolean {
                return oldItem.productName == newItem.productName
            }

            override fun areContentsTheSame(oldItem: ProductModule, newItem: ProductModule): Boolean {
                return oldItem == newItem
            }
        }

        inner class ProductViewHolder(private val itemProductBinding: ItemProductBinding): RecyclerView.ViewHolder(itemProductBinding.root){
            var imageProduct = itemProductBinding.imageItemProduct
            var productName = itemProductBinding.nameProductItem
            var productPrice = itemProductBinding.priceProductItem
        }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val binding = ItemProductBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ProductViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        var itemPosition = getItem(position)
        holder.productName.text = itemPosition.productName
        holder.productPrice.text = "$ ${itemPosition.productPrice.toString()}"
        Glide.with(holder.itemView.context).load(itemPosition.imageUrl).into(holder.imageProduct)
        holder.itemView.setOnClickListener {
            onProductListener(itemPosition)
            Log.i("TAGY", itemPosition.toString())
        }

    }

}