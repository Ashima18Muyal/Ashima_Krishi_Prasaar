package com.krishiprasar.data.network

import com.squareup.moshi.Json
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApiService {
    @GET("everything")
    suspend fun searchAgricultureNews(
        @Query("q") query: String,
        @Query("language") language: String = "en",
        @Query("sortBy") sortBy: String = "publishedAt",
        @Query("pageSize") pageSize: Int = 20,
        @Query("apiKey") apiKey: String
    ): NewsApiResponse
}

data class NewsApiResponse(
    val status: String = "",
    val totalResults: Int = 0,
    val articles: List<RemoteArticle> = emptyList()
)

data class RemoteArticle(
    val source: RemoteSource? = null,
    val title: String? = null,
    val description: String? = null,
    val content: String? = null,
    val url: String? = null,
    @Json(name = "urlToImage") val imageUrl: String? = null,
    val publishedAt: String? = null
)

data class RemoteSource(val name: String? = null)
