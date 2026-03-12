package com.example.myapplication.domain.models

sealed class TaskTypeDN {
    data class LearnDN( val teacherName: String) : TaskTypeDN()
    data class TeachDN( val studentName: String) : TaskTypeDN()
    data class ReadDN( val startPage: Int, val currentPage: Int) : TaskTypeDN()
}