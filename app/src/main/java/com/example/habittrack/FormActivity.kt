package com.example.habittrack

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.*

class FormActivity : BaseActivity() {

    private lateinit var etTitle: EditText
    private lateinit var etTask: EditText
    private lateinit var btnAddTask: Button
    private lateinit var tvTasksList: TextView
    private lateinit var btnSave: Button

    private val tasks = mutableListOf<Task>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form)

        etTitle = findViewById(R.id.etTitle)
        etTask = findViewById(R.id.etTask)
        btnAddTask = findViewById(R.id.btnAddTask)
        tvTasksList = findViewById(R.id.tvTasksList)
        btnSave = findViewById(R.id.btnSave)

        btnAddTask.setOnClickListener {
            val taskTitle = etTask.text.toString().trim()
            if (taskTitle.isNotEmpty()) {
                tasks.add(Task(taskTitle))
                updateTasksDisplay()
                etTask.text.clear()
            } else {
                Toast.makeText(this, "Titre de tâche requis", Toast.LENGTH_SHORT).show()
            }
        }

        btnSave.setOnClickListener {
            val title = etTitle.text.toString().trim()
            if (title.isEmpty()) {
                Toast.makeText(this, "Titre d'habitude requis", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val newHabit = Habit(title, tasks = tasks.toMutableList())
            val resultIntent = Intent().apply {
                putExtra("newHabit", newHabit)
            }
            setResult(Activity.RESULT_OK, resultIntent)
            finish()
        }
    }

    private fun updateTasksDisplay() {
        tvTasksList.text = if (tasks.isEmpty()) "Tâches ajoutées : Aucune"
        else "Tâches ajoutées :\n" + tasks.joinToString("\n") { "- ${it.title}" }
    }
}

