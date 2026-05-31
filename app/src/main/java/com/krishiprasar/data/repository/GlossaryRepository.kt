package com.krishiprasar.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.krishiprasar.data.local.GlossaryDao
import com.krishiprasar.data.local.toEntity
import com.krishiprasar.data.local.toModel
import com.krishiprasar.data.model.GlossaryTerm
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

class GlossaryRepository(
    private val dao: GlossaryDao,
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
) {
    fun observeTerms() = dao.observeTerms().map { it.map { row -> row.toModel() } }

    suspend fun refresh() {
        val remote = runCatching {
            firestore.collection("glossary").get().await()
                .documents.mapNotNull { it.toObject(GlossaryTerm::class.java) }
        }.getOrDefault(emptyList())
        dao.upsertAll(remote.ifEmpty { SampleData.glossary }.map { it.toEntity() })
    }

    suspend fun find(term: String): GlossaryTerm? = dao.findTerm(term.trim())?.toModel()
}
