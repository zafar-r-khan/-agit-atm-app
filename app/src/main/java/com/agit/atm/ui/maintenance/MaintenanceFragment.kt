package com.agit.atm.ui.maintenance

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
import com.agit.atm.api.models.MaintenanceDetailData
import com.agit.atm.databinding.FragmentMaintenanceBinding

class MaintenanceFragment : Fragment() {
    private var _binding: FragmentMaintenanceBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: MaintenanceViewModel
    private lateinit var adapter: MaintenanceAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentMaintenanceBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this)[MaintenanceViewModel::class.java]
        val token = (requireActivity().application as AgitApp).tokenManager.getToken() ?: return

        adapter = MaintenanceAdapter { m -> openDetail(m) }
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter

        viewModel.loading.observe(viewLifecycleOwner) { loading ->
            binding.progressBar.visibility = if (loading) View.VISIBLE else View.GONE
        }
        viewModel.items.observe(viewLifecycleOwner) { items ->
            adapter.submitList(items)
            binding.tvEmpty.visibility = if (items.isEmpty()) View.VISIBLE else View.GONE
        }

        binding.swipeRefresh.setOnRefreshListener {
            viewModel.load(token)
            binding.swipeRefresh.isRefreshing = false
        }

        viewModel.load(token)
    }

    private fun openDetail(m: MaintenanceDetailData) {
        val bundle = Bundle().apply { putInt("maintenanceId", m.id) }
        findNavController().navigate(R.id.maintenanceDetailFragment, bundle)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
