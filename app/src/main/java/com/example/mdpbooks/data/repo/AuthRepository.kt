package com.example.mdpbooks.data.repo

import android.content.Context
import com.example.mdpbooks.data.local.AppDatabase
import com.example.mdpbooks.data.local.UserEntity
import com.example.mdpbooks.util.Result
import com.example.mdpbooks.util.hash

class AuthRepository(context: Context) {
    private val db = AppDatabase.get(context)
    private val userDao = db.userDao()

    suspend fun register(name: String, email: String, password: String): Result<Unit> {
        if (userDao.findByEmail(email) != null) return Result.Error("Email sudah terdaftar")
        userDao.insert(UserEntity(name = name, email = email, password = hash(password)))
        return Result.Success(Unit)
    }

    suspend fun login(email: String, password: String): Result<UserEntity> {
        val user = userDao.findByEmail(email) ?: return Result.Error("Email tidak ditemukan")
        return if (user.password == hash(password)) Result.Success(user)
        else Result.Error("Password salah")
    }
}
