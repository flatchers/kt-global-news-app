package com.example.globalnews.newsapp.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.globalnews.newsapp.data.entity.User

@Dao
interface UserDao {

    @Insert
    fun addUser(user: User)

    @Delete
    fun removeUser(user: User)

    @Query("SELECT * FROM user WHERE email=:email")
    fun getUserByEmail(email: String): User?
}