package com.agit.atm.ui.login

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.agit.atm.api.ApiClient
import com.agit.atm.api.models.LoginRequest
import kotlinx.coroutines.launch

class LoginViewModel : ViewModel() {
    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    private val _success = MutableLiveData<Boolean>()
    val success: LiveData<Boolean> = _success

    fun login(email: String, password: String, onToken: (String) -> Unit, onUser: (String, String, String, Int) -> Unit) {
        if (email.isBlank() || password.isBlank()) {
            _error.value = "Please enter email and password"
            return
        }
        _loading.value = true
        _error.value = null

        viewModelScope.launch {
            try {
                val response = ApiClient.getService().login(LoginRequest(email.trim(), password))
                if (response.isSuccessful && response.body()?.success == true) {
                    val data = response.body()!!.data
                    if (data != null) {
                        onToken(data.token)
                        val user = data.user
                        onUser(user.name, user.email, user.role, user.id)
                        _success.value = true
                    } else {
                        _error.value = "Invalid response"
                    }
                } else {
                    _error.value = response.body()?.message ?: "Login failed"
                }
            } catch (e: Exception) {
                _error.value = "Connection error: ${e.localizedMessage}"
            } finally {
                _loading.value = false
            }
        }
    }

    fun clearError() {
        _error.value = null
    }
}
