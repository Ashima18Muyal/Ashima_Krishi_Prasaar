package com.krishiprasar.data.model

import java.util.UUID

data class SummaryNote(
    val id: String = UUID.randomUUID().toString(),
    val title: String = "",
    val bullets: List<String> = emptyList(),
    val dateKey: String = "",
    val bookmarked: Boolean = false,
    val updatedAt: Long = System.currentTimeMillis()
)
