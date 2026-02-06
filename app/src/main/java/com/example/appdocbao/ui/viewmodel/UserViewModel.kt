package com.example.appdocbao.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.appdocbao.UiState
import com.example.appdocbao.data.model.User
import com.example.appdocbao.data.model.UserRequest
import com.example.appdocbao.data.repository.UserRepository
import com.example.appdocbao.utils.toUser
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.Dispatcher

class UserViewModel(application: Application): AndroidViewModel(application){
    val repository = UserRepository(application)
    private val _userState = MutableStateFlow<UiState>(UiState.Loading)
    val userState = _userState.asStateFlow()
    fun loadData(){
        viewModelScope.launch {
            try {
                repository.fetchData()
                withContext(Dispatchers.IO){
                    repository.dao.getAllUsers().map {
                        it.sortedBy { it.name }.map { it.toUser() }
                    }.collect {
                        _userState.value = UiState.Success(it)
                    }
                }
            }catch (e: Exception){
                _userState.value = UiState.Error(e.message.toString())
            }
        }

    }
    fun postUser(user: UserRequest){
        _userState.value = UiState.Loading
        viewModelScope.launch {
            try {
                repository.postUser(user)
            }catch (e: Exception){
                _userState.value = UiState.Error(e.message.toString())
            }
        }
    }
    fun delUser(id: Int, user: User){
        _userState.value = UiState.Loading
        viewModelScope.launch {
            try {
                repository.delUser(id,user)
            }catch (e:Exception){
                _userState.value = UiState.Error(e.message.toString())
            }
        }
    }
    fun putUser(id: Int, user: UserRequest){
        _userState.value = UiState.Loading
        viewModelScope.launch {
            try {
                repository.putUser(id,user)
            }catch (e: Exception){
                _userState.value = UiState.Error(e.message.toString())
            }
        }
    }
}