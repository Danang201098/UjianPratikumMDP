package com.example.mdpbooks.vm

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.mdpbooks.data.local.BookEntity
import com.example.mdpbooks.data.repo.BookRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class BookViewModel(app: Application): AndroidViewModel(app) {
    private val repo = BookRepository(app.applicationContext)

    private val _books = MutableStateFlow<List<BookEntity>>(emptyList())
    val books: StateFlow<List<BookEntity>> = _books

    private val _message = MutableStateFlow<String?>(null)
    val message: StateFlow<String?> = _message

    init { refresh() }

    fun refresh() {
        viewModelScope.launch { _books.value = repo.list() }
    }

    fun save(id: Long?, title: String, author: String, year: Int?, desc: String) {
        viewModelScope.launch {
            val book = BookEntity(
                id = id ?: 0,
                title = title, author = author, year = year ?: 0, description = desc
            )
            repo.upsert(book)
            _message.value = "Tersimpan"
            refresh()
        }
    }

    fun delete(book: BookEntity) {
        viewModelScope.launch {
            repo.delete(book)
            _message.value = "Terhapus"
            refresh()
        }
    }
}
