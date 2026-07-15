package com.example.pruebatecnicatpaga.utils

sealed class LoginState {

    object Success : LoginState()

    data class Error(
        val userError: String? = null,
        val passwordError: String? = null
    ) : LoginState()

}