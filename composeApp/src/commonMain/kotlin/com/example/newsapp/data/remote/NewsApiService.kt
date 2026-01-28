package com.example.newsapp.data.remote

import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*
import com.example.newsapp.domain.model.SortBy
import com.example.newsapp.core.Constants

class NewsApiService(
    private val client: HttpClient
) {

    suspend fun getTopHeadlines(
        category: String,
        page: Int = 1,
        pageSize: Int = 20
    ): NewsResponseDto =
        client.get("${Constants.BASE_URL}/top-headlines") {
            parameter("country", "us")
            parameter("category", category)
            parameter("page", page)
            parameter("pageSize", pageSize)
            parameter("apiKey", Constants.API_KEY)
        }.body()

    suspend fun searchNews(
        keyword: String,
        sortBy: SortBy,
        page: Int = 1,
        pageSize: Int = 20
    ): NewsResponseDto =
        client.get("${Constants.BASE_URL}/everything") {
            parameter("q", keyword)
            parameter("language", "en")
            parameter("sortBy", sortBy.apiValue)
            parameter("page", page)
            parameter("pageSize", pageSize)
            parameter("apiKey", Constants.API_KEY)
        }.body()
}
