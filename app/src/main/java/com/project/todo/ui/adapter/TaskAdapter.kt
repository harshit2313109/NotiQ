package com.project.todo.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.project.todo.Data.Entity.todo.detail_model
import com.project.todo.databinding.ItemBinding
import androidx.core.content.ContextCompat
import com.project.todo.Data.Entity.todo.TaskCategory


class TaskAdapter(
    private val onTaskCheckedChanged: (detail_model) -> Unit,
    private val onTaskDeleted: (detail_model) -> Unit,
    private val onTaskClicked: (detail_model) -> Unit
) : ListAdapter<detail_model, TaskAdapter.TaskViewHolder>(TaskDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val binding = ItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TaskViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val task = currentList[position]
        holder.bind(task)
    }

    inner class TaskViewHolder(
        private val binding: ItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(task: detail_model) {
            binding.apply {

                taskTitle.text = task.title
                taskDescription.text = task.description

                val color = ContextCompat.getColor(
                    root.context,
                    task.category.colorRes
                )

                taskCard.setCardBackgroundColor(color)


                /* avoid duplicate triggers */
                checkboxx.setOnCheckedChangeListener(null)
                checkboxx.isChecked = task.isCompleted

                checkboxx.setOnClickListener {
                    onTaskCheckedChanged(
                        task.copy(isCompleted = checkboxx.isChecked)
                    )
                }

                deleteButton.setOnClickListener {
                    onTaskDeleted(task)
                }

                editButton.setOnClickListener {
                    onTaskClicked(task)
                }
            }
        }
    }

    class TaskDiffCallback : DiffUtil.ItemCallback<detail_model>() {
        override fun areItemsTheSame(
            oldItem: detail_model,
            newItem: detail_model
        ): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(
            oldItem: detail_model,
            newItem: detail_model
        ): Boolean {
            return oldItem == newItem
        }
    }
}