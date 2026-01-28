package com.example.newsapp.presentation.news

import com.example.newsapp.domain.model.Article

sealed class NewsIntent {
    data class Load(val category: String) : NewsIntent()
    data class ChangeCategory(val category: String) : NewsIntent()
    data class OpenArticle(val url: String) : NewsIntent()
    object LoadNextPage : NewsIntent()
}

data class NewsState(
    val isLoading: Boolean = true,
    val articles: List<Article> = emptyList(),
    val category: String = "general",
    val error: String? = null,
    val page: Int = 1,
    val endReached: Boolean = false
)

sealed class NewsEffect {
    data class OpenBrowser(val url: String) : NewsEffect()
}
