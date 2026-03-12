package com.example.myapplication.infrastructure.repository

import android.util.Log
import com.example.myapplication.domain.contracts.repository.TaskRepositoryInterFace
import com.example.myapplication.domain.models.TaskDN
import com.example.myapplication.domain.models.TaskPriority
import com.example.myapplication.domain.models.TaskTypeDN
import com.example.myapplication.infrastructure.DB.DB
import com.example.myapplication.infrastructure.mappers.toTaskDN
import com.example.myapplication.infrastructure.models.TaskEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.supervisorScope

class TaskRepository : TaskRepositoryInterFace {
    override  fun getTasks(): Flow<List<TaskDN>>  =
        flow {
        supervisorScope {
            println("start repo")
//            simulate remote request
            val updateList = async {
                delay(5000)
                DB.addTask(TaskEntity(
                        id = 0,
                        title = "Learn android",
                        description = "learn android",
                        priority = TaskPriority.HIGH,
                        type = TaskTypeDN.LearnDN("Sadra")
                ))
            }

            DB.getTasks().map { it -> it.map { it.toTaskDN() } }.let { emitAll(it) }
            updateList.await()


        }
    }.catch { e ->
            Log.e("TaskRepository", "Flow error", e)
    }.flowOn(Dispatchers.IO)

//    override  fun getTask(id: Int): Flow<TaskDN?> {
//        TODO("Not yet implemented")
//    }
}