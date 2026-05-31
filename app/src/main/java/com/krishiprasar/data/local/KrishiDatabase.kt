package com.krishiprasar.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        NewsEntity::class,
        QuizEntity::class,
        SummaryEntity::class,
        GlossaryEntity::class,
        PerformanceEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class KrishiDatabase : RoomDatabase() {
    abstract fun newsDao(): NewsDao
    abstract fun quizDao(): QuizDao
    abstract fun summaryDao(): SummaryDao
    abstract fun glossaryDao(): GlossaryDao
    abstract fun performanceDao(): PerformanceDao

    companion object {
        @Volatile private var INSTANCE: KrishiDatabase? = null

        fun getInstance(context: Context): KrishiDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    KrishiDatabase::class.java,
                    "krishi_prasar.db"
                ).fallbackToDestructiveMigration().build().also { INSTANCE = it }
            }
    }
}
