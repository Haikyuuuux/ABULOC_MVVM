package com.example.mvvmlistdemo.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.mvvmlistdemo.R
import com.example.mvvmlistdemo.databinding.ItemMixedCardBinding

class MixedListAdapter :
    ListAdapter<MixedItem, MixedListAdapter.MixedViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MixedViewHolder {
        val binding = ItemMixedCardBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return MixedViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MixedViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class MixedViewHolder(
        private val binding: ItemMixedCardBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: MixedItem) = with(binding) {
            root.strokeColor = item.color
            colorStrip.setBackgroundColor(item.color)
            title.text = item.title
            subtitle.text = item.subtitle

            badge.text = item.badge ?: ""
            badge.backgroundTintList =
                ContextCompat.getColorStateList(root.context, R.color.badge_background)

            icon.setImageResource(
                when (item.type) {
                    ListFilter.USERS -> R.drawable.ic_user
                    ListFilter.PRODUCTS -> R.drawable.ic_product
                    else -> R.drawable.ic_all
                }
            )
        }
    }

    private object DiffCallback : DiffUtil.ItemCallback<MixedItem>() {
        override fun areItemsTheSame(oldItem: MixedItem, newItem: MixedItem): Boolean {
            return oldItem.title == newItem.title && oldItem.subtitle == newItem.subtitle
        }

        override fun areContentsTheSame(oldItem: MixedItem, newItem: MixedItem): Boolean {
            return oldItem == newItem
        }
    }
}


