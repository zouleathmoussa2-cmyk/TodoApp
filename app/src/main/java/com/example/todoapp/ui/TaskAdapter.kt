package com.example.todoapp.ui

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.todoapp.R
import com.example.todoapp.model.Status
import com.example.todoapp.model.Task
import com.example.todoapp.utils.DateFormatter

class TaskAdapter(
    private var tasks: List<Task>,
    private val onClick: (Task) -> Unit,
    private val onToggle: (Task) -> Unit,
    private val onDelete: (Task) -> Unit
) : RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {

    class TaskViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val check: CheckBox = view.findViewById(R.id.checkDone)
        val title: TextView = view.findViewById(R.id.textTitle)
        val date: TextView = view.findViewById(R.id.textDate)
        val delete: ImageButton = view.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_task, parent, false)
        return TaskViewHolder(view)
    }

    override fun getItemCount() = tasks.size

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val task = tasks[position]
        val done = task.status == Status.DONE

        holder.title.text = task.title
        holder.date.text = DateFormatter.format(task.endDate)
        holder.check.isChecked = done

        // Titre barré si la tâche est terminée
        holder.title.paintFlags = if (done)
            holder.title.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
        else
            holder.title.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()

        holder.itemView.setOnClickListener { onClick(task) }
        holder.check.setOnClickListener { onToggle(task) }
        holder.delete.setOnClickListener { onDelete(task) }
    }

    fun submit(newTasks: List<Task>) {
        tasks = newTasks
        notifyDataSetChanged()
    }
}
