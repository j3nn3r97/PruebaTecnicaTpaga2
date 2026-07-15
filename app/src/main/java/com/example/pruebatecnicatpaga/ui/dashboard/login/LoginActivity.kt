package com.example.pruebatecnicatpaga.ui.dashboard.login

import com.example.pruebatecnicatpaga.ui.dashboard.dashboard.DashboardActivity



import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.pruebatecnicatpaga.databinding.ActivityLoginBinding
import com.example.pruebatecnicatpaga.utils.LoginState
import androidx.core.widget.doAfterTextChanged
import com.example.pruebatecnicatpaga.utils.SessionManager

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    private val viewModel: LoginViewModel by viewModels()
    private lateinit var sessionManager: SessionManager
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        sessionManager = SessionManager(this)

        if (sessionManager.isLogged()) {

            startActivity(
                Intent(this, DashboardActivity::class.java)
            )

            finish()

            return
        }
        setupListeners()
        observeViewModel()
        setupTextWatchers()
    }

    private fun setupListeners() {

        binding.btnLogin.setOnClickListener {

            viewModel.login(
                binding.etUser.text.toString().trim(),
                binding.etPassword.text.toString().trim()
            )

        }

    }
    private fun setupTextWatchers() {

        binding.etUser.doAfterTextChanged {
            binding.tilUser.error = null
        }

        binding.etPassword.doAfterTextChanged {
            binding.tilPassword.error = null
        }

    }
    private fun observeViewModel() {

        viewModel.loginState.observe(this) { state ->

            binding.tilUser.error = null
            binding.tilPassword.error = null

            when (state) {

                is LoginState.Success -> {
                    SessionManager(this).saveLogin()

                    startActivity(
                        Intent(this, DashboardActivity::class.java)
                    )

                    finish()

                }

                is LoginState.Error -> {

                    binding.tilUser.error = state.userError
                    binding.tilPassword.error = state.passwordError

                }

            }

        }

    }

}