package com.project.todo.ui.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.*
import com.project.todo.Data.Entity.bookmarknews.BookmarkedNews
import com.project.todo.Data.Entity.news.New
import com.project.todo.Data.Repository.BookmarkRepository
import com.project.todo.Data.Repository.NewsRepository
import com.project.todo.Data.database.TodoDatabase
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import retrofit2.HttpException

class NewsViewModel(application: Application) : AndroidViewModel(application) {

    private val newsRepository = NewsRepository()

    private val _news = MutableLiveData<List<New>>()
    val news: LiveData<List<New>> = _news

    private val _quotaExceeded = MutableLiveData(false)
    val quotaExceeded: LiveData<Boolean> = _quotaExceeded
    fun fetchNewsByCategory(category: String?) {
        viewModelScope.launch {
            try {
                _quotaExceeded.value = false  // reset before call

                val response = newsRepository.getIndianNews(category)
                _news.value = response.news

            } catch (e: HttpException) {

                if (e.code() == 402) {
                    _quotaExceeded.value = true
                }

            } catch (e: Exception) {
                Log.e("NEWS_API", e.message.toString())
            }
        }
    }
    private val bookmarkDao =
        TodoDatabase.getDatabase(application).bookmarkDao()

    private val bookmarkRepo = BookmarkRepository(bookmarkDao)


    val bookmarkedUrls: LiveData<Set<String>> =
        bookmarkRepo.getAllBookmarks()
            .map { list -> list.map { it.url }.toSet() }
            .asLiveData()

    fun toggleBookmark(news: New) {
        viewModelScope.launch {
            val isSaved = bookmarkRepo.isBookmarked(news.url)

            if (isSaved) {
                bookmarkRepo.removeBookmark(news.url)
            } else {
                bookmarkRepo.addBookmark(
                    BookmarkedNews(
                        url = news.url,
                        title = news.title ,
                        image = news.image ?: "no image available",
                        category = news.category ?: "News",
                        publishedDate = news.publish_date ?: "",
                        summary = news.summary ?:" ",   // ✅
                        text = news.text ?:" "          // ✅
                    )
                )
            }
        }
    }

}

