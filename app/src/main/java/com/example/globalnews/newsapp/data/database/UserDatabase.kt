package com.example.globalnews.newsapp.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.globalnews.newsapp.data.dao.UserDao
import com.example.globalnews.newsapp.data.entity.User


@Database(entities = [User::class], version = 1)
abstract class UserDatabase: RoomDatabase() {
    abstract fun getUserDao(): UserDao
}