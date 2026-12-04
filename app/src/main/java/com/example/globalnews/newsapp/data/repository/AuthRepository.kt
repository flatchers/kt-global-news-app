package com.example.globalnews.newsapp.data.repository

import com.example.globalnews.newsapp.domain.dao.UserDao
import com.example.globalnews.newsapp.data.entity.User
import com.example.globalnews.newsapp.util.Result
import java.util.UUID
import javax.inject.Inject

class AuthRepository @Inject constructor(
    private val userDao: UserDao
) {
    suspend fun login(email: String, password: String): Result {
        return try {
            val loginUser = userDao.login(email, password)
            if (loginUser == null) {
                Result.Failure<Unit>("Login failed. Check your credentials")
            } else {
                Result.Success<Unit>("Successfully logged in")
            }
        } catch (e: Exception) {
            Result.Failure<Unit>(e.localizedMessage ?: "Login error occurred")
        }
    }

    suspend fun register(username: String, email: String, password: String): Result {
        return try {
            if (userDao.getUserByEmail(email) != null) {
                return Result.Failure<Unit>("User with this email already exists")
            }

            val user = User(
                id = UUID.randomUUID().toString(),
                username = username,
                email = email,
                password = password,
            )
            userDao.addUser(user = user)

            Result.Success<Unit>("Successfully registered")
        } catch (e: Exception) {
            Result.Failure<Unit>(e.localizedMessage ?: "Registration error occurred")
        }
    }
}