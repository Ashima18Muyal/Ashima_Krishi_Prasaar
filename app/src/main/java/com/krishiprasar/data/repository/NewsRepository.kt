package com.krishiprasar.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.krishiprasar.BuildConfig
import com.krishiprasar.data.local.NewsDao
import com.krishiprasar.data.local.toEntity
import com.krishiprasar.data.local.toModel
import com.krishiprasar.data.model.NewsArticle
import com.krishiprasar.data.network.NetworkModule
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import java.time.Instant

class NewsRepository(
    private val dao: NewsDao,
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
) {
    fun observeNews(category: String? = null) =
        if (category.isNullOrBlank() || category == "All") dao.observeNews().map { it.map { row -> row.toModel() } }
        else dao.observeByCategory(category).map { it.map { row -> row.toModel() } }

    suspend fun refresh(category: String = "Agriculture") {
        val remoteAdminNews = runCatching {
            firestore.collection("news").orderBy("publishedAt").get().await()
                .documents.mapNotNull { it.toObject(NewsArticle::class.java) }
        }.getOrDefault(emptyList())

        val apiNews = runCatching {
            if (BuildConfig.NEWS_API_KEY == "demo") emptyList() else NetworkModule.newsApi
                .searchAgricultureNews(queryFor(category), apiKey = BuildConfig.NEWS_API_KEY)
                .articles
                .filter { !it.title.isNullOrBlank() }
                .map {
                    NewsArticle(
                        id = it.url ?: it.title.orEmpty(),
                        title = it.title.orEmpty(),
                        description = it.description.orEmpty(),
                        content = it.content ?: it.description.orEmpty(),
                        imageUrl = it.imageUrl.orEmpty(),
                        sourceUrl = it.url.orEmpty(),
                        category = category,
                        publishedAt = it.publishedAt?.let { value -> runCatching { Instant.parse(value).toEpochMilli() }.getOrNull() }
                            ?: System.currentTimeMillis(),
                        sourceName = it.source?.name ?: "NewsAPI"
                    )
                }
        }.getOrDefault(emptyList())

        val merged = (remoteAdminNews + apiNews).ifEmpty { SampleData.news }
        dao.upsertAll(merged.map { it.toEntity() })
    }

    private fun queryFor(category: String) = when (category) {
        "Government Schemes" -> "India agriculture government scheme farmers"
        "Agri-Tech" -> "agriculture technology precision farming India"
        "Rural Development" -> "rural development agriculture India"
        "Jobs & Exams" -> "agriculture jobs exams ICAR NABARD"
        else -> "agriculture India farmers crop"
    }
}
