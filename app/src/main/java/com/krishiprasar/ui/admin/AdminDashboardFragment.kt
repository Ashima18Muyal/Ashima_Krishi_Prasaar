package com.krishiprasar.ui.admin

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.google.android.material.snackbar.Snackbar
import com.krishiprasar.R
import com.krishiprasar.databinding.FragmentAdminDashboardBinding

class AdminDashboardFragment : Fragment() {
    private var _binding: FragmentAdminDashboardBinding? = null
    private val binding get() = _binding!!
    private val viewModel: AdminDashboardViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentAdminDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val contentTypes = listOf("News", "Quiz", "Summary", "Glossary")
        binding.contentTypeSpinner.adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, contentTypes)

        binding.saveButton.setOnClickListener {
            viewModel.save(
                type = binding.contentTypeSpinner.selectedItem.toString(),
                id = binding.idInput.text.toString().trim(),
                title = binding.titleInput.text.toString().trim(),
                body = binding.bodyInput.text.toString().trim(),
                extra = binding.extraInput.text.toString().trim()
            )
        }
        binding.deleteButton.setOnClickListener {
            viewModel.delete(binding.contentTypeSpinner.selectedItem.toString(), binding.idInput.text.toString().trim())
        }
        binding.logoutButton.setOnClickListener {
            viewModel.logout()
            findNavController().navigate(R.id.homeFragment)
        }
        viewModel.message.observe(viewLifecycleOwner) { Snackbar.make(binding.root, it, Snackbar.LENGTH_LONG).show() }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
