package com.example.appdocbao.data.remote

import com.example.appdocbao.data.model.User
import com.example.appdocbao.data.model.UserRequest
import kotlinx.coroutines.flow.Flow
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiService {
    @GET("users")
    suspend fun getUsers(): Response<List<User>>

    @POST("users")
    suspend fun postUser(
        @Body user: UserRequest
    ): Response<User>

    @DELETE("users/{id}")
    suspend fun deleteUser(
        @Path("id") id: Int
    ): Response<Unit>

    @PUT("users/{id}")
    suspend fun putUser(
        @Path("id") id: Int,
        @Body user: UserRequest
    ): Response<User>
}