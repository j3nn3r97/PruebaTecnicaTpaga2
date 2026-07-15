package com.example.pruebatecnicatpaga.ui.dashboard.login

import com.example.pruebatecnicatpaga.utils.LoginState
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class LoginViewModelTest {

    private lateinit var viewModel: LoginViewModel

    @Before
    fun setup() {
        viewModel = LoginViewModel()
    }

    @Test
    fun login_withEmptyFields_returnsError() {

        viewModel.login("", "")

        val state = viewModel.loginState.value

        assertTrue(state is LoginState.Error)

    }

    @Test
    fun login_withValidFields_returnsSuccess() {

        viewModel.login("jenner", "123456")

        val state = viewModel.loginState.value

        assertTrue(state is LoginState.Success)

    }

}