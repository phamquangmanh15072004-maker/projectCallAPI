package com.example.appdocbao.utils

import com.example.appdocbao.data.local.UserEntity
import com.example.appdocbao.data.model.User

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