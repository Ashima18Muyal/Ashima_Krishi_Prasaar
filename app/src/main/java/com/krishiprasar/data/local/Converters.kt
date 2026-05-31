package com.krishiprasar.data.local

import com.krishiprasar.data.model.GlossaryTerm
import com.krishiprasar.data.model.NewsArticle
import com.krishiprasar.data.model.QuizQuestion
import com.krishiprasar.data.model.SummaryNote
import com.krishiprasar.data.model.UserPerformance

private const val SEP = "||"

fun List<String>.pack(): String = joinToString(SEP) { it.replace(SEP, " ") }
fun String.unpack(): List<String> = if (isBlank()) emptyList() else split(SEP)

fun NewsEntity.toModel() = NewsArticle(id, title, description, content, imageUrl, sourceUrl, category, publishedAt, sourceName)
fun NewsArticle.toEntity() = NewsEntity(id, title, description, content, imageUrl, sourceUrl, category, publishedAt, sourceName)

fun QuizEntity.toModel() = QuizQuestion(id, question, options.unpack(), correctIndex, explanation, dateKey, sourceNewsId)
fun QuizQuestion.toEntity() = QuizEntity(id, question, options.pack(), correctIndex, explanation, dateKey, sourceNewsId)

fun SummaryEntity.toModel() = SummaryNote(id, title, bullets.unpack(), dateKey, bookmarked, updatedAt)
fun SummaryNote.toEntity() = SummaryEntity(id, title, bullets.pack(), dateKey, bookmarked, updatedAt)

fun GlossaryEntity.toModel() = GlossaryTerm(id, term, definition, hindi, category)
fun GlossaryTerm.toEntity() = GlossaryEntity(id, term, definition, hindi, category)

fun PerformanceEntity.toModel() = UserPerformance(id, dateKey, score, total, durationSeconds, completedAt)
fun UserPerformance.toEntity() = PerformanceEntity(id, dateKey, score, total, durationSeconds, completedAt)
