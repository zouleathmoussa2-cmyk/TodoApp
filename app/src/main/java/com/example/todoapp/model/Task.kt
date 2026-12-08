package com.example.todoapp.model

enum class Status(val label: String) {
    TODO("À faire"),
    IN_PROGRESS("En cours"),
    DONE("Terminé")
}

data class Task(
    val id: Int,
    var title: String,
    var description: String,
    var endDate: Long,      // date de fin en millisecondes
    var status: Status
)
