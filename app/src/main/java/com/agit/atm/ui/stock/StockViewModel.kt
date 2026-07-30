package com.agit.atm.ui.stock

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.agit.atm.api.ApiClient
import com.agit.atm.api.models.StockData
import kotlinx.coroutines.launch

class StockViewModel : ViewModel() {
    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    private val _items = MutableLiveData<List<StockData>>()
    val items: LiveData<List<StockData>> = _items

    fun load(token: String, type: String) {
        _loading.value = true
        viewModelScope.launch {
            try {
                val response = ApiClient.getService().getStock(token, type)
                if (response.isSuccessful && response.body()?.success == true) {
                    _items.value = response.body()!!.data ?: emptyList()
                }
            } catch (_: Exception) {
            } finally {
                _loading.value = false
            }
        }
    }
}
