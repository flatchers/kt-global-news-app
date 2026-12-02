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
class RegisterScreenViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    var username by mutableStateOf("")
        private set

    var email by mutableStateOf("")
        private set

    var password by mutableStateOf("")
        private set

    var registerResult by mutableStateOf<Result?>(null)
        private set

    fun update_username(username: String) {
        this.username = username
    }

    fun update_email(email: String) {
        this.email = email
    }

    fun update_password(password: String) {
        this.password = password
    }

    fun resetRegisterResult() {
        registerResult = null
    }

    fun register() = viewModelScope.launch {
        val username = username
        val email = email
        val password = password
        if (username.isEmpty() || email.isEmpty() || password.isEmpty()) return@launch

        registerResult = try {
            authRepository.register(username, email, password)
        } catch (e: Exception) {
            Result.Failure<Unit>(e.localizedMessage ?: "Registration error occurred")
        }
    }
}