package com.example.todoapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.todoapp.data.TaskRepository
import com.example.todoapp.ui.TaskAdapter
import com.example.todoapp.ui.TaskDetailActivity
import com.example.todoapp.ui.TaskFormActivity

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: TaskAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recycler = findViewById<RecyclerView>(R.id.recyclerTasks)
        val btnAdd = findViewById<Button>(R.id.btnAdd)

        adapter = TaskAdapter(
            TaskRepository.getAll(),
            onClick = { task ->
                val intent = Intent(this, TaskDetailActivity::class.java)
                intent.putExtra("task_id", task.id)
                startActivity(intent)
            },
            onToggle = { task ->
                TaskRepository.toggleDone(task.id)   // 1) change le statut
                refresh()                            // 2) recharge la liste
            },
            onDelete = { task ->
                TaskRepository.delete(task.id)
                refresh()
            }
        )
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter

        btnAdd.setOnClickListener {
            startActivity(Intent(this, TaskFormActivity::class.java))
        }
    }

    // Quand on revient d'un autre écran, on recharge la liste
    override fun onResume() {
        super.onResume()
        refresh()
    }

    private fun refresh() {
        adapter.submit(TaskRepository.getAll())
    }
}
