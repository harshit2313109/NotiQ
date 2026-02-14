package com.project.todo.Data.Dao

import androidx.room.*
import com.project.todo.Data.Entity.todo.detail_model
import kotlinx.coroutines.flow.Flow

@Dao
interface DetailDao {

    @Insert
    suspend fun insertTask(task: detail_model)

    @Update
    suspend fun updateTask(task: detail_model)

    @Delete
    suspend fun deleteTask(task: detail_model)

    @Query("SELECT * FROM todo_table ORDER BY id DESC")
    fun getAllTasks(): Flow<List<detail_model>>

    @Query("SELECT * FROM todo_table WHERE date = :date ORDER BY id DESC")
    fun getTasksByDate(date: String): Flow<List<detail_model>>

}
