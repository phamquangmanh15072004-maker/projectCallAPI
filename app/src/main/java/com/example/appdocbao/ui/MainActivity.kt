package com.example.appdocbao.ui

import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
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
import com.example.appdocbao.data.model.User
import com.example.appdocbao.data.model.UserRequest
import com.example.appdocbao.data.remote.UploadRetrofit
import com.example.appdocbao.databinding.ActivityMainBinding
import com.example.appdocbao.ui.adapter.UserAdapter
import com.example.appdocbao.ui.viewmodel.UserViewModel
import com.example.appdocbao.utils.uriToMultipart
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val userViewModel: UserViewModel by viewModels()
    private lateinit var userAdapter: UserAdapter

    private var imageUri: Uri? = null

    private val pickImageLauncher =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            uri?.let {
                imageUri = it
                binding.imgPreview.setImageURI(it)
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecycler()
        observeData()

        userViewModel.loadData()

        binding.btnPickImage.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }

        binding.btnAdd.setOnClickListener {
            val name = binding.edtName.text.toString()
            val uri = imageUri

            if (name.isEmpty() || uri == null) {
                Toast.makeText(this, "Nhập name + chọn ảnh", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            userViewModel.postUserWithImage(name, uri)
        }
    }

    private fun setupRecycler() {
        userAdapter = UserAdapter(
            onEditClick = {
                userViewModel.putUser(it.id, UserRequest(it.name, it.avatar, it.createdAt))
            },
            onDeleteClick = {
                userViewModel.delUser(it.id, it)
            },
            onItemClick = {}
        )

        binding.recycleView.apply {
            adapter = userAdapter
            layoutManager = GridLayoutManager(this@MainActivity, 1)
        }
    }

    private fun observeData() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                userViewModel.userState.collect { state:UiState<List<User>> ->
                    when (state) {
                        is UiState.Loading -> binding.loading.visibility = View.VISIBLE
                        is UiState.Success -> {
                            binding.loading.visibility = View.GONE
                            userAdapter.submitList(state.data)
                        }
                        is UiState.Error -> {
                            binding.loading.visibility = View.GONE
                            Toast.makeText(this@MainActivity, state.message, Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            }
        }
    }
}

