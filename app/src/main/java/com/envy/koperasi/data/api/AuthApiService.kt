package com.envy.koperasi.data.api

import com.envy.koperasi.data.model.AuthResponse
import com.envy.koperasi.data.model.LoginRequest
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApiService {
    @POST("api/auth/login") // sesuaikan endpoint login
    suspend fun login(@Body request: LoginRequest): AuthResponse
}
