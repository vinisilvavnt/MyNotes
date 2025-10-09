package com.ppiflutter.mynotes.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class TaskModel(
    val title: String = "",
    val body: String = "",
) : Parcelable {

    fun valid() = !title.isBlank() || !body.isBlank()
}