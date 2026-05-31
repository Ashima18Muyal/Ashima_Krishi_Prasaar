package com.krishiprasar.ui.summary

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.krishiprasar.data.model.SummaryNote
import com.krishiprasar.databinding.ItemSummaryBinding
import com.krishiprasar.ui.common.GlossarySpans

class SummaryAdapter(private val onBookmark: (SummaryNote) -> Unit) :
    ListAdapter<SummaryNote, SummaryAdapter.SummaryViewHolder>(Diff) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        SummaryViewHolder(ItemSummaryBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: SummaryViewHolder, position: Int) = holder.bind(getItem(position))

    inner class SummaryViewHolder(private val binding: ItemSummaryBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: SummaryNote) {
            binding.summaryTitle.text = item.title
            GlossarySpans.apply(binding.summaryBullets, item.bullets.joinToString("\n") { "- $it" })
            binding.bookmarkButton.text = if (item.bookmarked) "Saved Offline" else "Bookmark"
            binding.bookmarkButton.setOnClickListener { onBookmark(item) }
        }
    }

    object Diff : DiffUtil.ItemCallback<SummaryNote>() {
        override fun areItemsTheSame(oldItem: SummaryNote, newItem: SummaryNote) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: SummaryNote, newItem: SummaryNote) = oldItem == newItem
    }
}
