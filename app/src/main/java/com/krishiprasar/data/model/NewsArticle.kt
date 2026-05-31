package com.krishiprasar.data.model

import java.util.UUID

data class NewsArticle(
    val id: String = UUID.randomUUID().toString(),
    val title: String = "",
    val description: String = "",
    val content: String = "",
    val imageUrl: String = "",
    val sourceUrl: String = "",
    val category: String = "Agriculture",
    val publishedAt: Long = System.currentTimeMillis(),
    val sourceName: String = "Krishi Prasar"
)
