package com.example.bookapp.domain.model

import androidx.compose.runtime.Immutable

enum class ReadingStatus {
    TO_READ,
    READING,
    FINISHED
}

@Immutable
data class Book(
    val id: String,
    val title: String,
    val authors: List<String>,
    val description: String,
    val thumbnailUrl: String?,
    val pageCount: Int,
    val publishedDate: String,
    val status: ReadingStatus? = null,
    val currentPage: Int = 0
)
