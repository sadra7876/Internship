package com.example.myapplication.infrastructure.models

import com.example.myapplication.domain.models.TaskPriority
import com.example.myapplication.domain.models.TaskTypeDN

data class TaskEntity (
    val id: Int,
    val title: String,
    val description: String,
    val priority: TaskPriority,
    val type: TaskTypeDN
)