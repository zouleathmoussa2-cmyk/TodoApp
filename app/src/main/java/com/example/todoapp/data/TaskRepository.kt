package com.example.todoapp.data

import com.example.todoapp.model.Status
import com.example.todoapp.model.Task

// Stockage en mémoire (simple pour le TP). Les données sont perdues à la fermeture de l'app.
object TaskRepository {
    private val tasks = mutableListOf<Task>()
    private var nextId = 1

    init {
        add("Titre 1", "Lorem ipsum", System.currentTimeMillis() + 86_400_000, Status.TODO)
        add("Titre 2", "Lorem ipsum", System.currentTimeMillis() + 172_800_000, Status.IN_PROGRESS)
    }

    fun getAll(): List<Task> = tasks.toList()

    fun getById(id: Int): Task? = tasks.find { it.id == id }

    fun add(title: String, description: String, endDate: Long, status: Status) {
        tasks.add(Task(nextId++, title, description, endDate, status))
    }

    fun update(task: Task) {
        val index = tasks.indexOfFirst { it.id == task.id }
        if (index != -1) tasks[index] = task
    }

    fun delete(id: Int) {
        tasks.removeAll { it.id == id }
    }

    // Flux de mise à jour du statut via la case à cocher : DONE <-> TODO
    fun toggleDone(id: Int) {
        getById(id)?.let { task ->
            task.status = if (task.status == Status.DONE) Status.TODO else Status.DONE
            update(task)
        }
    }
}
