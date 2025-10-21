package com.ppiflutter.mynotes.model

import android.os.Parcelable
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize

private const val TABLE_MY_TASKS = "my_tasks"

private const val COLUMN_TASK_TITLE = "task_title"

private const val COLUMN_TASK_BODY = "task_body"

@Parcelize
@Entity(tableName = TABLE_MY_TASKS)
data class TaskModel(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    @ColumnInfo(name = COLUMN_TASK_TITLE) val title: String = "",
    @ColumnInfo(name = COLUMN_TASK_BODY) val body: String = "",
) : Parcelable {
    fun valid() = !title.isBlank() || !body.isBlank()
}