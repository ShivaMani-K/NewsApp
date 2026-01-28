package com.example.newsapp.domain.usecase

import com.example.newsapp.domain.repository.NewsRepository

class GetTopHeadlinesUseCase(
    private val repository: NewsRepository
) {
    suspend operator fun invoke(
        category: String,
        page: Int = 1
    ) = repository.getTopHeadlines(category, page)
}
