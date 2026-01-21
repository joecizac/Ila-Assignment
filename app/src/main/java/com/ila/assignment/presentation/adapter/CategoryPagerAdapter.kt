package com.ila.assignment.presentation.adapter

import android.R
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ila.assignment.databinding.ItemCarouselBinding
import com.ila.assignment.domain.model.Category

class CategoryPagerAdapter(
    private var items: List<Category> = emptyList()
) : RecyclerView.Adapter<CategoryPagerAdapter.CarouselViewHolder>() {

    fun submitList(newItems: List<Category>) {
        items = newItems
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CarouselViewHolder {
        val binding =
            ItemCarouselBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CarouselViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CarouselViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    class CarouselViewHolder(private val binding: ItemCarouselBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(item: Category) {
            binding.tvCarouselTitle.text = item.title
            item.imageResId?.let {
                binding.ivCarousel.setImageResource(it)
            } ?: run {
                binding.ivCarousel.setImageResource(R.drawable.ic_menu_gallery)
            }
        }
    }
}