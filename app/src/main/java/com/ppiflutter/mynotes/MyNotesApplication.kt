package com.ppiflutter.mynotes

import android.app.Application
import com.ppiflutter.mynotes.data.TasksDatabase

class MyNotesApplication : Application() {

    val appContainer = AppContainer(this)

    class AppContainer(private val appContext: Application) {
        val tasksDao by lazy {
            TasksDatabase.getInstance(appContext).getTaskDao()
        }
    }
}