package com.ppiflutter.mynotes.model

import android.os.Parcelable
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize

@Parcelize
@Entity(tableName = "my_tasks")
data class TaskModel(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    @ColumnInfo(name = "task_title") val title: String = "",
    @ColumnInfo(name = "task_body") val body: String = "",
) : Parcelable {

    fun valid() = !title.isBlank() || !body.isBlank()
}