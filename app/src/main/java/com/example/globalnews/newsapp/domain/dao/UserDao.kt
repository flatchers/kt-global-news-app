package com.example.globalnews.newsapp.domain.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.globalnews.newsapp.data.entity.User

@Dao
interface UserDao {

    @Insert
    suspend fun addUser(user: User)

    @Delete
    suspend fun removeUser(user: User)

    @Query("SELECT * FROM user WHERE email=:email")
    suspend fun getUserByEmail(email: String): User?

    @Query("SELECT * FROM user WHERE email= :email and password=:password")
    suspend fun login(email: String, password: String): User?

}