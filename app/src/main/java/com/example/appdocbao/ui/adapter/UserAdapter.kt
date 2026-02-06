package com.example.appdocbao.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.appdocbao.R
import com.example.appdocbao.data.model.User

class UserAdapter(
    private val onEditClick: (User) -> Unit,
    private val onDeleteClick: (User) -> Unit,
    private val onItemClick: (User) -> Unit
): ListAdapter<User, UserAdapter.UserViewHolder>(UserDiffUtil()) {
    class UserViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        val imageView = itemView.findViewById<ImageView>(R.id.imgView)
        val textView = itemView.findViewById<TextView>(R.id.tvName)
        val btnEdit = itemView.findViewById<ImageView>(R.id.btnEdit)
        val btnDelete = itemView.findViewById<ImageView>(R.id.btnDelete)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): UserViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_user, parent, false)
        return UserViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: UserViewHolder,
        position: Int
    ) {
        val user = getItem(position)
        holder.textView.text = user.name
        Glide.with(holder.itemView.context)
            .load(user.avatar)
            .placeholder(R.drawable.ic_launcher_foreground)
            .error(R.drawable.ic_launcher_background)
            .into(holder.imageView)
        holder.btnEdit.setOnClickListener {
            onEditClick(user)
        }
        holder.btnDelete.setOnClickListener {
            onDeleteClick(user)
        }
        holder.itemView.setOnClickListener {
            onItemClick(user)
        }
    }
}