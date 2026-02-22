package com.route.todoc43.main.fragments.list_fragment.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.route.todoc43.database.entities.Task
import com.route.todoc43.databinding.ItemTaskBinding

class TasksAdapter(var tasks: List<Task>) : RecyclerView.Adapter<TasksAdapter.TasksViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): TasksViewHolder {
        val binding = ItemTaskBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return TasksViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: TasksViewHolder,
        position: Int
    ) {
        val task = tasks[position]
        holder.binding.itemTodoTitle.text = task.title
        holder.binding.itemTodoTime.text = task.description
    }

    override fun getItemCount(): Int = tasks.size


    class TasksViewHolder(val binding: ItemTaskBinding) : RecyclerView.ViewHolder(binding.root)
}