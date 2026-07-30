package com.agit.atm.ui.complaints

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.agit.atm.AgitApp
import com.agit.atm.R
import com.agit.atm.api.ApiClient
import com.agit.atm.api.models.ClientData
import com.agit.atm.databinding.ActivityAddComplaintBinding
import com.agit.atm.utils.snackbar
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class AddComplaintActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddComplaintBinding
    private lateinit var viewModel: ComplaintsViewModel
    private var clients = listOf<ClientData>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddComplaintBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[ComplaintsViewModel::class.java]
        val token = (application as AgitApp).tokenManager.getToken() ?: run { finish(); return }

        loadClients(token)

        binding.toolbar.setNavigationOnClickListener { finish() }

        viewModel.createSuccess.observe(this) { success ->
            if (success) {
                binding.root.snackbar("Complaint created successfully")
                finish()
            }
        }

        viewModel.loading.observe(this) { loading ->
            binding.btnSubmit.isEnabled = !loading
            binding.btnSubmit.text = if (loading) "Submitting..." else "Submit"
        }

        binding.btnSubmit.setOnClickListener {
            val atmId = binding.etAtmId.text.toString().toIntOrNull() ?: 0
            val clientId = if (binding.spinnerClient.selectedItemPosition > 0)
                clients.getOrNull(binding.spinnerClient.selectedItemPosition - 1)?.id ?: 0 else 0
            val desc = binding.etDescription.text.toString().trim()
            val priority = when (binding.togglePriority.checkedRadioButtonId) {
                R.id.btnLow -> "Low"
                R.id.btnMedium -> "Medium"
                R.id.btnHigh -> "High"
                R.id.btnCritical -> "Critical"
                else -> "Medium"
            }

            if (atmId == 0) { binding.root.snackbar("Enter valid ATM ID"); return@setOnClickListener }
            if (desc.isBlank()) { binding.root.snackbar("Enter description"); return@setOnClickListener }

            viewModel.create(token, atmId, clientId, desc, priority)
        }
    }

    private fun loadClients(token: String) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val response = ApiClient.getService().getClients(token)
                withContext(Dispatchers.Main) {
                    if (response.isSuccessful && response.body()?.success == true) {
                        clients = response.body()!!.data ?: emptyList()
                        val names = clients.map { it.name ?: "Unknown" }
                        binding.spinnerClient.adapter = ArrayAdapter(this@AddComplaintActivity,
                            android.R.layout.simple_spinner_item, listOf("Select Client") + names)
                    }
                }
            } catch (_: Exception) {}
        }
    }
}
