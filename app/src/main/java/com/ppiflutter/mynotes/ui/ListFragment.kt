package com.ppiflutter.mynotes.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.ppiflutter.mynotes.databinding.FragmentListBinding
import com.ppiflutter.mynotes.model.TaskModel
import com.ppiflutter.mynotes.ui.viewmodel.TaskViewModel

class ListFragment : Fragment() {

    private var _binding: FragmentListBinding? = null
    private val binding get() = _binding!!
    private val viewModel by activityViewModels<TaskViewModel>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val taskAdapter = TaskListAdapter(emptyList())
        binding.recyclerTaskList.apply {
            layoutManager = androidx.recyclerview.widget.LinearLayoutManager(context)
            adapter = taskAdapter
        }

        binding.fabAddNewTask.setOnClickListener {
            val action =
                ListFragmentDirections.actionListFragmentToDetailFragment(
                    taskModel = TaskModel()
                )
            findNavController().navigate(action)
        }

        viewModel.tasks.observe(viewLifecycleOwner) { tasks ->
            taskAdapter.submitList(tasks)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
