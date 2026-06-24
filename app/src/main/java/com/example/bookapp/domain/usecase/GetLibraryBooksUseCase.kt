package com.example.bookapp.domain.usecase

import com.example.bookapp.domain.model.Book
import com.example.bookapp.domain.model.ReadingStatus
import com.example.bookapp.domain.repository.BookRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetLibraryBooksUseCase @Inject constructor(
    private val repository: BookRepository
) {
    operator  fun invoke(status : ReadingStatus? = null): Flow<List<Book>>{
        return if (status == null){
            repository.getLibraryBooks()
        }else{
            repository.getBooksByStatus(status)
        }
    }
}