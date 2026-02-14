package com.project.todo.Data.Dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.project.todo.Data.Entity.bookmarknews.BookmarkedNews
import kotlinx.coroutines.flow.Flow

@Dao
interface BookmarkDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(news: BookmarkedNews)

    @Query("DELETE FROM bookmarked_news WHERE url = :url")
    suspend fun delete(url: String)

    @Query("SELECT * FROM bookmarked_news")
    fun getAllBookmarks(): Flow<List<BookmarkedNews>>

    @Query("SELECT EXISTS(SELECT 1 FROM bookmarked_news WHERE url = :url)")
    suspend fun isBookmarked(url: String): Boolean
}
