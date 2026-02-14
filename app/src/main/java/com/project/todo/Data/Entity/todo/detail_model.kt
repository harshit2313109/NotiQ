package com.project.todo.Data.Entity.todo

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate

@Entity(tableName = "todo_table")
data class detail_model(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val title: String,
    val description: String,

    val isCompleted: Boolean = false,

    val date: LocalDate,

    val category: TaskCategory
)
