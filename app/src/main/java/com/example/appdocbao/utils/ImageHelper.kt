package com.example.appdocbao.utils

import android.content.Context
import android.net.Uri
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File
import java.io.FileOutputStream

open class ImageHelper(private val context: Context) {
    open fun uriToMultipart(uri: Uri): MultipartBody.Part {
        val contentResolver = context.contentResolver

        val fileName = System.currentTimeMillis().toString() + ".jpg"
        val tempFile = File(context.cacheDir, fileName)

        val inputStream = contentResolver.openInputStream(uri)
        val outputStream = FileOutputStream(tempFile)

        inputStream?.use { input ->
            outputStream.use { output ->
                input.copyTo(output)
            }
        }
        val requestFile = tempFile.asRequestBody("image/*".toMediaTypeOrNull())
        return MultipartBody.Part.createFormData("image", tempFile.name, requestFile)
    }
}