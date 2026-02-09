package com.example.appdocbao.data.repository

import android.content.Context
import android.util.Log
import com.example.appdocbao.data.local.AppDatabase
import com.example.appdocbao.data.model.User
import com.example.appdocbao.data.model.UserRequest
import com.example.appdocbao.data.remote.RetrofitClient
import com.example.appdocbao.utils.toEntity
import java.io.IOException

class UserRepository(private val context: Context) {
    val api = RetrofitClient.apiService
    val dao = AppDatabase.getDatabase(context).userDao()
    suspend fun fetchData() {
        try {
            val response = api.getUsers()
            if (response.isSuccessful && response.body() != null) {
                dao.insertUserPro(response.body()!!.map { it.toEntity() })
            } else {
                throw Exception("Load dữ liệu thất bại: ${response.code()}")
            }
        }catch (e: IOException) {
            throw Exception("Không có kết nối mạng")
        }
        catch (e: Exception) {
            throw e
        }
    }
    suspend fun postUser(user: UserRequest) {
        try {
            val response = api.postUser(user)
            Log.d("POST_USER", response.body().toString())
            if(response.isSuccessful && response.body() != null){
                dao.insertUser(response.body()!!.toEntity())
            }else{
                throw Exception("Thêm dữ liệu thất bại: ${response.code()}")
            }
        }catch (e: Exception){
            throw e
        }
    }
    suspend fun delUser(id: Int,user:User){
        try {
            val response = api.deleteUser(id)
            if(response.isSuccessful){
                dao.deleteUser(user.toEntity())
            }else{
                throw Exception("Xóa dữ liệu thất bại: ${response.code()}")
            }
        }catch (e: Exception){
            throw e
        }
    }
    suspend fun putUser(id: Int, user: UserRequest){
        try {
            val response = api.putUser(id,user)
            if(response.isSuccessful && response.body() != null){
                dao.updateUser(response.body()!!.toEntity())
            }else{
                throw Exception("Sửa dữ liệu thất bại: ${response.code()}")
            }
        }catch (e: Exception){
            throw e
        }
    }
}