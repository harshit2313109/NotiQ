package com.project.todo.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.project.todo.Data.Entity.todo.TaskCategory
import com.project.todo.Data.Entity.todo.detail_model
import com.project.todo.Data.Repository.DetailRepository
import com.project.todo.Data.database.TodoDatabase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate

class DetailViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = TodoDatabase
        .getDatabase(application)
        .detailDao()

    private val repository = DetailRepository(dao)


    private val _selectedDate =
        MutableStateFlow(LocalDate.now())

    val selectedDate: StateFlow<LocalDate> = _selectedDate

    val tasksForDate =
        _selectedDate.flatMapLatest { date ->
            repository.getTasksByDate(date)
        }.stateIn(
            viewModelScope,
            kotlinx.coroutines.flow.SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    fun addTask(
        title: String,
        description: String,
        date: LocalDate,
        category: TaskCategory
    ) {
        viewModelScope.launch {
            repository.insert(
                detail_model(
                    title = title,
                    description = description,
                    date = date,
                    category = category
                )
            )
        }
    }

    // ---------------- Delete ----------------
    fun deleteTask(task: detail_model) {
        viewModelScope.launch {
            repository.delete(task)
        }
    }

    // ---------------- Update ----------------
    fun updateTask(task: detail_model) {
        viewModelScope.launch {
            repository.update(task)
        }
    }

    // ---------------- Date Controls ----------------
    fun loadYesterday() {
        _selectedDate.value =
            _selectedDate.value.minusDays(1)
    }

    fun loadToday() {
        _selectedDate.value = LocalDate.now()
    }

    fun setSelectedDate(date: LocalDate) {
        _selectedDate.value = date
    }
}
