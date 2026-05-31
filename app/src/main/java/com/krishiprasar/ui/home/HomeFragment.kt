package com.krishiprasar.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.krishiprasar.R
import com.krishiprasar.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.todayBriefText.text = "Read the latest agri updates, revise the daily summary, then attempt today's MCQs."
        binding.startQuizButton.setOnClickListener { findNavController().navigate(R.id.quizFragment) }
        binding.newsButton.setOnClickListener { findNavController().navigate(R.id.newsFragment) }
        binding.notesButton.setOnClickListener { findNavController().navigate(R.id.summaryFragment) }
        binding.glossaryButton.setOnClickListener { findNavController().navigate(R.id.glossaryFragment) }
        binding.adminButton.setOnClickListener { findNavController().navigate(R.id.adminLoginFragment) }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
