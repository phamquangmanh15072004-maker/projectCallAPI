package com.example.appdocbao.ui.viewmodel

import android.app.Application
import android.net.Uri
import android.util.Log
import android.widget.Toast
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.appdocbao.UiState
import com.example.appdocbao.data.model.User
import com.example.appdocbao.data.model.UserRequest
import com.example.appdocbao.data.remote.RetrofitClient
import com.example.appdocbao.data.remote.UploadRetrofit
import com.example.appdocbao.data.repository.UploadRepository
import com.example.appdocbao.data.repository.UserRepository
import com.example.appdocbao.utils.toUser
import com.example.appdocbao.utils.uriToMultipart
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.Dispatcher

class UserViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = UserRepository(application)
    private val uploadRepo = UploadRepository()

    private val _userState = MutableStateFlow<UiState<List<User>>>(UiState.Loading)
    val userState: StateFlow<UiState<List<User>>> = _userState.asStateFlow()

    fun loadData() {
        viewModelScope.launch {
            repository.fetchData()

            repository.dao.getAllUsers()
                .map { list ->
                    list.sortedBy { it.name }.map { it.toUser() }
                }
                .collect {
                    _userState.value = UiState.Success(it)
                }
        }
    }

    fun postUserWithImage(name: String, imageUri: Uri) {
        viewModelScope.launch {
            try {
                // Bước 1: Upload ảnh
                val imagePart = uriToMultipart(getApplication(), imageUri)

                // Lấy link ảnh từ Server trả về
                val serverImageUrl = uploadRepo.uploadImage(imagePart)

                // LOG RA ĐỂ KIỂM TRA NGAY LẬP TỨC
                Log.d("CHECK_LINK", "Link ảnh nhận được là: $serverImageUrl")

                if (serverImageUrl != null) {
                    // Bước 2: Tạo User với link ảnh vừa nhận được
                    val userRequest = UserRequest(
                        name = name,
                        avatar = serverImageUrl, // <--- PHẢI LÀ BIẾN NÀY
                        createdAt = ""
                    )

                    // Gửi lên Server
                    repository.postUser(userRequest)
                    Toast.makeText(getApplication(), "Thêm thành công!", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(getApplication(), "Lỗi: Server không trả về link ảnh", Toast.LENGTH_SHORT).show()
                }

            } catch (e: Exception) {
                Log.e("UploadError", e.message.toString())
            }
        }
    }

    fun delUser(id: Int, user: User) = viewModelScope.launch {
        repository.delUser(id, user)
    }

    fun putUser(id: Int, user: UserRequest) = viewModelScope.launch {
        repository.putUser(id, user)
    }
}
