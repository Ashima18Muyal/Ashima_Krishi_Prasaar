package com.krishiprasar.ui.quiz

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.krishiprasar.KrishiPrasarApp
import com.krishiprasar.data.model.QuizQuestion
import com.krishiprasar.data.model.UserPerformance
import com.krishiprasar.data.repository.QuizRepository
import com.krishiprasar.data.repository.SampleData
import kotlinx.coroutines.launch
import java.util.UUID

class QuizViewModel(application: Application) : AndroidViewModel(application) {
    private val db = (application as KrishiPrasarApp).database
    private val repository = QuizRepository(db.quizDao(), db.performanceDao())
    private val dateKey = SampleData.todayKey()
    val questions: LiveData<List<QuizQuestion>> = repository.observeToday(dateKey).asLiveData()

    var index = 0
    var score = 0
    private var startedAt = System.currentTimeMillis()

    init {
        viewModelScope.launch { repository.refreshDailyQuiz(dateKey) }
    }

    fun reset() {
        index = 0
        score = 0
        startedAt = System.currentTimeMillis()
    }

    fun saveResult(total: Int) {
        val duration = (System.currentTimeMillis() - startedAt) / 1000
        val result = UserPerformance(
            id = UUID.randomUUID().toString(),
            dateKey = dateKey,
            score = score,
            total = total,
            durationSeconds = duration
        )
        viewModelScope.launch { repository.savePerformance(result) }
    }
}
