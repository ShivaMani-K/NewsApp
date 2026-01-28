package com.example.newsapp.presentation.news

import com.example.newsapp.domain.usecase.GetTopHeadlinesUseCase
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

class NewsViewModel(
    private val getNews: GetTopHeadlinesUseCase
) {

    private val scope = CoroutineScope(Dispatchers.Main + SupervisorJob())

    private val _state = MutableStateFlow(NewsState())
    val state: StateFlow<NewsState> = _state

    private val _effect = MutableSharedFlow<NewsEffect>()
    val effect: SharedFlow<NewsEffect> = _effect

    init {
        load(_state.value.category, isNewCategory = true)
    }

    fun onIntent(intent: NewsIntent) {
        when (intent) {
            is NewsIntent.Load ->
                load(intent.category, isNewCategory = true)

            is NewsIntent.ChangeCategory ->
                load(intent.category, isNewCategory = true)

            is NewsIntent.LoadNextPage -> {
                if (!_state.value.isLoading && !_state.value.endReached) {
                    load(_state.value.category, isNewCategory = false)
                }
            }

            is NewsIntent.OpenArticle ->
                scope.launch {
                    _effect.emit(NewsEffect.OpenBrowser(intent.url))
                }
        }
    }

    private fun load(category: String, isNewCategory: Boolean) {
        scope.launch {
            if (isNewCategory) {
                _state.update { it.copy(
                    isLoading = true,
                    category = category,
                    articles = emptyList(),
                    page = 1,
                    endReached = false,
                    error = null
                ) }
            } else {
                _state.update { it.copy(isLoading = true) }
            }

            try {
                val articles = getNews(category, _state.value.page)
                _state.update { it.copy(
                    isLoading = false,
                    articles = if (isNewCategory) articles else it.articles + articles,
                    page = it.page + 1,
                    endReached = articles.isEmpty()
                ) }
            } catch (e: Exception) {
                _state.update { it.copy(
                    isLoading = false,
                    error = e.message ?: "Unknown error"
                ) }
            }
        }
    }
}
