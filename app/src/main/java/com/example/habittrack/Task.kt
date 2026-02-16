package com.example.habittrack

import java.io.Serializable

data class Task(
    var title: String,
    var done: Boolean = false
) : Serializable