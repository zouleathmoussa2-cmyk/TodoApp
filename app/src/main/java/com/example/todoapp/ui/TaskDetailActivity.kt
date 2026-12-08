package com.example.todoapp.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.todoapp.R
import com.example.todoapp.data.TaskRepository
import com.example.todoapp.utils.DateFormatter

class TaskDetailActivity : AppCompatActivity() {

    private var taskId = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_task_detail)

        taskId = intent.getIntExtra("task_id", -1)

        findViewById<Button>(R.id.btnEdit).setOnClickListener {
            val intent = Intent(this, TaskFormActivity::class.java)
            intent.putExtra("task_id", taskId)
            startActivity(intent)
        }
        findViewById<Button>(R.id.btnBack).setOnClickListener { finish() }
    }

    override fun onResume() {
        super.onResume()
        val task = TaskRepository.getById(taskId)
        if (task == null) {
            finish()
            return
        }
        findViewById<TextView>(R.id.detailTitle).text = task.title
        findViewById<TextView>(R.id.detailDate).text = DateFormatter.format(task.endDate)
        findViewById<TextView>(R.id.detailStatus).text = task.status.label
        findViewById<TextView>(R.id.detailDescription).text = task.description
    }
}
