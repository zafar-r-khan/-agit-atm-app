package com.agit.atm.ui.maintenance

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.agit.atm.AgitApp
import com.agit.atm.databinding.FragmentMaintenanceDetailBinding

class MaintenanceDetailFragment : Fragment() {
    private var _binding: FragmentMaintenanceDetailBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: MaintenanceViewModel

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentMaintenanceDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this)[MaintenanceViewModel::class.java]
        val token = (requireActivity().application as AgitApp).tokenManager.getToken() ?: return
        val id = arguments?.getInt("maintenanceId") ?: return

        viewModel.loading.observe(viewLifecycleOwner) { loading ->
            binding.progressBar.visibility = if (loading) View.VISIBLE else View.GONE
        }
        viewModel.detail.observe(viewLifecycleOwner) { m ->
            if (m != null) {
                binding.tvDate.text = m.visit_date ?: "-"
                binding.tvAtm.text = m.atm_name ?: m.atm_code ?: "-"
                binding.tvClient.text = m.client_name ?: "-"
                binding.tvType.text = m.service_type ?: "-"
                binding.tvEngineer.text = m.engineer_name ?: "-"
                binding.tvStatus.text = m.status ?: "-"
                binding.tvFindings.text = m.findings ?: "-"
                binding.tvAction.text = m.action_taken ?: "-"
                binding.tvRecommendations.text = m.recommendations ?: "-"
                binding.tvNextPm.text = m.next_pm_date ?: "-"
            }
        }

        viewModel.loadDetail(token, id)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
