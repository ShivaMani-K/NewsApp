package com.example.newsapp.presentation.search

import com.example.newsapp.domain.model.SearchQuery
import com.example.newsapp.domain.usecase.SearchNewsUseCase
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

class SearchViewModel(
    private val searchNews: SearchNewsUseCase
) {

    private val scope = CoroutineScope(Dispatchers.Main + SupervisorJob())

    private val _state = MutableStateFlow(SearchState())
    val state: StateFlow<SearchState> = _state

    private val _effect = MutableSharedFlow<SearchEffect>()
    val effect: SharedFlow<SearchEffect> = _effect

    private var searchJob: Job? = null

    fun onIntent(intent: SearchIntent) {
        when (intent) {
            is SearchIntent.Search -> {
                _state.update { it.copy(keyword = intent.keyword, page = 1, articles = emptyList(), endReached = false) }
                performSearch(intent.keyword, isNewSearch = true)
            }
            is SearchIntent.ChangeSort -> {
                _state.update { it.copy(sortBy = intent.sortBy, page = 1, articles = emptyList(), endReached = false) }
                performSearch(_state.value.keyword, isNewSearch = true)
            }
            is SearchIntent.LoadNextPage -> {
                if (!_state.value.isLoading && !_state.value.endReached) {
                    performSearch(_state.value.keyword, isNewSearch = false)
                }
            }
            is SearchIntent.OpenArticle ->
                scope.launch {
                    _effect.emit(SearchEffect.OpenBrowser(intent.url))
                }
        }
    }

    private fun performSearch(keyword: String, isNewSearch: Boolean) {
        if (isNewSearch) {
            searchJob?.cancel()
        }
        
        if (keyword.isBlank()) {
            _state.update { it.copy(articles = emptyList(), isLoading = false, page = 1) }
            return
        }

        searchJob = scope.launch {
            if (isNewSearch) {
                delay(500)
            }
            
            _state.update { it.copy(isLoading = true) }
            try {
                val result = searchNews(
                    query = SearchQuery(
                        keyword = keyword,
                        sortBy = _state.value.sortBy
                    ),
                    page = _state.value.page
                )
                
                _state.update { 
                    it.copy(
                        isLoading = false,
                        articles = if (isNewSearch) result else it.articles + result,
                        error = null,
                        page = it.page + 1,
                        endReached = result.isEmpty()
                    )
                }
            } catch (e: Exception) {
                _state.update { it.copy(
                    isLoading = false,
                    error = e.message
                ) }
            }
        }
    }
}
