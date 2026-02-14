package com.project.todo.Data.Entity.bookmarknews

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bookmarked_news")
data class BookmarkedNews(
    @PrimaryKey
    val url: String,
    val title: String,
    val image: String?,
    val category: String?,
    val publishedDate: String,

    val summary: String?,
    val text: String?
)

