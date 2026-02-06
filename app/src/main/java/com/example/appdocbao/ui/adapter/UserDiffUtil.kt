package com.example.appdocbao.ui.adapter

import androidx.recyclerview.widget.DiffUtil
import com.example.appdocbao.data.model.User

class UserDiffUtil: DiffUtil.ItemCallback<User>() {
    override fun areItemsTheSame(
        oldItem: User,
        newItem: User
    ): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(
        oldItem: User,
        newItem: User
    ): Boolean {
        return oldItem == newItem
    }
}