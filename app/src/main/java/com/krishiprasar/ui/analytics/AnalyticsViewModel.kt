package com.krishiprasar.ui.analytics

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.asLiveData
import com.krishiprasar.KrishiPrasarApp
import com.krishiprasar.data.repository.QuizRepository

class AnalyticsViewModel(application: Application) : AndroidViewModel(application) {
    private val db = (application as KrishiPrasarApp).database
    private val repository = QuizRepository(db.quizDao(), db.performanceDao())
    val performance = repository.observePerformance().asLiveData()
}
