package com.project.todo.ui.fragment

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.textfield.TextInputEditText
import com.project.todo.Data.Entity.todo.TaskCategory
import com.project.todo.Data.Entity.todo.detail_model
import com.project.todo.R
import com.project.todo.databinding.FragmentTodoBinding
import com.project.todo.ui.adapter.TaskAdapter
import com.project.todo.ui.viewmodel.DetailViewModel
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter

class TodoFragment : Fragment(R.layout.fragment_todo) {

    private var _binding: FragmentTodoBinding? = null
    private val binding get() = _binding!!

    private val viewModel: DetailViewModel by viewModels()
    private lateinit var taskAdapter: TaskAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentTodoBinding.bind(view)


        setupRecyclerView()
        setupObservers()
        setupClickListeners()
    }

    private fun setupRecyclerView() {
        taskAdapter = TaskAdapter(
            onTaskCheckedChanged = { viewModel.updateTask(it) },
            onTaskDeleted = { viewModel.deleteTask(it) },
            onTaskClicked = { showAddTaskDialog(it) }
        )

        binding.tasksRecyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = taskAdapter
        }
    }


    private fun setupObservers() {


        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.tasksForDate.collect { tasks ->
                taskAdapter.submitList(tasks)
            }
        }


        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.selectedDate.collect { date ->
                binding.btnToday.text =
                    date.format(
                        DateTimeFormatter.ofPattern("EEE, dd MMM yyyy")
                    )

                val today = LocalDate.now(ZoneId.systemDefault())
                val isPastDate = date.isBefore(today)

                binding.floatingActionButton.visibility =
                    if (isPastDate) View.GONE else View.VISIBLE
            }
        }

    }


    private fun setupClickListeners() {

        binding.floatingActionButton.setOnClickListener {
            showAddTaskDialog()
        }

        binding.btnYesterday.setOnClickListener {
            viewModel.loadYesterday()
        }

        binding.btnToday.setOnClickListener {
            viewModel.loadToday()
        }

        binding.btnCalendar.setOnClickListener {

            val currentDate = viewModel.selectedDate.value

            DatePickerDialog(
                requireContext(),
                { _, year, month, day ->
                    viewModel.setSelectedDate(
                        LocalDate.of(year, month + 1, day)
                    )
                },
                currentDate.year,
                currentDate.monthValue - 1,
                currentDate.dayOfMonth
            ).show()
        }
    }


    private fun showAddTaskDialog(task: detail_model? = null) {

        val dialogView = layoutInflater.inflate(R.layout.item_listing, null)

        val titleEdit =
            dialogView.findViewById<TextInputEditText>(R.id.taskTitle)
        val descriptionEdit =
            dialogView.findViewById<TextInputEditText>(R.id.taskDescription)
        val dateText =
            dialogView.findViewById<TextView>(R.id.tvSelectedDate)
        val categorySpinner =
            dialogView.findViewById<Spinner>(R.id.categorySpinner)

        val isEditMode = task != null


        var selectedDate = task?.date ?: viewModel.selectedDate.value

        fun updateDateText() {
            dateText.text =
                selectedDate.format(
                    DateTimeFormatter.ofPattern("EEE, dd MMM yyyy")
                )
        }
        updateDateText()

        dateText.setOnClickListener {
            DatePickerDialog(
                requireContext(),
                { _, year, month, day ->
                    selectedDate = LocalDate.of(year, month + 1, day)
                    updateDateText()
                },
                selectedDate.year,
                selectedDate.monthValue - 1,
                selectedDate.dayOfMonth
            ).show()
        }


        val categories = TaskCategory.entries.toTypedArray()

        val spinnerAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            categories.map { it.name }
        )
        spinnerAdapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )
        categorySpinner.adapter = spinnerAdapter


        val selectedIndex =
            categories.indexOf(task?.category ?: TaskCategory.PERSONAL)
        categorySpinner.setSelection(selectedIndex)


        if (isEditMode) {
            titleEdit.setText(task.title)
            descriptionEdit.setText(task.description)
        }


        AlertDialog.Builder(requireContext())
            .setTitle(if (isEditMode) "Edit Task" else "Add Task")
            .setView(dialogView)
            .setPositiveButton(if (isEditMode) "Update" else "Add") { _, _ ->

                val title = titleEdit.text.toString().trim()
                val description = descriptionEdit.text.toString().trim()
                val selectedCategory =
                    categories[categorySpinner.selectedItemPosition]

                if (title.isNotEmpty()) {
                    if (isEditMode) {
                        viewModel.updateTask(
                            task!!.copy(
                                title = title,
                                description = description,
                                date = selectedDate,
                                category = selectedCategory
                            )
                        )
                    } else {
                        viewModel.addTask(
                            title = title,
                            description = description,
                            date = selectedDate,
                            category = selectedCategory
                        )
                    }
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
