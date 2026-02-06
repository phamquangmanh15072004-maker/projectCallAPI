package com.example.appdocbao.ui

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.GridLayoutManager
import com.example.appdocbao.R
import com.example.appdocbao.UiState
import com.example.appdocbao.data.model.UserRequest
import com.example.appdocbao.databinding.ActivityMainBinding
import com.example.appdocbao.ui.adapter.UserAdapter
import com.example.appdocbao.ui.viewmodel.UserViewModel
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    val userViewModel: UserViewModel by viewModels()
    private lateinit var userAdapter: UserAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        userAdapter = UserAdapter(
            onEditClick = {
                val name = binding.edtName.text.toString()
                if(name.isNotEmpty()){
                    userViewModel.putUser(it.id, UserRequest(name, it.avatar, it.createdAt))
                }
            },
            onDeleteClick = {
                userViewModel.delUser(it.id,it)
            },
            onItemClick = {
            }
        )
        binding.recycleView.adapter = userAdapter
        binding.recycleView.layoutManager = GridLayoutManager(this, 1)
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                userViewModel.userState.collect {
                    when(it){
                        is UiState.Success -> {
                            binding.recycleView.visibility = View.VISIBLE
                            binding.loading.visibility = View.GONE
                            userAdapter.submitList(it.data)
                        }
                        is UiState.Error -> {
                            binding.recycleView.visibility = View.GONE
                            binding.loading.visibility = View.GONE
                            Toast.makeText(this@MainActivity, it.message, Toast.LENGTH_SHORT).show()
                        }
                        is UiState.Loading -> {
                            binding.recycleView.visibility = View.GONE
                            binding.loading.visibility = View.VISIBLE
                        }
                    }
                }
            }
        }
        userViewModel.loadData()
        addUser()
    }
    fun addUser(){
        binding.btnAdd.setOnClickListener {
            val name = binding.edtName.text.toString()
            if(name.isNotEmpty()){
                userViewModel.postUser(UserRequest(name, "", ""))
            }
        }
    }
}