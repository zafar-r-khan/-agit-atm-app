package com.agit.atm.ui.complaints

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.agit.atm.AgitApp
import com.agit.atm.databinding.FragmentComplaintDetailBinding

class ComplaintDetailFragment : Fragment() {
    private var _binding: FragmentComplaintDetailBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: ComplaintsViewModel

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentComplaintDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this)[ComplaintsViewModel::class.java]
        val token = (requireActivity().application as AgitApp).tokenManager.getToken() ?: return
        val id = arguments?.getInt("complaintId") ?: return

        viewModel.loading.observe(viewLifecycleOwner) { loading ->
            binding.progressBar.visibility = if (loading) View.VISIBLE else View.GONE
        }
        viewModel.detail.observe(viewLifecycleOwner) { c ->
            if (c != null) {
                binding.tvTicket.setValue(c.ticket_number ?: "#${c.id}")
                binding.tvDescription.setValue(c.description ?: "-")
                binding.tvStatus.setValue(c.status ?: "-")
                binding.tvPriority.setValue(c.priority ?: "-")
                binding.tvAtm.setValue(c.atm_name ?: c.atm_code ?: "-")
                binding.tvClient.setValue(c.client_name ?: "-")
                binding.tvEngineer.setValue(c.assigned_name ?: "Unassigned")
                binding.tvCreated.setValue(c.created_at ?: "-")
                binding.tvResolved.setValue(c.resolved_at ?: "-")
            }
        }

        viewModel.loadDetail(token, id)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
