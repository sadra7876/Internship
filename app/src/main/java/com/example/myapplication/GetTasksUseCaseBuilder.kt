package com.example.myapplication

import com.example.myapplication.domain.contracts.repository.TaskRepositoryInterFace
import com.example.myapplication.domain.contracts.usecases.GetTasksUseCase
import com.example.myapplication.domain.contracts.usecases.GetTasksUseCaseInterface
import com.example.myapplication.infrastructure.repository.TaskRepository


class GetTasksUseCaseBuilder {

    companion object {
        fun build(): GetTasksUseCaseInterface {
            val repository: TaskRepositoryInterFace = TaskRepository()
            return GetTasksUseCase(repository)
        }
    }

}