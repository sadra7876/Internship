package com.example.myapplication

import kotlinx.coroutines.flow.onEach

suspend fun main() {

    val tasksUseCase = GetTasksUseCaseBuilder.build()

    tasksUseCase.invoke().onEach {
        println(it)
    }

}