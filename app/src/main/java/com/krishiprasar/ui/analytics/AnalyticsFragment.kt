package com.krishiprasar.ui.analytics

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.krishiprasar.databinding.FragmentAnalyticsBinding

class AnalyticsFragment : Fragment() {
    private var _binding: FragmentAnalyticsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: AnalyticsViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentAnalyticsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        viewModel.performance.observe(viewLifecycleOwner) { rows ->
            val recent = rows.take(7).reversed()
            val entries = recent.mapIndexed { index, item -> BarEntry(index.toFloat(), item.score.toFloat()) }
            val set = BarDataSet(entries, "Daily score").apply { color = Color.rgb(37, 109, 27) }
            binding.performanceChart.data = BarData(set)
            binding.performanceChart.xAxis.position = XAxis.XAxisPosition.BOTTOM
            binding.performanceChart.description.isEnabled = false
            binding.performanceChart.invalidate()
            val average = rows.takeIf { it.isNotEmpty() }?.map { it.score.toDouble() / it.total }?.average()?.times(100)?.toInt() ?: 0
            binding.performanceSummary.text = "Attempts: ${rows.size}\nAverage accuracy: $average%"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
