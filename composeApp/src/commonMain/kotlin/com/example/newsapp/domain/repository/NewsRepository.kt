package com.example.newsapp.domain.repository

import com.example.newsapp.domain.model.Article
import com.example.newsapp.domain.model.SearchQuery

interface NewsRepository {
    suspend fun getTopHeadlines(
        category: String,
        page: Int = 1
    ): List<Article>

    suspend fun searchNews(
        query: SearchQuery,
        page: Int = 1
    ): List<Article>
}
