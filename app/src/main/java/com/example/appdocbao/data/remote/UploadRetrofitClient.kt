package com.example.appdocbao.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object UploadRetrofit {

    private const val BASE_URL = "http://192.168.2.37:3000/"

    val api: UploadApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(UploadApiService::class.java)
    }
}
