package com.example.myapplication.domain.contracts.usecases

import com.example.myapplication.domain.contracts.repository.TaskRepositoryInterFace
import com.example.myapplication.domain.models.TaskDN
import kotlinx.coroutines.flow.Flow

class GetTasksUseCase(
    private val taskRepository: TaskRepositoryInterFace
) : GetTasksUseCaseInterface{
    override fun invoke(): Flow<List<TaskDN>> {
        return taskRepository.getTasks()
    }

}