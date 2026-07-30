package com.agit.atm.ui.atms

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
import com.agit.atm.api.models.AtmData
import com.agit.atm.databinding.FragmentAtmsBinding

class AtmsFragment : Fragment() {
    private var _binding: FragmentAtmsBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: AtmsViewModel
    private lateinit var adapter: AtmAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentAtmsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this)[AtmsViewModel::class.java]
        val token = (requireActivity().application as AgitApp).tokenManager.getToken() ?: return

        adapter = AtmAdapter { atm -> openDetail(atm) }
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter

        viewModel.loading.observe(viewLifecycleOwner) { loading ->
            binding.progressBar.visibility = if (loading) View.VISIBLE else View.GONE
        }
        viewModel.items.observe(viewLifecycleOwner) { items ->
            adapter.submitList(items)
            binding.tvEmpty.visibility = if (items.isEmpty()) View.VISIBLE else View.GONE
        }

        binding.etSearch.setOnQueryTextListener(object : androidx.appcompat.widget.SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(q: String?): Boolean {
                viewModel.load(token, q)
                return true
            }
            override fun onQueryTextChange(q: String?): Boolean = false
        })

        binding.swipeRefresh.setOnRefreshListener {
            viewModel.load(token)
            binding.swipeRefresh.isRefreshing = false
        }

        viewModel.load(token)
    }

    private fun openDetail(atm: AtmData) {
        val bundle = Bundle().apply { putInt("atmId", atm.id) }
        findNavController().navigate(R.id.atmDetailFragment, bundle)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
