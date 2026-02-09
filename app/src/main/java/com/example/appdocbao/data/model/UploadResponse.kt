package com.example.appdocbao.data.model

import com.google.gson.annotations.SerializedName

data class UploadResponse(
    @SerializedName("imageUrl")
    val url: String
)