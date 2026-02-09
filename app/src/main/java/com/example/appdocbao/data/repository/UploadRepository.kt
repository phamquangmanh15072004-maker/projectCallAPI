package com.example.appdocbao.data.repository

import android.content.Context
import android.net.Uri
import com.example.appdocbao.data.remote.UploadApiService
import com.example.appdocbao.data.remote.UploadRetrofit
import com.example.appdocbao.data.remote.UploadRetrofit.api
import com.example.appdocbao.utils.uriToMultipart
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




