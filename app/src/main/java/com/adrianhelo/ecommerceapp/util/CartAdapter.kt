package com.adrianhelo.ecommerceapp.util

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.adrianhelo.ecommerceapp.data.Product
import com.adrianhelo.ecommerceapp.databinding.ItemCartListBinding
import com.bumptech.glide.Glide

class CartAdapter(val onItemListener: (Product) -> Unit):
    ListAdapter<Product, CartAdapter.CartViewHolder>(CartDiffCallback) {

        object CartDiffCallback: DiffUtil.ItemCallback<Product>(){
            override fun areItemsTheSame(oldItem: Product, newItem: Product): Boolean {
                return oldItem.productName == newItem.productName
            }

            override fun areContentsTheSame(oldItem: Product, newItem: Product): Boolean {
                return oldItem == newItem
            }
        }

    inner class CartViewHolder(itemCartBinding: ItemCartListBinding): RecyclerView.ViewHolder(itemCartBinding.root){
        val productName = itemCartBinding.titleCartItem
        val productPrice = itemCartBinding.priceCartItem
        val productImage = itemCartBinding.imageItemCart
        val removeItem = itemCartBinding.removeItemCart
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val binding = ItemCartListBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CartViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        var itemPosition = getItem(position)
        holder.productName.text = itemPosition.productName
        holder.productPrice.text = itemPosition.productPrice.toString()
        Glide.with(holder.itemView.context).load(itemPosition.imageUrl).into(holder.productImage)
        holder.removeItem.setOnClickListener {
            onItemListener(itemPosition)
            Log.i("CART_ADAPTER", itemPosition.toString())
        }
    }

}