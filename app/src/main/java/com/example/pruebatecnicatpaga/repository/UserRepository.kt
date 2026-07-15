package com.example.pruebatecnicatpaga.repository

import com.example.pruebatecnicatpaga.model.Post
import com.example.pruebatecnicatpaga.model.User
import com.example.pruebatecnicatpaga.network.RetrofitClient

class UserRepository {

    suspend fun getUser(): User {

        return RetrofitClient.api.getUser()

    }

    suspend fun getPosts(): List<Post> {

        return RetrofitClient.api.getPosts(1)

    }

}