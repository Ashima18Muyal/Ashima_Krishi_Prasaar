package com.krishiprasar.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.krishiprasar.data.local.SummaryDao
import com.krishiprasar.data.local.toEntity
import com.krishiprasar.data.local.toModel
import com.krishiprasar.data.model.SummaryNote
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

class SummaryRepository(
    private val dao: SummaryDao,
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
) {
    fun observeSummaries() = dao.observeSummaries().map { it.map { row -> row.toModel() } }

    suspend fun refresh(dateKey: String) {
        val remote = runCatching {
            firestore.collection("summaries").get().await()
                .documents.mapNotNull { it.toObject(SummaryNote::class.java) }
        }.getOrDefault(emptyList())
        dao.upsertAll(remote.ifEmpty { SampleData.summaries(dateKey) }.map { it.toEntity() })
    }

    suspend fun setBookmarked(id: String, bookmarked: Boolean) = dao.setBookmarked(id, bookmarked)
}
