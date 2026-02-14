package com.project.todo.ui.viewmodel

import android.app.Application
import androidx.lifecycle.*
import com.project.todo.Data.Repository.BookmarkRepository
import com.project.todo.Data.database.TodoDatabase
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class BookmarkViewModel(application: Application) : AndroidViewModel(application) {

    private val bookmarkDao =
        TodoDatabase.getDatabase(application).bookmarkDao()

    private val repository = BookmarkRepository(bookmarkDao)

    // 🔹 selected date (default = today)

    fun resetToToday() {
        _selectedDate.value = LocalDate.now()
    }

    private val _selectedDate =
        MutableLiveData(LocalDate.now())

    val selectedDate: LiveData<LocalDate> = _selectedDate

    fun setDate(date: LocalDate) {
        _selectedDate.value = date
    }

    fun moveToPreviousDay() {
        _selectedDate.value = _selectedDate.value?.minusDays(1)
    }

    fun moveToNextDay() {
        _selectedDate.value = _selectedDate.value?.plusDays(1)
    }


    val bookmarks: LiveData<List<com.project.todo.Data.Entity.bookmarknews.BookmarkedNews>> =
        _selectedDate.switchMap { date ->

            val formatter =
                DateTimeFormatter.ofPattern("yyyy-MM-dd")

            repository.getAllBookmarks()
                .map { list ->
                    list.filter {
                        it.publishedDate.startsWith(
                            date.format(formatter)
                        )
                    }
                }
                .asLiveData()
        }

    fun removeBookmark(url: String) {
        viewModelScope.launch {
            repository.removeBookmark(url)
        }
    }
}
