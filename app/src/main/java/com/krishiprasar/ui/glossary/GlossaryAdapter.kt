package com.krishiprasar.ui.glossary

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.krishiprasar.data.model.GlossaryTerm
import com.krishiprasar.databinding.ItemGlossaryBinding

class GlossaryAdapter : ListAdapter<GlossaryTerm, GlossaryAdapter.GlossaryViewHolder>(Diff) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        GlossaryViewHolder(ItemGlossaryBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: GlossaryViewHolder, position: Int) = holder.bind(getItem(position))

    class GlossaryViewHolder(private val binding: ItemGlossaryBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: GlossaryTerm) {
            binding.termText.text = item.term
            binding.definitionText.text = item.definition
            binding.hindiText.text = item.hindi
        }
    }

    object Diff : DiffUtil.ItemCallback<GlossaryTerm>() {
        override fun areItemsTheSame(oldItem: GlossaryTerm, newItem: GlossaryTerm) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: GlossaryTerm, newItem: GlossaryTerm) = oldItem == newItem
    }
}
