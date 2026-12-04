package com.example.ternakku.data

data class Hewan(
    val id: Int? = null,
    val nama: String,
    val jenis: String,
    val tanggal_lahir: String? = null,
    val harga: Int,
    val status: String? = "tersedia"
)

data class HewanListResponse(
    val success: Boolean,
    val message: String,
    val data: List<Hewan>
)

data class HewanDetailResponse(
    val success: Boolean,
    val message: String,
    val data: Hewan
)

data class HewanMutationResponse(
    val success: Boolean,
    val message: String,
    val data: Hewan?
)
