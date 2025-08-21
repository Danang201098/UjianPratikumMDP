package com.example.mdpbooks.data.repo

import android.content.Context
import com.example.mdpbooks.data.local.AppDatabase
import com.example.mdpbooks.data.local.BookEntity

class BookRepository(context: Context) {
    private val db = AppDatabase.get(context)
    private val dao = db.bookDao()

    suspend fun list() = dao.getAll()
    suspend fun get(id: Long) = dao.getById(id)
    suspend fun upsert(book: BookEntity) = dao.upsert(book)
    suspend fun delete(book: BookEntity) = dao.delete(book)
}
