package com.example.bookapp.domain.usecase

import com.example.bookapp.domain.model.ReadingStatus
import com.example.bookapp.domain.repository.BookRepository
import javax.inject.Inject

class UpdateReadingStatusUseCase @Inject constructor (
    private val repository: BookRepository
){
    suspend operator fun invoke(bookId: String, newStatus: ReadingStatus) {
        repository.updateStatus(bookId, newStatus)
    }
}