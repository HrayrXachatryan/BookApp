package com.example.bookapp.data.remote

import retrofit2.http.Query
import retrofit2.http.GET
import retrofit2.http.Path


interface GoogleBooksApi {
    @GET("books/v1/volumes")
    suspend fun searchBooks(
        @Query("q") query: String,
        @Query("maxResults") maxResults: Int = 20
    ): GoogleBooksResponse

    @GET("books/v1/volumes/{id}")
    suspend fun getBookById(
        @Path("id") bookId: String
    ): VolumeDto
}



data class GoogleBooksResponse(
    val items: List<VolumeDto>?
)

data class VolumeDto(
    val id: String,
    val volumeInfo: VolumeInfoDto
)

data class VolumeInfoDto(
    val title: String?,
    val authors: List<String>?,
    val description: String?,
    val pageCount: Int?,
    val publishedDate: String?,
    val imageLinks: ImageLinksDto?
)

data class ImageLinksDto(
    val thumbnail: String?
)
