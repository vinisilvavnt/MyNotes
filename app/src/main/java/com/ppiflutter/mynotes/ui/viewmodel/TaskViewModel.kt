package com.ppiflutter.mynotes.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.ppiflutter.mynotes.data.TasksDao
import com.ppiflutter.mynotes.model.TaskModel
import kotlinx.coroutines.launch

class TaskViewModel(private val tasksDao: TasksDao) : ViewModel() {

    private var _tasks = MutableLiveData<List<TaskModel>>()
    val tasks: LiveData<List<TaskModel>> get() = _tasks

    fun loadTasks() {
        viewModelScope.launch { _tasks.value = tasksDao.listAll() }
    }

    fun save(task: TaskModel) {
        viewModelScope.launch {
            tasksDao.save(task)
            _tasks.value = _tasks.value.orEmpty() + task
        }
    }

    class TaskViewModelFactory(private val tasksDao: TasksDao) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(TaskViewModel::class.java)) {
                return TaskViewModel(tasksDao) as T
            }
            return super.create(modelClass)
        }
    }
}