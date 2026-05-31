package com.krishiprasar.data.model

import java.util.UUID

data class QuizQuestion(
    val id: String = UUID.randomUUID().toString(),
    val question: String = "",
    val options: List<String> = emptyList(),
    val correctIndex: Int = 0,
    val explanation: String = "",
    val dateKey: String = "",
    val sourceNewsId: String = ""
)
