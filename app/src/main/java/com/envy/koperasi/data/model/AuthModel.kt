package com.envy.koperasi.data.model

data class AuthResponse(
    val _id: String,
    val nama: String,
    val nik: String,
    val email: String,
    val role: String,
    val token: String
)

data class LoginRequest(
    val email: String,
    val password: String
)
