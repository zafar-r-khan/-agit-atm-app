package com.agit.atm.ui.atms

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.agit.atm.AgitApp
import com.agit.atm.databinding.FragmentAtmDetailBinding

class AtmDetailFragment : Fragment() {
    private var _binding: FragmentAtmDetailBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: AtmsViewModel

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentAtmDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this)[AtmsViewModel::class.java]
        val token = (requireActivity().application as AgitApp).tokenManager.getToken() ?: return
        val atmId = arguments?.getInt("atmId") ?: return

        viewModel.loading.observe(viewLifecycleOwner) { loading ->
            binding.progressBar.visibility = if (loading) View.VISIBLE else View.GONE
        }
        viewModel.detail.observe(viewLifecycleOwner) { atm ->
            if (atm != null) {
                binding.tvAtmId.setValue(atm.atm_id ?: "-")
                binding.tvName.setValue(atm.atm_name ?: "-")
                binding.tvClient.setValue(atm.client_name ?: "-")
                binding.tvLocation.setValue(atm.location ?: "-")
                binding.tvType.setValue(atm.type ?: "-")
                binding.tvModel.setValue(atm.model ?: "-")
                binding.tvStatus.setValue(atm.status ?: "-")
                binding.tvSerial.setValue(atm.serial_no ?: "-")
                binding.tvIp.setValue(atm.ip_address ?: "-")
                binding.tvInstallDate.setValue(atm.install_date ?: "-")
                binding.tvWarranty.setValue(atm.warranty_expiry ?: "-")
                binding.tvContact.setValue(atm.contact_person ?: "-")
                binding.tvContactPhone.setValue(atm.contact_phone ?: "-")
            }
        }

        viewModel.loadDetail(token, atmId)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
