package com.example.globalnews.presentation.screen.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class RegisterScreenViewModel: ViewModel() {

    var username by mutableStateOf("")
        private set

    var email by mutableStateOf("")
        private set

    var password by mutableStateOf("")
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
}