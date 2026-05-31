package com.krishiprasar.data.model

data class UserPerformance(
    val id: String = "",
    val dateKey: String = "",
    val score: Int = 0,
    val total: Int = 10,
    val durationSeconds: Long = 0L,
    val completedAt: Long = System.currentTimeMillis()
)
