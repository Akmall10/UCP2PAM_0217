package com.example.ternakku.data

data class LoginRequest(
    val email: String,
    val password: String
)

data class RegisterRequest(
    val username: String,
    val email: String,
    val password: String
)

data class UserDto(
    val id: String,
    val username: String
)

data class AuthResponse(
    val message: String,
    val token: String?,
    val user: UserDto?,
    val data: UserDto?
)
