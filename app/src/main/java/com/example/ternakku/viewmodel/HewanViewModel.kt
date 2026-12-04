package com.example.ternakku.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.data.Hewan
import com.example.ternakku.network.RetrofitClient
import kotlinx.coroutines.launch

class HewanViewModel : ViewModel() {
    var hewanList by mutableStateOf<List<Hewan>>(emptyList())
        private set
    var selectedHewan by mutableStateOf<Hewan?>(null)
        private set
    var isLoading by mutableStateOf(false)
        private set
    var errorMessage by mutableStateOf<String?>(null)
        private set
    var operationSuccess by mutableStateOf(false)
        private set

    fun fetchHewanList() {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                val response = RetrofitClient.apiService.getAllHewan()
                if (response.success) {
                    hewanList = response.data
                } else {
                    errorMessage = response.message
                }
            } catch (e: Exception) {
                errorMessage = e.localizedMessage ?: "Gagal mengambil data hewan"
            } finally {
                isLoading = false
            }
        }
    }

    fun fetchHewanById(id: Int) {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                val response = RetrofitClient.apiService.getHewanById(id)
                if (response.success) {
                    selectedHewan = response.data
                } else {
                    errorMessage = response.message
                }
            } catch (e: Exception) {
                errorMessage = e.localizedMessage ?: "Gagal mengambil detail hewan"
            } finally {
                isLoading = false
            }
        }
    }

    fun createHewan(nama: String, jenis: String, tanggalLahir: String?, harga: Int, status: String, onResult: (Boolean) -> Unit) {
        if (nama.isBlank() || jenis.isBlank() || harga <= 0) {
            errorMessage = "Nama, jenis, dan harga valid harus diisi"
            onResult(false)
            return
        }

        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            operationSuccess = false
            try {
                val hewan = Hewan(
                    nama = nama,
                    jenis = jenis,
                    tanggal_lahir = tanggalLahir?.ifBlank { null },
                    harga = harga,
                    status = status
                )
                val response = RetrofitClient.apiService.createHewan(hewan)
                if (response.success) {
                    operationSuccess = true
                    fetchHewanList()
                    onResult(true)
                } else {
                    errorMessage = response.message
                    onResult(false)
                }
            } catch (e: Exception) {
                errorMessage = e.localizedMessage ?: "Gagal menambahkan hewan"
                onResult(false)
            } finally {
                isLoading = false
            }
        }
    }

    fun updateHewan(id: Int, nama: String, jenis: String, tanggalLahir: String?, harga: Int, status: String, onResult: (Boolean) -> Unit) {
        if (nama.isBlank() || jenis.isBlank() || harga <= 0) {
            errorMessage = "Nama, jenis, dan harga valid harus diisi"
            onResult(false)
            return
        }

        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            operationSuccess = false
            try {
                val hewan = Hewan(
                    id = id,
                    nama = nama,
                    jenis = jenis,
                    tanggal_lahir = tanggalLahir?.ifBlank { null },
                    harga = harga,
                    status = status
                )
                val response = RetrofitClient.apiService.updateHewan(id, hewan)
                if (response.success) {
                    operationSuccess = true
                    fetchHewanList()
                    onResult(true)
                } else {
                    errorMessage = response.message
                    onResult(false)
                }
            } catch (e: Exception) {
                errorMessage = e.localizedMessage ?: "Gagal memperbarui hewan"
                onResult(false)
            } finally {
                isLoading = false
            }
        }
    }

    fun deleteHewan(id: Int, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                val response = RetrofitClient.apiService.deleteHewan(id)
                if (response.success) {
                    fetchHewanList()
                    onResult(true)
                } else {
                    errorMessage = response.message
                    onResult(false)
                }
            } catch (e: Exception) {
                errorMessage = e.localizedMessage ?: "Gagal menghapus hewan"
                onResult(false)
            } finally {
                isLoading = false
            }
        }
    }

    fun clearError() {
        errorMessage = null
    }
}
