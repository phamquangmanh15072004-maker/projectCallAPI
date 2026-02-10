package com.example.appdocbao.ui.viewmodel

import android.app.Application
import android.net.Uri
import com.example.appdocbao.MainDispatcherRule
import com.example.appdocbao.data.repository.UploadRepository
import com.example.appdocbao.data.repository.UserRepository
import com.example.appdocbao.utils.ImageHelper
import kotlinx.coroutines.test.runTest
import okhttp3.MultipartBody
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.Mock
import org.mockito.Mockito.mock
import org.mockito.junit.MockitoJUnitRunner
import org.mockito.kotlin.any
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

@RunWith(MockitoJUnitRunner::class)
class UserViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Mock
    lateinit var mockApplication: Application
    @Mock lateinit var mockUserRepo: UserRepository
    @Mock lateinit var mockUploadRepo: UploadRepository
    @Mock lateinit var mockUri: Uri
    @Mock lateinit var mockImageHelper: ImageHelper

    @Test
    fun `postUserWithImage - khi upload that bai - KHONG duoc goi User`() = runTest {
        val viewModel = UserViewModel(mockApplication, mockUserRepo, mockUploadRepo, mockImageHelper)
        val mockPart = mock(MultipartBody.Part::class.java)
        whenever(mockImageHelper.uriToMultipart(any())).thenReturn(mockPart)

        whenever(mockUploadRepo.uploadImage(any())).thenReturn(null)

        viewModel.postUserWithImage("Ten Test", mockUri)

        verify(mockUserRepo, org.mockito.Mockito.times(0)).postUser(any())
    }
}