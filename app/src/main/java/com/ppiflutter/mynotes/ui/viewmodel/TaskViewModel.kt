package com.ppiflutter.mynotes.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.ppiflutter.mynotes.model.TaskModel
import com.ppiflutter.mynotes.model.getSampleTasks

class TaskViewModel : ViewModel() {

    private var _tasks = MutableLiveData<List<TaskModel>>()
    val tasks: LiveData<List<TaskModel>> get() = _tasks

    fun loadTasks() {
        _tasks.value = getSampleTasks()
    }

    fun save(task: TaskModel) {
        _tasks.value = _tasks.value.orEmpty() + task
    }
}