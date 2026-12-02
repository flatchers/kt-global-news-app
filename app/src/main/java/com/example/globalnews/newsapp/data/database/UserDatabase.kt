package com.example.globalnews.newsapp.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.globalnews.newsapp.domain.dao.UserDao
import com.example.globalnews.newsapp.data.entity.User


@Database(entities = [User::class], version = 1, exportSchema = false)
abstract class UserDatabase: RoomDatabase() {
    abstract fun getUserDao(): UserDao
}