package com.example.myapplication.infrastructure.DB

import com.example.myapplication.domain.models.TaskPriority
import com.example.myapplication.domain.models.TaskTypeDN
import com.example.myapplication.infrastructure.models.TaskEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

object DB {

    private val tasks = MutableStateFlow<MutableList<TaskEntity>>(
        mutableListOf(
            TaskEntity(
                id = 1,
                title = "teach coroutine",
                description = "teach coroutine",
                priority = TaskPriority.HIGH,
                type = TaskTypeDN.TeachDN("Saeed")
            ),
            TaskEntity(
                id = 2,
                title = "Study Kotlin",
                description = "read flow",
                priority = TaskPriority.MEDIUM,
                type = TaskTypeDN.ReadDN(2, 35)
            ),
            TaskEntity(
                id = 3,
                title = "Learn OOP",
                description = "learn oop",
                priority = TaskPriority.LOW,
                type = TaskTypeDN.LearnDN("Sadra")
            )
        )
    )

    fun getTasks(): StateFlow<List<TaskEntity>> {
        println("start get tasks")
        return tasks
    }

    fun getTask(id : Int): StateFlow<TaskEntity?> = tasks.map {
        it.find {
            it.id == id
            }
        }.stateIn(
        scope = CoroutineScope(Dispatchers.Default),
        started = SharingStarted.Lazily,
        initialValue = tasks.value.find { it.id == id }
    )

    fun addTask(task: TaskEntity) {
        val newId = (tasks.value.maxOfOrNull { it.id } ?: 0) + 1
        val newTask = task.copy(id = newId)
        tasks.value.add(newTask)
    }
}