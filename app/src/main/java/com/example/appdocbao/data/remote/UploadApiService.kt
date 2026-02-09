package com.example.appdocbao.data.remote

import com.example.appdocbao.data.model.UploadResponse
import com.example.appdocbao.data.model.User
import com.example.appdocbao.data.model.UserRequest
import okhttp3.MultipartBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part


interface UploadApiService {

    @Multipart
    @POST("upload")
    suspend fun uploadImage(
        @Part image: MultipartBody.Part
    ): Response<UploadResponse>
    @POST("users")
    suspend fun createUser(@Body user: UserRequest): Response<User>
}
