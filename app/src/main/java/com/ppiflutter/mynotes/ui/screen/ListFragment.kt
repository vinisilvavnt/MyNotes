package com.ppiflutter.mynotes.ui.screen

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.ppiflutter.mynotes.databinding.FragmentListBinding
import com.ppiflutter.mynotes.model.TaskModel
import com.ppiflutter.mynotes.ui.TaskListAdapter
import kotlinx.coroutines.launch

class ListFragment : BaseFragment<FragmentListBinding>() {

    override fun bindView(
        inflater: LayoutInflater,
        container: ViewGroup?
    ) = FragmentListBinding.inflate(inflater, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val taskAdapter = TaskListAdapter(emptyList())
        configureList(taskAdapter)
        configureFab()
        loadTasks()
        observeTasks(taskAdapter)
    }

    private fun configureList(taskAdapter: TaskListAdapter) {
        binding.recyclerTaskList.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = taskAdapter
        }
    }

    private fun configureFab() {
        binding.fabAddNewTask.setOnClickListener {
            val action =
                ListFragmentDirections.actionListFragmentToDetailFragment(
                    taskModel = TaskModel()
                )
            findNavController().navigate(action)
        }
    }

    private fun loadTasks() {
        lifecycleScope.launch { viewModel.loadTasks() }
    }

    private fun observeTasks(taskAdapter: TaskListAdapter) {
        viewModel.tasks.observe(viewLifecycleOwner) { tasks ->
            taskAdapter.submitList(tasks)
        }
    }
}
