package com.example.bookapp.domain.usecase

import com.example.bookapp.domain.model.Book
import com.example.bookapp.domain.repository.BookRepository
import javax.inject.Inject


class SearchBooksUseCase @Inject constructor(
    private val repository: BookRepository
){
    suspend operator fun invoke(query: String): Result<List<Book>> {
        if (query.isBlank()){
            return Result.success(emptyList())
        }
        return  repository.searchBooks(query.trim())
    }
}