package com.envy.koperasi.utils

import android.content.Context
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor(private val context: Context) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val prefsManager = PreferencesManager(context)

        val token = runBlocking {
            prefsManager.getToken().first()
        }

        val request = chain.request().newBuilder()

        if (!token.isNullOrEmpty()) {
            request.addHeader("Authorization", "Bearer $token")
        }

        request.addHeader("Accept", "application/json")

        return chain.proceed(request.build())
    }
}
