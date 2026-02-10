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
import com.example.appdocbao.utils.ImageHelper
import com.example.appdocbao.utils.toUser
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.Dispatcher

class UserViewModel @JvmOverloads constructor(
    application: Application,
    private val repository: UserRepository = UserRepository(application),
    private val uploadRepo: UploadRepository = UploadRepository(),
    private val imageHelper: ImageHelper = ImageHelper(application)
) : AndroidViewModel(application) {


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
                val imagePart = imageHelper.uriToMultipart(imageUri)

                val serverImageUrl = uploadRepo.uploadImage(imagePart)
                if (serverImageUrl != null) {
                    val userRequest = UserRequest(
                        name = name,
                        avatar = serverImageUrl,
                        createdAt = ""
                    )

                    repository.postUser(userRequest)
                    Toast.makeText(getApplication(), "Thêm thành công!", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(
                        getApplication(),
                        "Lỗi: Server không trả về link ảnh",
                        Toast.LENGTH_SHORT
                    ).show()
                }

            } catch (e: Exception) {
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
