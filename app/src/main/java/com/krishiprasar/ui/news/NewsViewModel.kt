package com.krishiprasar.ui.news

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.krishiprasar.KrishiPrasarApp
import com.krishiprasar.data.model.NewsArticle
import com.krishiprasar.data.repository.NewsRepository
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class)
class NewsViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = NewsRepository((application as KrishiPrasarApp).database.newsDao())
    private val category = MutableStateFlow("All")
    val news: LiveData<List<NewsArticle>> = category.flatMapLatest { repository.observeNews(it) }.asLiveData()
    private val _loading = MutableLiveData(false)
    val loading: LiveData<Boolean> = _loading

    init { refresh() }

    fun selectCategory(value: String) {
        category.value = value
        refresh(value)
    }

    fun refresh(value: String = category.value) {
        viewModelScope.launch {
            _loading.value = true
            repository.refresh(if (value == "All") "Agriculture" else value)
            _loading.value = false
        }
    }
}
