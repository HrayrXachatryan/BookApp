package com.example.bookapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.bookapp.domain.model.ReadingStatus

@Entity(tableName = "books")
data class BookEntity(
    @PrimaryKey val id: String,
    val title: String,
    val authors: String,
    val description: String,
    val thumbnailUrl: String?,
    val pageCount: Int,
    val publishedDate: String,
    val status: ReadingStatus,
    val currentPage: Int = 0
)

