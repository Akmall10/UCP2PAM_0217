package com.example.ternakku.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.data.LoginRequest
import com.example.ternakku.data.RegisterRequest
import com.example.ternakku.network.RetrofitClient
import com.example.ternakku.network.SessionManager
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {
    var isLoading by mutableStateOf(false)
        private set
    var errorMessage by mutableStateOf<String?>(null)
        private set
    var successMessage by mutableStateOf<String?>(null)
        private set
    var isLoggedIn by mutableStateOf(false)
        private set

    fun login(email: String, pass: String, onResult: (Boolean) -> Unit) {
        if (email.isBlank() || pass.isBlank()) {
            errorMessage = "Email dan password tidak boleh kosong"
            onResult(false)
            return
        }

        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                val response = RetrofitClient.apiService.login(LoginRequest(email, pass))
                if (response.token != null) {
                    SessionManager.token = response.token
                    SessionManager.currentUsername = response.user?.username
                    isLoggedIn = true
                    successMessage = response.message
                    onResult(true)
                } else {
                    errorMessage = "Token tidak ditemukan dalam respons"
                    onResult(false)
                }
            } catch (e: Exception) {
                errorMessage = e.localizedMessage ?: "Terjadi kesalahan saat login"
                onResult(false)
            } finally {
                isLoading = false
            }
        }
    }

    fun register(username: String, email: String, pass: String, onResult: (Boolean) -> Unit) {
        if (username.isBlank() || email.isBlank() || pass.isBlank()) {
            errorMessage = "Semua field harus diisi"
            onResult(false)
            return
        }

        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                val response = RetrofitClient.apiService.register(RegisterRequest(username, email, pass))
                successMessage = response.message
                onResult(true)
            } catch (e: Exception) {
                errorMessage = e.localizedMessage ?: "Terjadi kesalahan saat registrasi"
                onResult(false)
            } finally {
                isLoading = false
            }
        }
    }

    fun logout() {
        SessionManager.token = null
        SessionManager.currentUsername = null
        isLoggedIn = false
        successMessage = null
        errorMessage = null
    }

    fun clearMessages() {
        errorMessage = null
        successMessage = null
    }
}
