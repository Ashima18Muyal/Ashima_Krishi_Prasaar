package com.krishiprasar.ui.summary

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.krishiprasar.KrishiPrasarApp
import com.krishiprasar.data.repository.SampleData
import com.krishiprasar.data.repository.SummaryRepository
import kotlinx.coroutines.launch

class SummaryViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = SummaryRepository((application as KrishiPrasarApp).database.summaryDao())
    val summaries = repository.observeSummaries().asLiveData()

    init {
        viewModelScope.launch { repository.refresh(SampleData.todayKey()) }
    }

    fun toggleBookmark(id: String, bookmarked: Boolean) {
        viewModelScope.launch { repository.setBookmarked(id, bookmarked) }
    }
}
