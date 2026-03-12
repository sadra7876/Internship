package com.example.myapplication.domain.contracts.repository

import com.example.myapplication.domain.models.TaskDN
import kotlinx.coroutines.flow.Flow

interface TaskRepositoryInterFace {
     fun getTasks(): Flow<List<TaskDN>>

//     fun getTask( id : Int ) : Flow<TaskDN?>
}