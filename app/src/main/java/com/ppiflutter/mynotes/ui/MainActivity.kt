package com.ppiflutter.mynotes.ui

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import com.ppiflutter.mynotes.MyNotesApplication
import com.ppiflutter.mynotes.databinding.ActivityMainBinding
import com.ppiflutter.mynotes.ui.viewmodel.TaskViewModel
import com.ppiflutter.mynotes.ui.viewmodel.TaskViewModel.TaskViewModelFactory

class MainActivity : AppCompatActivity() {

    val viewModel: TaskViewModel by lazy {
        val app = application as MyNotesApplication
        val factory = TaskViewModelFactory(app.appContainer.tasksDao)
        ViewModelProvider(this, factory)[TaskViewModel::class.java]
    }

    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        enableEdgeToEdge()
        applyInsets()

        navController =
            (supportFragmentManager.findFragmentById(binding.navHostFragmentContainer.id) as NavHostFragment).run { navController }
    }

    override fun onSupportNavigateUp() = navController.navigateUp() || super.onSupportNavigateUp()

    private fun applyInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
