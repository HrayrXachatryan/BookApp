package com.example.bookapp.data.repository

import com.example.bookapp.data.local.BookDao
import com.example.bookapp.data.local.BookEntity
import com.example.bookapp.data.remote.GoogleBooksApi
import com.example.bookapp.data.remote.VolumeDto
import com.example.bookapp.domain.model.Book
import com.example.bookapp.domain.model.ReadingStatus
import com.example.bookapp.domain.repository.BookRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.io.IOException
import retrofit2.HttpException
import javax.inject.Inject

class BookRepositoryImpl @Inject constructor(
    private val api: GoogleBooksApi,
    private val dao: BookDao
): BookRepository {

    override suspend fun searchBooks (query: String): Result<List<Book>>{
        return try {
            val response = api.searchBooks(query)
            val books = response.items.orEmpty().mapNotNull{ it.toDomain() }
            Result.success(books)
        }catch (e: IOException) {
            // no internet / timeout
            Result.failure(e)
        } catch (e: HttpException) {
            // server returned 4xx/5xx
            Result.failure(e)
        }
    }

    override fun getLibraryBooks(): Flow<List<Book>> {
        return  dao.getAllBooks().map{entities -> entities.map { it.toDomain() }}
    }

    override fun getBooksByStatus(status: ReadingStatus): Flow<List<Book>> {
        return dao.getBooksByStatus(status).map { entities -> entities.map { it.toDomain() } }
    }

    override suspend fun addToLibrary(book: Book, status: ReadingStatus) {
        dao.insertBook(book.toEntity(status))
    }

    override suspend fun updateStatus(bookId: String, status: ReadingStatus) {
        dao.updateStatus(bookId, status)
    }

    override suspend fun updateProgress(bookId: String, currentPage: Int) {
        dao.updateProgress(bookId, currentPage)
    }

    override suspend fun removeFromLibrary(bookId: String) {
        dao.deleteBook(bookId)
    }

    override suspend fun getBookById(bookId: String): Book? {
        val localBook = dao.getBookById(bookId)
        if (localBook != null){
            return localBook.toDomain()
        }
        return try {
            val volumeDto = api.getBookById(bookId)
            volumeDto.toDomain()
        } catch (e: Exception) {
            null
        }
    }

}

private fun VolumeDto.toDomain(): Book? {
    val info = volumeInfo
    val title = info.title ?: return null // skip malformed entries with no title
    return Book(
        id = id,
        title = title,
        authors = info.authors.orEmpty(),
        description = info.description.orEmpty(),
        thumbnailUrl = info.imageLinks?.thumbnail,
        pageCount = info.pageCount ?: 0,
        publishedDate = info.publishedDate.orEmpty()
    )
}

private fun Book.toEntity(status: ReadingStatus): BookEntity = BookEntity(
    id = id,
    title = title,
    authors = authors.joinToString(", "),
    description = description,
    thumbnailUrl = thumbnailUrl,
    pageCount = pageCount,
    publishedDate = publishedDate,
    status = status,
    currentPage = currentPage
)

private fun BookEntity.toDomain(): Book = Book(
    id = id,
    title = title,
    authors = authors.split(", ").filter { it.isNotBlank() },
    description = description,
    thumbnailUrl = thumbnailUrl,
    pageCount = pageCount,
    publishedDate = publishedDate,
    status = status,
    currentPage = currentPage
)
