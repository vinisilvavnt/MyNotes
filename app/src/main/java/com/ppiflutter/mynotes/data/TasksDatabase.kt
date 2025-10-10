package com.ppiflutter.mynotes.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.ppiflutter.mynotes.model.TaskModel
import kotlin.concurrent.Volatile

@Database(
    entities = [
        TaskModel::class,
    ],
    version = 1,
    exportSchema = true
)
abstract class TasksDatabase : RoomDatabase() {
    abstract fun getTaskDao(): TasksDao

    companion object {
        @Volatile
        private var INSTANCE: TasksDatabase? = null

        fun getInstance(context: Context): TasksDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    TasksDatabase::class.java,
                    "tasks_data"
                ).build()
            }
        }
    }
}