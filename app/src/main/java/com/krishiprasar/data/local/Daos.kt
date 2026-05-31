package com.krishiprasar.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface NewsDao {
    @Query("SELECT * FROM news ORDER BY publishedAt DESC")
    fun observeNews(): Flow<List<NewsEntity>>

    @Query("SELECT * FROM news WHERE category = :category ORDER BY publishedAt DESC")
    fun observeByCategory(category: String): Flow<List<NewsEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(items: List<NewsEntity>)
}

@Dao
interface QuizDao {
    @Query("SELECT * FROM quiz WHERE dateKey = :dateKey LIMIT 10")
    fun observeToday(dateKey: String): Flow<List<QuizEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(items: List<QuizEntity>)
}

@Dao
interface SummaryDao {
    @Query("SELECT * FROM summaries ORDER BY updatedAt DESC")
    fun observeSummaries(): Flow<List<SummaryEntity>>

    @Query("UPDATE summaries SET bookmarked = :bookmarked WHERE id = :id")
    suspend fun setBookmarked(id: String, bookmarked: Boolean)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(items: List<SummaryEntity>)
}

@Dao
interface GlossaryDao {
    @Query("SELECT * FROM glossary ORDER BY term")
    fun observeTerms(): Flow<List<GlossaryEntity>>

    @Query("SELECT * FROM glossary WHERE LOWER(term) = LOWER(:term) LIMIT 1")
    suspend fun findTerm(term: String): GlossaryEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(items: List<GlossaryEntity>)
}

@Dao
interface PerformanceDao {
    @Query("SELECT * FROM performance ORDER BY completedAt DESC")
    fun observePerformance(): Flow<List<PerformanceEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: PerformanceEntity)
}
