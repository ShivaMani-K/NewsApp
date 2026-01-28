package com.example.newsapp.data.repository

import com.example.newsapp.data.mapper.toDomain
import com.example.newsapp.data.remote.NewsApiService
import com.example.newsapp.domain.model.Article
import com.example.newsapp.domain.repository.NewsRepository
import com.example.newsapp.domain.model.SearchQuery

class NewsRepositoryImpl(
    private val api: NewsApiService
) : NewsRepository {

    override suspend fun getTopHeadlines(
        category: String,
        page: Int
    ): List<Article> =
        api.getTopHeadlines(category, page)
            .articles
            .map { it.toDomain() }

    override suspend fun searchNews(
        query: SearchQuery,
        page: Int
    ): List<Article> =
        api.searchNews(
            keyword = query.keyword,
            sortBy = query.sortBy,
            page = page
        ).articles.map { it.toDomain() }
}
