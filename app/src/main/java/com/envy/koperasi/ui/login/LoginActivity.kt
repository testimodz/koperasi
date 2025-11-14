package com.envy.koperasi.ui.login

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.envy.koperasi.MainActivity
import com.envy.koperasi.databinding.ActivityLoginBinding
import com.envy.koperasi.ui.viewmodel.LoginViewModel
import com.envy.koperasi.utils.PreferencesManager
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private val vm: LoginViewModel by viewModels()

    @Inject
    lateinit var preferencesManager: PreferencesManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString()

            if (email.isEmpty()) {
                binding.tilEmail.error = "Email tidak boleh kosong"
                return@setOnClickListener
            } else {
                binding.tilEmail.error = null
            }

            if (password.isEmpty()) {
                binding.tilPassword.error = "Password tidak boleh kosong"
                return@setOnClickListener
            } else {
                binding.tilPassword.error = null
            }

            vm.doLogin(email, password)
        }

        observeLoginState()
    }

    private fun observeLoginState() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                vm.state.collect { state ->
                    when (state) {
                        is LoginViewModel.LoginState.Idle -> {
                            binding.btnLogin.isEnabled = true
                            binding.btnLogin.text = getString(com.envy.koperasi.R.string.login)
                        }
                        is LoginViewModel.LoginState.Loading -> {
                            binding.btnLogin.isEnabled = false
                            binding.btnLogin.text = getString(com.envy.koperasi.R.string.loading)
                        }
                        is LoginViewModel.LoginState.Success -> {

                            // Simpan session login
                            lifecycleScope.launch {
                                preferencesManager.saveLoginSession(
                                    isLoggedIn = true,
                                    token = state.data.token,
                                    userId = state.data._id,
                                    userName = state.data.nama
                                )
                            }

                            Toast.makeText(
                                this@LoginActivity,
                                "Login sukses: ${state.data.nama}",
                                Toast.LENGTH_SHORT
                            ).show()

                            // Navigasi ke MainActivity
                            val intent = Intent(this@LoginActivity, MainActivity::class.java)
                            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                            startActivity(intent)
                            finish()
                        }
                        is LoginViewModel.LoginState.Error -> {
                            binding.btnLogin.isEnabled = true
                            binding.btnLogin.text = getString(com.envy.koperasi.R.string.login)
                            Toast.makeText(
                                this@LoginActivity,
                                "Error: ${state.error}",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    }
                }
            }
        }
    }
}
