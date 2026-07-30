package com.agit.atm.ui.complaints

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.agit.atm.AgitApp
import com.agit.atm.R
import com.agit.atm.api.models.ComplaintData
import com.agit.atm.databinding.FragmentComplaintsBinding

class ComplaintsFragment : Fragment() {
    private var _binding: FragmentComplaintsBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: ComplaintsViewModel
    private lateinit var adapter: ComplaintAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentComplaintsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this)[ComplaintsViewModel::class.java]
        val token = (requireActivity().application as AgitApp).tokenManager.getToken() ?: return

        adapter = ComplaintAdapter { c -> openDetail(c) }
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter

        viewModel.loading.observe(viewLifecycleOwner) { loading ->
            binding.progressBar.visibility = if (loading) View.VISIBLE else View.GONE
        }
        viewModel.items.observe(viewLifecycleOwner) { items ->
            adapter.submitList(items)
            binding.tvEmpty.visibility = if (items.isEmpty()) View.VISIBLE else View.GONE
        }

        binding.fabAdd.setOnClickListener {
            startActivity(Intent(requireContext(), AddComplaintActivity::class.java))
        }

        binding.swipeRefresh.setOnRefreshListener {
            viewModel.load(token)
            binding.swipeRefresh.isRefreshing = false
        }

        viewModel.load(token)
    }

    override fun onResume() {
        super.onResume()
        val token = (requireActivity().application as AgitApp).tokenManager.getToken()
        if (token != null) viewModel.load(token)
    }

    private fun openDetail(c: ComplaintData) {
        val bundle = Bundle().apply { putInt("complaintId", c.id) }
        findNavController().navigate(R.id.complaintDetailFragment, bundle)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
