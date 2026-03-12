package com.example.myapplication

import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.runBlocking

suspend fun main() {

    val tasksUseCase = GetTasksUseCaseBuilder.build()

    tasksUseCase.invoke().collect{
        println(it)
    }

}