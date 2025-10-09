package com.ppiflutter.mynotes.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ppiflutter.mynotes.databinding.TaskListItemBinding
import com.ppiflutter.mynotes.model.TaskModel

class TaskListAdapter(private var tasks: List<TaskModel>) :
    RecyclerView.Adapter<TaskListAdapter.TaskViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val binding = TaskListItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TaskViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val task = tasks[position]
        holder.binding.run {
            taskTitle.text = task.title
            taskBody.text = task.body
        }
    }

    override fun getItemCount() = tasks.size

    fun addTask(task: TaskModel) {
        tasks += task
        notifyItemInserted(tasks.lastIndex)
    }

    fun submitList(newTasks: List<TaskModel>) {
        tasks = newTasks
        notifyDataSetChanged()
    }

    inner class TaskViewHolder(val binding: TaskListItemBinding) :
        RecyclerView.ViewHolder(binding.root)
}