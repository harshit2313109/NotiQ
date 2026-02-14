package com.project.todo.Data.Repository

import com.project.todo.Data.Dao.DetailDao
import com.project.todo.Data.Entity.todo.detail_model
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

class DetailRepository(private val dao: DetailDao) {

    val allTasks: Flow<List<detail_model>> =
        dao.getAllTasks()

    fun getTasksByDate(date: LocalDate): Flow<List<detail_model>> {
        return dao.getTasksByDate(date.toString())
    }

    suspend fun insert(task: detail_model) {
        dao.insertTask(task)
    }

    suspend fun update(task: detail_model) {
        dao.updateTask(task)
    }

    suspend fun delete(task: detail_model) {
        dao.deleteTask(task)
    }
}
