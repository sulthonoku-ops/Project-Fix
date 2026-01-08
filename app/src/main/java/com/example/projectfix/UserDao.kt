package com.example.projectfix

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface UserDao {
    @Insert
    suspend fun registerUser(user: User)

    @Query("SELECT * FROM user_table WHERE username = :username AND password = :password")
    suspend fun loginUser(username: String, password: String): User?

    @Query("UPDATE user_table SET password = :newPassword WHERE username = :username")
    suspend fun updatePassword(username: String, newPassword: String): Int
}