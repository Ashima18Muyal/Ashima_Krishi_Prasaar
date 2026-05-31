package com.krishiprasar.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "news")
data class NewsEntity(
    @PrimaryKey val id: String,
    val title: String,
    val description: String,
    val content: String,
    val imageUrl: String,
    val sourceUrl: String,
    val category: String,
    val publishedAt: Long,
    val sourceName: String
)

@Entity(tableName = "quiz")
data class QuizEntity(
    @PrimaryKey val id: String,
    val question: String,
    val options: String,
    val correctIndex: Int,
    val explanation: String,
    val dateKey: String,
    val sourceNewsId: String
)

@Entity(tableName = "summaries")
data class SummaryEntity(
    @PrimaryKey val id: String,
    val title: String,
    val bullets: String,
    val dateKey: String,
    val bookmarked: Boolean,
    val updatedAt: Long
)

@Entity(tableName = "glossary")
data class GlossaryEntity(
    @PrimaryKey val id: String,
    val term: String,
    val definition: String,
    val hindi: String,
    val category: String
)

@Entity(tableName = "performance")
data class PerformanceEntity(
    @PrimaryKey val id: String,
    val dateKey: String,
    val score: Int,
    val total: Int,
    val durationSeconds: Long,
    val completedAt: Long
)
