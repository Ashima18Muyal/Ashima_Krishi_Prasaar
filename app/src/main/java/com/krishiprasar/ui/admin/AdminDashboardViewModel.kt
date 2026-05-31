package com.krishiprasar.ui.admin

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.krishiprasar.data.model.GlossaryTerm
import com.krishiprasar.data.model.NewsArticle
import com.krishiprasar.data.model.QuizQuestion
import com.krishiprasar.data.model.SummaryNote
import com.krishiprasar.data.repository.AdminRepository
import com.krishiprasar.data.repository.SampleData
import kotlinx.coroutines.launch

class AdminDashboardViewModel : ViewModel() {
    private val repository = AdminRepository()
    private val _message = MutableLiveData<String>()
    val message: LiveData<String> = _message

    fun save(type: String, id: String, title: String, body: String, extra: String) {
        val documentId = id.ifBlank { "${type.lowercase()}-${System.currentTimeMillis()}" }
        val collection = collectionFor(type)
        val payload = when (type) {
            "News" -> NewsArticle(id = documentId, title = title, description = body.take(160), content = body, category = extra.ifBlank { "Agriculture" })
            "Quiz" -> {
                val options = extra.split("|").map { it.trim() }.filter { it.isNotBlank() }.ifEmpty {
                    listOf("Option A", "Option B", "Option C", "Option D")
                }
                QuizQuestion(id = documentId, question = title, options = options, correctIndex = 0, explanation = body, dateKey = SampleData.todayKey())
            }
            "Summary" -> SummaryNote(id = documentId, title = title, bullets = body.lines().filter { it.isNotBlank() }, dateKey = SampleData.todayKey())
            else -> GlossaryTerm(id = documentId, term = title, definition = body, category = extra.ifBlank { "General" })
        }
        viewModelScope.launch {
            runCatching { repository.upsert(collection, documentId, payload) }
                .onSuccess { _message.value = "$type saved" }
                .onFailure { _message.value = it.message ?: "Save failed" }
        }
    }

    fun delete(type: String, id: String) {
        if (id.isBlank()) {
            _message.value = "Document ID is required for delete"
            return
        }
        viewModelScope.launch {
            runCatching { repository.delete(collectionFor(type), id) }
                .onSuccess { _message.value = "$type deleted" }
                .onFailure { _message.value = it.message ?: "Delete failed" }
        }
    }

    fun logout() {
        repository.logout()
    }

    private fun collectionFor(type: String) = when (type) {
        "News" -> "news"
        "Quiz" -> "quizzes"
        "Summary" -> "summaries"
        else -> "glossary"
    }
}
