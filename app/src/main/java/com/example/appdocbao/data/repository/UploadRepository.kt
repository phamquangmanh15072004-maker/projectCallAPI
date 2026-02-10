package com.example.appdocbao.data.repository

import android.content.Context
import android.net.Uri
import com.example.appdocbao.data.remote.UploadApiService
import com.example.appdocbao.data.remote.UploadRetrofit
import okhttp3.MultipartBody

class UploadRepository {

    suspend fun uploadImage(part: MultipartBody.Part): String? {
        val response = UploadRetrofit.api.uploadImage(part)
        if (response.isSuccessful) {
            return response.body()?.url
        } else {
            return null
        }
    }
}




