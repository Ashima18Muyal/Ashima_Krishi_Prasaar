package com.krishiprasar.ui.admin

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.google.android.material.snackbar.Snackbar
import com.krishiprasar.R
import com.krishiprasar.databinding.FragmentAdminLoginBinding

class AdminLoginFragment : Fragment() {
    private var _binding: FragmentAdminLoginBinding? = null
    private val binding get() = _binding!!
    private val viewModel: AdminLoginViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentAdminLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.loginButton.setOnClickListener {
            viewModel.login(binding.emailInput.text.toString(), binding.passwordInput.text.toString())
        }
        viewModel.state.observe(viewLifecycleOwner) { result ->
            result.onSuccess { findNavController().navigate(R.id.adminDashboardFragment) }
            result.onFailure { Snackbar.make(binding.root, it.message ?: "Login failed", Snackbar.LENGTH_LONG).show() }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
