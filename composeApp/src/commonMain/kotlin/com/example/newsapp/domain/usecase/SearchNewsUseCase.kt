package com.example.newsapp.domain.usecase

import com.example.newsapp.domain.model.SearchQuery
import com.example.newsapp.domain.repository.NewsRepository

class SearchNewsUseCase(
    private val repository: NewsRepository
) {
    suspend operator fun invoke(query: SearchQuery, page: Int = 1) =
        repository.searchNews(query, page)
}
