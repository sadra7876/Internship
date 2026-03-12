package com.example.myapplication.domain.contracts.usecases

import com.example.myapplication.domain.models.TaskDN
import kotlinx.coroutines.flow.Flow

interface GetTasksUseCaseInterface {
     operator fun invoke() : Flow<List<TaskDN>>
}