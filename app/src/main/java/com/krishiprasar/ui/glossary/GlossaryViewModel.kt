package com.krishiprasar.ui.glossary

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.krishiprasar.KrishiPrasarApp
import com.krishiprasar.data.model.GlossaryTerm
import com.krishiprasar.data.repository.GlossaryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

class GlossaryViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = GlossaryRepository((application as KrishiPrasarApp).database.glossaryDao())
    private val query = MutableStateFlow("")
    val terms: LiveData<List<GlossaryTerm>> = repository.observeTerms().combine(query) { terms, value ->
        if (value.isBlank()) terms else terms.filter {
            it.term.contains(value, ignoreCase = true) || it.definition.contains(value, ignoreCase = true)
        }
    }.asLiveData()

    init {
        viewModelScope.launch { repository.refresh() }
    }

    fun search(value: String) {
        query.value = value
    }
}
