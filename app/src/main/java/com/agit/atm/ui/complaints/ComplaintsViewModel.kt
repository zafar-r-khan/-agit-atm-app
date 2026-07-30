package com.agit.atm.ui.complaints

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.agit.atm.api.ApiClient
import com.agit.atm.api.models.ComplaintData
import com.agit.atm.api.models.CreateComplaintRequest
import kotlinx.coroutines.launch

class ComplaintsViewModel : ViewModel() {
    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    private val _items = MutableLiveData<List<ComplaintData>>()
    val items: LiveData<List<ComplaintData>> = _items

    private val _detail = MutableLiveData<ComplaintData?>()
    val detail: LiveData<ComplaintData?> = _detail

    private val _createSuccess = MutableLiveData<Boolean>()
    val createSuccess: LiveData<Boolean> = _createSuccess

    fun load(token: String) {
        _loading.value = true
        viewModelScope.launch {
            try {
                val response = ApiClient.getService().getComplaints(token)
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
                val response = ApiClient.getService().getComplaintDetail(id, token)
                if (response.isSuccessful && response.body()?.success == true) {
                    _detail.value = response.body()!!.data
                }
            } catch (_: Exception) {
            } finally {
                _loading.value = false
            }
        }
    }

    fun create(token: String, atmId: Int, clientId: Int, description: String, priority: String) {
        _loading.value = true
        viewModelScope.launch {
            try {
                val response = ApiClient.getService().createComplaint(
                    token, CreateComplaintRequest(atmId, clientId, description, priority)
                )
                _createSuccess.value = response.isSuccessful && response.body()?.success == true
            } catch (_: Exception) {
                _createSuccess.value = false
            } finally {
                _loading.value = false
            }
        }
    }
}
