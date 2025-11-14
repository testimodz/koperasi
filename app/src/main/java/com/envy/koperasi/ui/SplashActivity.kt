package com.envy.koperasi.ui

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.envy.koperasi.MainActivity
import com.envy.koperasi.R
import com.envy.koperasi.ui.login.LoginActivity
import com.envy.koperasi.utils.PreferencesManager
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class SplashActivity : AppCompatActivity() {

    @Inject
    lateinit var preferencesManager: PreferencesManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Set content view untuk splash
        setContentView(R.layout.activity_splash)

        lifecycleScope.launch {
            try {
                // Delay 1 detik
                delay(1000)

                // Check login status
                val loggedIn = preferencesManager.isLoggedIn().first()

                // Navigate
                val targetActivity = if (loggedIn) {
                    MainActivity::class.java
                } else {
                    LoginActivity::class.java
                }

                Log.d("SplashActivity", "Navigating to: ${targetActivity.simpleName}")

                startActivity(Intent(this@SplashActivity, targetActivity))
                finish()

            } catch (e: Exception) {
                Log.e("SplashActivity", "Error: ${e.message}", e)
                // Fallback ke LoginActivity kalau error
                startActivity(Intent(this@SplashActivity, LoginActivity::class.java))
                finish()
            }
        }
    }
}
