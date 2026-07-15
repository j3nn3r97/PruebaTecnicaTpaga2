package com.example.pruebatecnicatpaga.utils

import com.example.pruebatecnicatpaga.model.User

sealed class DashboardState {

    object Loading : DashboardState()

    data class Success(
        val user: User
    ) : DashboardState()

    data class Error(
        val message: String
    ) : DashboardState()
}