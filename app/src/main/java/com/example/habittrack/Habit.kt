package com.example.habittrack

import java.io.Serializable

data class Habit(
    var title: String,
    var done: Boolean = false,
    var progress: Int = 0,
    val tasks: MutableList<Task> = mutableListOf()  // Nouveau : liste de tâches
) : Serializable