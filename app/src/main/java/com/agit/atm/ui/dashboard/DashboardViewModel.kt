package com.agit.atm.ui.dashboard

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.agit.atm.api.ApiClient
import com.agit.atm.api.models.DashboardData
import kotlinx.coroutines.launch

class DashboardViewModel : ViewModel() {
    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    private val _data = MutableLiveData<DashboardData?>()
    val data: LiveData<DashboardData?> = _data

    fun load(token: String) {
        _loading.value = true
        viewModelScope.launch {
            try {
                val response = ApiClient.getService().getDashboard(token)
                if (response.isSuccessful && response.body()?.success == true) {
                    _data.value = response.body()!!.data
                } else {
                    _error.value = response.body()?.message ?: "Failed to load"
                }
            } catch (e: Exception) {
                _error.value = e.localizedMessage
            } finally {
                _loading.value = false
            }
        }
    }
}
