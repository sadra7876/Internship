package com.example.myapplication.infrastructure.mappers

import com.example.myapplication.domain.models.TaskDN
import com.example.myapplication.infrastructure.models.TaskEntity

fun TaskEntity.toTaskDN() =
    TaskDN(
        id = id,
        title = title,
        description = description,
        priority = priority,
        type = type
    )
