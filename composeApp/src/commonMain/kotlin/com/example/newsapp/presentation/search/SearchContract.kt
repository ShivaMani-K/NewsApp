package com.example.newsapp.presentation.search

import com.example.newsapp.domain.model.Article
import com.example.newsapp.domain.model.SortBy

sealed class SearchIntent {
    data class Search(val keyword: String) : SearchIntent()
    data class ChangeSort(val sortBy: SortBy) : SearchIntent()
    data class OpenArticle(val url: String) : SearchIntent()
    object LoadNextPage : SearchIntent()
}

data class SearchState(
    val isLoading: Boolean = false,
    val keyword: String = "",
    val sortBy: SortBy = SortBy.PUBLISHED_AT,
    val articles: List<Article> = emptyList(),
    val error: String? = null,
    val page: Int = 1,
    val endReached: Boolean = false
)

sealed class SearchEffect {
    data class OpenBrowser(val url: String) : SearchEffect()
}
