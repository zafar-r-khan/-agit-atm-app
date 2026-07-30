package com.agit.atm.ui.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.agit.atm.AgitApp
import com.agit.atm.R
import com.agit.atm.databinding.FragmentDashboardBinding
import com.agit.atm.utils.hide
import com.agit.atm.utils.show

class DashboardFragment : Fragment() {
    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: DashboardViewModel

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this)[DashboardViewModel::class.java]
        val token = (requireActivity().application as AgitApp).tokenManager.getToken() ?: return

        viewModel.loading.observe(viewLifecycleOwner) { loading ->
            binding.progressBar.visibility = if (loading) View.VISIBLE else View.GONE
        }

        viewModel.data.observe(viewLifecycleOwner) { data ->
            if (data != null) {
                binding.cardTotalAtms.text = "${data.total_atms ?: 0}"
                binding.cardActiveAtms.text = "${data.active_atms ?: 0}"
                binding.cardOpenComplaints.text = "${data.open_complaints ?: 0}"
                binding.cardCriticalComplaints.text = "${data.critical_complaints ?: 0}"
                binding.cardLowStock.text = "${data.low_stock_parts ?: 0}"
                binding.cardPendingMaint.text = "${data.pending_maintenance ?: 0}"
            }
        }

        viewModel.error.observe(viewLifecycleOwner) { error ->
            error?.let {
                binding.tvError.text = it
                binding.tvError.show()
            }
        }

        binding.swipeRefresh.setOnRefreshListener {
            viewModel.load(token)
            binding.swipeRefresh.isRefreshing = false
        }

        viewModel.load(token)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
