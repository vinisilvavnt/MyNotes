package com.ppiflutter.mynotes.ui.screen

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.viewbinding.ViewBinding
import com.ppiflutter.mynotes.ui.MainActivity
import com.ppiflutter.mynotes.ui.viewmodel.TaskViewModel

abstract class BaseFragment<B : ViewBinding> : Fragment() {

    private var _binding: B? = null
    protected val binding: B get() = _binding!!
    protected val viewModel: TaskViewModel by lazy {
        val mainActivity = requireActivity() as MainActivity
        mainActivity.viewModel
    }

    abstract fun bindView(
        inflater: LayoutInflater,
        container: ViewGroup?,
    ): B

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = bindView(inflater, container)
        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}