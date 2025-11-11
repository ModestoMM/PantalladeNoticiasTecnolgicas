package com.example.pantalladenoticiastecnolgicas.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import com.example.pantalladenoticiastecnolgicas.data.service.NewsService
import com.example.pantalladenoticiastecnolgicas.data.model.Article
import kotlinx.coroutines.delay

class NewsViewModel : ViewModel() {
    private val _articles = MutableStateFlow<List<Article>>(emptyList())
    val articles: StateFlow<List<Article>> = _articles

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    val _loading = MutableStateFlow<Boolean?>(null)
    val loading: StateFlow<Boolean?> = _loading

    fun loadArticles() {
        _loading.value = true
        viewModelScope.launch {
            try {
                _error.value = null
                _articles.value = NewsService.fetchArticles()
                _loading.value = false
            } catch (e: Exception) {
                _error.value = e.message ?: "Error desconocido"
            }
        }
    }
}