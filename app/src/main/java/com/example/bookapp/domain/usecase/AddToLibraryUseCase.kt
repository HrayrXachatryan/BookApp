package com.example.bookapp.domain.usecase

import com.example.bookapp.domain.model.Book
import com.example.bookapp.domain.model.ReadingStatus
import com.example.bookapp.domain.repository.BookRepository
import javax.inject.Inject

class AddToLibraryUseCase @Inject constructor(
    private val repository: BookRepository
)  {
    suspend operator fun invoke(book: Book, status: ReadingStatus = ReadingStatus.TO_READ) {
        repository.addToLibrary(book, status)
    }
}