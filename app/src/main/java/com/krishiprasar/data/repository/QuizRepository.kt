package com.krishiprasar.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.krishiprasar.data.local.PerformanceDao
import com.krishiprasar.data.local.QuizDao
import com.krishiprasar.data.local.toEntity
import com.krishiprasar.data.local.toModel
import com.krishiprasar.data.model.QuizQuestion
import com.krishiprasar.data.model.UserPerformance
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

class QuizRepository(
    private val quizDao: QuizDao,
    private val performanceDao: PerformanceDao,
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
) {
    fun observeToday(dateKey: String) = quizDao.observeToday(dateKey).map { it.map { row -> row.toModel() } }
    fun observePerformance() = performanceDao.observePerformance().map { it.map { row -> row.toModel() } }

    suspend fun refreshDailyQuiz(dateKey: String) {
        val remote = runCatching {
            firestore.collection("quizzes").whereEqualTo("dateKey", dateKey).get().await()
                .documents.mapNotNull { it.toObject(QuizQuestion::class.java) }
        }.getOrDefault(emptyList())

        val questions = remote.ifEmpty { SampleData.quizzes(dateKey) }
        quizDao.upsertAll(questions.map { it.toEntity() })
    }

    suspend fun savePerformance(performance: UserPerformance) {
        performanceDao.insert(performance.toEntity())
        runCatching {
            firestore.collection("performance").document(performance.id).set(performance).await()
        }
    }
}
