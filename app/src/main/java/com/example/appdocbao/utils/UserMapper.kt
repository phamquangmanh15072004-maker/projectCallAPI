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
fun uriToMultipart(context: Context, uri: Uri): MultipartBody.Part {
    // 1. Tạo một file tạm trong bộ nhớ cache của app
    val contentResolver = context.contentResolver

    // Lấy tên file hoặc đặt tên mặc định
    val fileName = System.currentTimeMillis().toString() + ".jpg"
    val tempFile = File(context.cacheDir, fileName)

    // 2. Copy dữ liệu từ URI vào file tạm đó
    val inputStream = contentResolver.openInputStream(uri)
    val outputStream = FileOutputStream(tempFile)

    inputStream?.use { input ->
        outputStream.use { output ->
            input.copyTo(output)
        }
    }

    // 3. Tạo RequestBody từ file tạm
    // Lưu ý: "image/*" là loại file, bạn có thể để cụ thể "image/jpeg" nếu muốn
    val requestFile = tempFile.asRequestBody("image/*".toMediaTypeOrNull())

    // 4. Tạo MultipartBody.Part
    // QUAN TRỌNG: "image" phải trùng khớp với upload.single("image") ở server Node.js
    return MultipartBody.Part.createFormData("image", tempFile.name, requestFile)
}
