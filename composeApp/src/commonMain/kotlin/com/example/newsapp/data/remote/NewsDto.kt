package com.example.newsapp.data.remote

import kotlinx.serialization.Serializable

@Serializable
data class NewsResponseDto(
    val articles: List<ArticleDto>
)

@Serializable
data class ArticleDto(
    val title: String,
    val description: String? = null,
    val content: String? = null,
    val author: String? = null,
    val urlToImage: String? = null,
    val url: String,
    val publishedAt: String? = null,
    val source: SourceDto
)

@Serializable
data class SourceDto(
    val name: String
)
