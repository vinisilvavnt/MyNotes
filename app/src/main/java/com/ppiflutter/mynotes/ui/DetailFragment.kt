package com.ppiflutter.mynotes.ui

import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.ppiflutter.mynotes.R
import com.ppiflutter.mynotes.databinding.FragmentDetailBinding
import com.ppiflutter.mynotes.model.TaskModel
import com.ppiflutter.mynotes.ui.viewmodel.TaskViewModel

class DetailFragment : Fragment() {

    private var _binding: FragmentDetailBinding? = null
    private val binding get() = _binding!!
    private val viewModel: TaskViewModel by lazy {
        val factory = (requireActivity() as MainActivity).viewModelFactory
        ViewModelProvider(requireActivity(), factory)[TaskViewModel::class.java]
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        var task = arguments
            ?.getParcelable("taskModel", TaskModel::class.java)
            ?: TaskModel()

        binding.toolbarTask.run {
            inflateMenu(R.menu.menu_detail)
            setOnMenuItemClickListener {
                when (it.itemId) {
                    R.id.menu_item_save_task -> {
                        task = task.copy(
                            title = binding.edtDetailTitle.text.toString(),
                            body = binding.edtDetailBody.text.toString()
                        )
                        if (task.valid()) {
                            viewModel.save(task)
                            findNavController().popBackStack()
                        } else {
                            Toast.makeText(
                                requireContext(),
                                "A valid task(with title or body) is required",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                        true
                    }

                    else -> false
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding.toolbarTask.menu.clear()
        _binding = null
    }
}