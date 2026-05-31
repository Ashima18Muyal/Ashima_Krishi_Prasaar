package com.krishiprasar.ui.news

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import coil.load
import com.google.android.material.chip.Chip
import com.krishiprasar.R
import com.krishiprasar.data.model.NewsArticle
import com.krishiprasar.databinding.DialogNewsDetailBinding
import com.krishiprasar.databinding.FragmentNewsBinding
import com.krishiprasar.ui.common.GlossarySpans

class NewsFragment : Fragment() {
    private var _binding: FragmentNewsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: NewsViewModel by viewModels()
    private lateinit var adapter: NewsAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentNewsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        adapter = NewsAdapter(::showDetail)
        binding.newsRecycler.layoutManager = LinearLayoutManager(requireContext())
        binding.newsRecycler.adapter = adapter
        setupCategories()
        binding.swipeRefresh.setOnRefreshListener { viewModel.refresh() }
        viewModel.news.observe(viewLifecycleOwner) { adapter.submitList(it) }
        viewModel.loading.observe(viewLifecycleOwner) { binding.swipeRefresh.isRefreshing = it }
    }

    private fun setupCategories() {
        listOf("All", "Agriculture", "Government Schemes", "Agri-Tech", "Rural Development", "Jobs & Exams").forEachIndexed { index, category ->
            val chip = Chip(requireContext()).apply {
                text = category
                isCheckable = true
                isChecked = index == 0
                setOnClickListener { viewModel.selectCategory(category) }
            }
            binding.categoryChips.addView(chip)
        }
    }

    private fun showDetail(article: NewsArticle) {
        val dialogBinding = DialogNewsDetailBinding.inflate(layoutInflater)
        dialogBinding.detailImage.load(article.imageUrl) { placeholder(R.drawable.ic_krishi_logo) }
        dialogBinding.detailTitle.text = article.title
        GlossarySpans.apply(dialogBinding.detailContent, article.content.ifBlank { article.description })
        AlertDialog.Builder(requireContext())
            .setView(dialogBinding.root)
            .setPositiveButton("Close", null)
            .setNegativeButton("Open Source") { _, _ ->
                startActivity(android.content.Intent(android.content.Intent.ACTION_VIEW, android.net.Uri.parse(article.sourceUrl)))
            }
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
