package com.example.appdocbao

import com.example.appdocbao.data.model.User

sealed class UiState {
    object Loading : UiState()
    data class Success(val data: List<User>) : UiState()
    data class Error(val message: String) : UiState()
}