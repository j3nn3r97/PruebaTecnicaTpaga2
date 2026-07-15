package com.example.pruebatecnicatpaga.utils

import com.example.pruebatecnicatpaga.model.Post

sealed class MovementsState {

    object Loading : MovementsState()

    data class Success(
        val movements: List<Post>
    ) : MovementsState()

    data class Error(
        val message: String
    ) : MovementsState()
}