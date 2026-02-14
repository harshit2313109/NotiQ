package com.project.todo.Data.converters


import android.os.Build
import androidx.annotation.RequiresApi
import androidx.room.TypeConverter
import com.project.todo.Data.Entity.todo.TaskCategory
import java.time.LocalDate

class Converters {

    @TypeConverter
    fun fromLocalDate(date: LocalDate): String {
        return date.toString() // yyyy-MM-dd
    }

    @TypeConverter
    fun toLocalDate(value: String): LocalDate {
        return LocalDate.parse(value)
    }

    @TypeConverter
    fun fromCategory(category: TaskCategory): String {
        return category.name
    }

    @TypeConverter
    fun toCategory(value: String): TaskCategory {
        return TaskCategory.valueOf(value)
    }
}
