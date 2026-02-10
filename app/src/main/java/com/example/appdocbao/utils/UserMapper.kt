package com.example.appdocbao.utils

import android.content.Context
import android.net.Uri
import com.example.appdocbao.data.local.UserEntity
import com.example.appdocbao.data.model.User
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File
import java.io.FileOutputStream

fun User.toEntity(): UserEntity {
    return UserEntity(
        id = this.id,
        name = this.name,
        avatar = this.avatar,
        createdAt = this.createdAt
    )
}
fun UserEntity.toUser(): User{
    return User(
        id = this.id,
        name = this.name,
        avatar = this.avatar,
        createdAt = this.createdAt)
}

