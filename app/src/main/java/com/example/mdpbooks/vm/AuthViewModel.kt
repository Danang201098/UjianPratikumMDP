package com.example.mdpbooks.vm

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.mdpbooks.data.repo.AuthRepository
import com.example.mdpbooks.util.DataStoreManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel(private val context: Context): ViewModel() {
    private val repo = AuthRepository(context)
    private val store = DataStoreManager(context)

    private val _isLoggedIn = MutableStateFlow(false)
    val isLoggedInState: StateFlow<Boolean> = _isLoggedIn

    private val _message = MutableStateFlow<String?>(null)
    val message: StateFlow<String?> = _message

    init {
        viewModelScope.launch { _isLoggedIn.value = store.getEmail() != null }
    }

    fun login(email: String, password: String) {
        viewModelScope.launch {
            val res = repo.login(email, password)
            when (res) {
                is com.example.mdpbooks.util.Result.Success -> {
                    store.saveEmail(email)
                    _isLoggedIn.value = true
                    _message.value = "Login berhasil"
                }
                is com.example.mdpbooks.util.Result.Error -> {
                    _message.value = res.message
                }
            }
        }
    }

    fun register(name: String, email: String, password: String) {
        viewModelScope.launch {
            val res = repo.register(name, email, password)
            when (res) {
                is com.example.mdpbooks.util.Result.Success -> {
                    _message.value = "Registrasi berhasil"
                }
                is com.example.mdpbooks.util.Result.Error -> {
                    _message.value = res.message
                }
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            store.clear()
            _isLoggedIn.value = false
        }
    }

    class Factory(private val context: Context) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return AuthViewModel(context) as T
        }
    }
}
