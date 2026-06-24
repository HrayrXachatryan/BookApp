package com.example.bookapp.fake

import com.example.bookapp.domain.model.Book
import com.example.bookapp.domain.model.ReadingStatus
import com.example.bookapp.domain.repository.BookRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

class FakeBookRepository : BookRepository {

    var shouldReturnError = false

    private val libraryBooks = MutableStateFlow<List<Book>>(emptyList())

    val fakeBooks = listOf(
        Book(
            id = "1",
            title = "Clean Code",
            authors = listOf("Robert C. Martin"),
            description = "A handbook of agile software craftsmanship",
            thumbnailUrl = null,
            pageCount = 431,
            publishedDate = "2008"
        ),
        Book(
            id = "2",
            title = "The Pragmatic Programmer",
            authors = listOf("David Thomas", "Andrew Hunt"),
            description = "Your journey to mastery",
            thumbnailUrl = null,
            pageCount = 352,
            publishedDate = "1999"
        )
    )

    override suspend fun searchBooks(query: String): Result<List<Book>> {
        return if (shouldReturnError) {
            Result.failure(Exception("Network error"))
        } else {
            Result.success(fakeBooks)
        }
    }

    override fun getLibraryBooks(): Flow<List<Book>> = libraryBooks

    override fun getBooksByStatus(status: ReadingStatus): Flow<List<Book>> {
        return MutableStateFlow(
            libraryBooks.value.filter { it.status == status }
        )
    }

    override suspend fun addToLibrary(book: Book, status: ReadingStatus) {
        libraryBooks.value = libraryBooks.value + book.copy(status = status)
    }

    override suspend fun updateStatus(bookId: String, status: ReadingStatus) {
        libraryBooks.value = libraryBooks.value.map {
            if (it.id == bookId) it.copy(status = status) else it
        }
    }

    override suspend fun updateProgress(bookId: String, currentPage: Int) {
        libraryBooks.value = libraryBooks.value.map {
            if (it.id == bookId) it.copy(currentPage = currentPage) else it
        }
    }

    override suspend fun removeFromLibrary(bookId: String) {
        libraryBooks.value = libraryBooks.value.filter { it.id != bookId }
    }

    override suspend fun getBookById(bookId: String): Book? {
        return fakeBooks.find { it.id == bookId }
    }
}