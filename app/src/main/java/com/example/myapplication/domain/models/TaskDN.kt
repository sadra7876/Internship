package com.example.myapplication.domain.models

data class TaskDN (
    val id: Int,
    val title: String,
    val description: String,
    val priority: TaskPriority,
    val type: TaskTypeDN
)