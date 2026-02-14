package com.project.todo.Data.Repository

import com.project.todo.Data.Dao.BookmarkDao
import com.project.todo.Data.Entity.bookmarknews.BookmarkedNews
import kotlinx.coroutines.flow.Flow

class BookmarkRepository(private val dao: BookmarkDao) {

    fun getAllBookmarks() = dao.getAllBookmarks()

    suspend fun addBookmark(news: BookmarkedNews) {
        dao.insert(news)
    }

    suspend fun removeBookmark(url: String) {
        dao.delete(url)
    }

    suspend fun isBookmarked(url: String): Boolean {
        return dao.isBookmarked(url)
    }
}

