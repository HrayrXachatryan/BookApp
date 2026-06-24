package com.example.bookapp.domain.repository

import com.example.bookapp.domain.model.Book
import com.example.bookapp.domain.model.ReadingStatus
import kotlinx.coroutines.flow.Flow

interface BookRepository {

    suspend fun searchBooks(query: String) : Result<List<Book>>

    fun getLibraryBooks(): Flow<List<Book>>

    fun getBooksByStatus(status: ReadingStatus): Flow<List<Book>>

    suspend fun addToLibrary(book: Book, status: ReadingStatus)

    suspend fun updateStatus(bookId: String, status: ReadingStatus)

    suspend fun updateProgress(bookId: String, currentPage: Int)

    suspend fun removeFromLibrary(bookId: String)

    suspend fun getBookById(bookId: String): Book?

}