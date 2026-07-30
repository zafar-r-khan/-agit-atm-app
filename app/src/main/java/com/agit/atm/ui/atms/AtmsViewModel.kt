package com.agit.atm.ui.atms

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.agit.atm.api.ApiClient
import com.agit.atm.api.models.AtmData
import kotlinx.coroutines.launch

class AtmsViewModel : ViewModel() {
    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    private val _items = MutableLiveData<List<AtmData>>()
    val items: LiveData<List<AtmData>> = _items

    private val _detail = MutableLiveData<AtmData?>()
    val detail: LiveData<AtmData?> = _detail

    fun load(token: String, search: String? = null) {
        _loading.value = true
        viewModelScope.launch {
            try {
                val response = ApiClient.getService().getAtms(token, search = search)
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
                val response = ApiClient.getService().getAtmDetail(id, token)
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
