package com.ppiflutter.mynotes.ui.screen

import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import com.ppiflutter.mynotes.R
import com.ppiflutter.mynotes.databinding.FragmentDetailBinding
import com.ppiflutter.mynotes.model.TaskModel

class DetailFragment : BaseFragment<FragmentDetailBinding>() {

    companion object {
        private const val KEY_TASK_MODEL = "taskModel"
        private const val DEPRECATED = "DEPRECATION"
    }

    override fun bindView(
        inflater: LayoutInflater,
        container: ViewGroup?
    ) = FragmentDetailBinding.inflate(inflater, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val task = getTask()
        if (task.valid()) {
            binding.run {
                edtDetailTitle.setText(task.title.ifBlank { "" })
                edtDetailBody.setText(task.body.ifBlank { "" })
            }
        }

        configureMenu()
    }

    private fun configureMenu() {
        binding.toolbarTask.run {
            inflateMenu(R.menu.menu_detail)
            setOnMenuItemClickListener {
                when (it.itemId) {
                    R.id.menu_item_save_task -> {
                        handleClick()
                    }

                    else -> false
                }
            }
        }
    }

    private fun handleClick(): Boolean {
        val task = TaskModel(
            title = binding.edtDetailTitle.text.toString(),
            body = binding.edtDetailBody.text.toString()
        )
        if (task.valid()) {
            viewModel.save(task)
            findNavController().popBackStack()
        } else {
            Toast.makeText(
                requireContext(),
                getString(R.string.invalid_task_toast_message),
                Toast.LENGTH_SHORT
            ).show()
        }
        return true
    }

    private fun getTask(): TaskModel {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            arguments?.getParcelable(KEY_TASK_MODEL, TaskModel::class.java)
        } else {
            @Suppress(DEPRECATED)
            arguments?.getParcelable(KEY_TASK_MODEL)
        } ?: TaskModel()
    }
}