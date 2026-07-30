package com.agit.atm.ui.maintenance

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.agit.atm.api.ApiClient
import com.agit.atm.api.models.MaintenanceDetailData
import kotlinx.coroutines.launch

class MaintenanceViewModel : ViewModel() {
    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    private val _items = MutableLiveData<List<MaintenanceDetailData>>()
    val items: LiveData<List<MaintenanceDetailData>> = _items

    private val _detail = MutableLiveData<MaintenanceDetailData?>()
    val detail: LiveData<MaintenanceDetailData?> = _detail

    fun load(token: String) {
        _loading.value = true
        viewModelScope.launch {
            try {
                val response = ApiClient.getService().getMaintenanceList(token)
                if (response.isSuccessful && response.body()?.success == true) {
                    _items.value = response.body()!!.data ?: emptyList()
                }
            } catch (_: Exception) {
            } finally {
                _loading.value = false
            }
        }
    }

    fun loadDetail(token: String, id: Int) {
        _loading.value = true
        viewModelScope.launch {
            try {
                val response = ApiClient.getService().getMaintenanceDetail(id, token)
                if (response.isSuccessful && response.body()?.success == true) {
                    _detail.value = response.body()!!.data
                }
            } catch (_: Exception) {
            } finally {
                _loading.value = false
            }
        }
    }
}
