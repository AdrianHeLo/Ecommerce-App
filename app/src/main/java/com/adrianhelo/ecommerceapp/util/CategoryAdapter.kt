package com.adrianhelo.ecommerceapp.util

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.adrianhelo.ecommerceapp.databinding.ItemCategoryListBinding
import com.adrianhelo.ecommerceapp.domain.CategoryModel
import com.bumptech.glide.Glide

class CategoryAdapter(
    private val onCategoryClick: (String) -> Unit):
    ListAdapter<CategoryModel, CategoryAdapter.CategoryViewHolder>(CategoryDiffCallback) {

        object CategoryDiffCallback: DiffUtil.ItemCallback<CategoryModel>() {
            override fun areItemsTheSame(oldItem: CategoryModel, newItem: CategoryModel): Boolean {
                return oldItem.categoryName == newItem.categoryName
            }

            override fun areContentsTheSame(oldItem: CategoryModel, newItem: CategoryModel): Boolean {
                return oldItem == newItem
            }
        }

    inner class CategoryViewHolder(private val itemCategoryListBinding: ItemCategoryListBinding): RecyclerView.ViewHolder(itemCategoryListBinding.root){
            val categoryImage = itemCategoryListBinding.imageCategoryItem
            val categoryName = itemCategoryListBinding.tittleCategoryList
        }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val binding = ItemCategoryListBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CategoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        var getPosition = getItem(position)
        holder.categoryName.text = getPosition.categoryName
        Glide.with(holder.itemView.context).load(getPosition.imageCategory).into(holder.categoryImage)
        holder.itemView.setOnClickListener {
            onCategoryClick(getPosition.categoryName)
        }
    }

}