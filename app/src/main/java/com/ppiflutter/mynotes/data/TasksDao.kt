package com.ppiflutter.mynotes.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.ppiflutter.mynotes.model.TaskModel

@Dao
interface TasksDao {

    @Query(QUERY_SELECT_ALL)
    suspend fun listAll(): List<TaskModel>

    @Insert
    suspend fun save(taskModel: TaskModel)

    companion object {
        private const val QUERY_SELECT_ALL = "SELECT * FROM my_tasks"
    }
}