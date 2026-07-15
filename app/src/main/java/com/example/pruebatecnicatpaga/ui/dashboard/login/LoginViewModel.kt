package com.example.pruebatecnicatpaga.ui.dashboard.login

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.pruebatecnicatpaga.utils.LoginState

class LoginViewModel : ViewModel() {

    private val _loginState = MutableLiveData<LoginState>()

    val loginState: LiveData<LoginState>
        get() = _loginState

    fun login(
        username: String,
        password: String
    ) {

        var userError: String? = null
        var passwordError: String? = null

        if (username.isBlank()) {
            userError = "Campo obligatorio"
        }

        if (password.isBlank()) {
            passwordError = "Campo obligatorio"
        }

        if (userError != null || passwordError != null) {

            _loginState.value = LoginState.Error(
                userError,
                passwordError
            )

            return
        }

        _loginState.value = LoginState.Success

    }

}