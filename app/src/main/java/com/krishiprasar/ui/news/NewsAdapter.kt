package com.krishiprasar.ui.news

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.krishiprasar.R
import com.krishiprasar.data.model.NewsArticle
import com.krishiprasar.databinding.ItemNewsBinding

class NewsAdapter(private val onReadMore: (NewsArticle) -> Unit) :
    ListAdapter<NewsArticle, NewsAdapter.NewsViewHolder>(Diff) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NewsViewHolder {
        return NewsViewHolder(ItemNewsBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun onBindViewHolder(holder: NewsViewHolder, position: Int) = holder.bind(getItem(position))

    inner class NewsViewHolder(private val binding: ItemNewsBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: NewsArticle) {
            binding.newsTitle.text = item.title
            binding.newsDescription.text = item.description
            binding.newsCategory.text = item.category
            binding.newsImage.load(item.imageUrl) {
                crossfade(true)
                placeholder(R.drawable.ic_krishi_logo)
                error(R.drawable.ic_krishi_logo)
            }
            binding.readMoreButton.setOnClickListener { onReadMore(item) }
            binding.root.setOnClickListener { onReadMore(item) }
        }
    }

    object Diff : DiffUtil.ItemCallback<NewsArticle>() {
        override fun areItemsTheSame(oldItem: NewsArticle, newItem: NewsArticle) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: NewsArticle, newItem: NewsArticle) = oldItem == newItem
    }
}
