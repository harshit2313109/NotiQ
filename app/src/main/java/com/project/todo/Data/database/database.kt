package com.project.todo.Data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.project.todo.Data.Dao.BookmarkDao
import com.project.todo.Data.Dao.DetailDao
import com.project.todo.Data.Entity.todo.detail_model
import com.project.todo.Data.converters.Converters
import com.project.todo.Data.Entity.bookmarknews.BookmarkedNews


@Database(
    entities = [
        detail_model::class,
        BookmarkedNews::class
    ],
    version = 4, //
    exportSchema = false
)

@TypeConverters(Converters::class) // 🔥 register converters
abstract class TodoDatabase : RoomDatabase() {

    abstract fun detailDao(): DetailDao

    abstract fun bookmarkDao(): BookmarkDao

    companion object {

        @Volatile
        private var INSTANCE: TodoDatabase? = null

        fun getDatabase(context: Context): TodoDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    TodoDatabase::class.java,
                    "todo_db"
                )
                    // 🔥 DEV SAFE (remove later in prod)
                    .fallbackToDestructiveMigration()
                    .build()

                INSTANCE = instance
                instance
            }
        }
    }
}
