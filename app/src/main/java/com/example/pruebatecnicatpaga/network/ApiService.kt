package com.example.pruebatecnicatpaga.network

import com.example.pruebatecnicatpaga.model.Post
import com.example.pruebatecnicatpaga.model.User
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("users/1")
    suspend fun getUser(): User

    @GET("posts")
    suspend fun getPosts(

        @Query("userId")
        userId: Int

    ): List<Post>

}