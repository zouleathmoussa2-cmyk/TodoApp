package com.example.todoapp.ui

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.todoapp.R
import com.example.todoapp.data.TaskRepository
import com.example.todoapp.model.Status
import com.example.todoapp.utils.DateFormatter
import java.util.Calendar

// Sert à la fois pour AJOUTER (pas d'id) et MODIFIER (task_id reçu en extra)
class TaskFormActivity : AppCompatActivity() {

    private lateinit var editTitle: EditText
    private lateinit var editDescription: EditText
    private lateinit var btnPickDate: Button
    private lateinit var spinnerStatus: Spinner

    private val calendar = Calendar.getInstance()
    private var editingId = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_task_form)

        editTitle = findViewById(R.id.editTitle)
        editDescription = findViewById(R.id.editDescription)
        btnPickDate = findViewById(R.id.btnPickDate)
        spinnerStatus = findViewById(R.id.spinnerStatus)

        // Remplit le Spinner avec les statuts
        val labels = Status.values().map { it.label }
        spinnerStatus.adapter =
            ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, labels)

        // Mode modification : on pré-remplit les champs
        editingId = intent.getIntExtra("task_id", -1)
        if (editingId != -1) {
            TaskRepository.getById(editingId)?.let { task ->
                editTitle.setText(task.title)
                editDescription.setText(task.description)
                calendar.timeInMillis = task.endDate
                spinnerStatus.setSelection(task.status.ordinal)
            }
        }
        updateDateButton()

        btnPickDate.setOnClickListener { pickDateAndTime() }
        findViewById<Button>(R.id.btnSave).setOnClickListener { save() }
        findViewById<Button>(R.id.btnCancel).setOnClickListener { finish() }
    }

    private fun pickDateAndTime() {
        DatePickerDialog(this, { _, year, month, day ->
            calendar.set(year, month, day)
            TimePickerDialog(this, { _, hour, minute ->
                calendar.set(Calendar.HOUR_OF_DAY, hour)
                calendar.set(Calendar.MINUTE, minute)
                updateDateButton()
            }, calendar.get(Calendar.HOUR_OF_DAY), calendar.get(Calendar.MINUTE), true).show()
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show()
    }

    private fun updateDateButton() {
        btnPickDate.text = DateFormatter.format(calendar.timeInMillis)
    }

    private fun save() {
        val title = editTitle.text.toString().trim()
        if (title.isEmpty()) {
            editTitle.error = "Le titre est obligatoire"
            return
        }
        val description = editDescription.text.toString().trim()
        val status = Status.values()[spinnerStatus.selectedItemPosition]

        if (editingId == -1) {
            TaskRepository.add(title, description, calendar.timeInMillis, status)
        } else {
            TaskRepository.getById(editingId)?.let { task ->
                task.title = title
                task.description = description
                task.endDate = calendar.timeInMillis
                task.status = status
                TaskRepository.update(task)
            }
        }
        Toast.makeText(this, "Tâche enregistrée", Toast.LENGTH_SHORT).show()
        finish()
    }
}
