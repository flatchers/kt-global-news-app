package com.example.globalnews.presentation.screen.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.globalnews.newsapp.data.repository.AuthRepository
import com.example.globalnews.newsapp.util.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
class LoginScreenViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {
    var email by mutableStateOf("")
        private set

    var password by mutableStateOf("")
        private set

    var loginResult by mutableStateOf<Result?>(null)
        private set

    fun update_email(email: String) {
        this.email = email
    }

    fun update_password(password: String) {
        this.password = password
    }

    fun resetLoginResult() {
        loginResult = null
    }

    fun login() = viewModelScope.launch {
        val email = email
        val password = password
        if (email.isEmpty() || password.isEmpty()) return@launch
        loginResult = try {
            authRepository.login(email, password)
        } catch (e: Exception) {
            Result.Failure<Unit>(e.localizedMessage ?: "Login error occurred")
        }
    }
}