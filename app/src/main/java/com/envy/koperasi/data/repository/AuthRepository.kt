package com.envy.koperasi.data.repository

import com.envy.koperasi.data.api.AuthApiService
import com.envy.koperasi.data.model.AuthResponse
import com.envy.koperasi.data.model.LoginRequest
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class AuthRepository @Inject constructor(
    private val api: AuthApiService
) {
    suspend fun login(email: String, password: String): AuthResponse =
        withContext(Dispatchers.IO) {
            api.login(LoginRequest(email, password))
            // Jika gagal, Retrofit otomatis lempar Exception
        }
}
