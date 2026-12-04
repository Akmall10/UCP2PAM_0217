package com.example.ternakku.network

import com.example.ternakku.data.*
import retrofit2.http.*

interface ApiService {
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): AuthResponse

    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): AuthResponse

    @GET("hewan")
    suspend fun getAllHewan(): HewanListResponse

    @GET("hewan/{id}")
    suspend fun getHewanById(@Path("id") id: Int): HewanDetailResponse

    @POST("hewan")
    suspend fun createHewan(@Body hewan: Hewan): HewanMutationResponse

    @PUT("hewan/{id}")
    suspend fun updateHewan(@Path("id") id: Int, @Body hewan: Hewan): HewanMutationResponse

    @DELETE("hewan/{id}")
    suspend fun deleteHewan(@Path("id") id: Int): HewanMutationResponse
}
