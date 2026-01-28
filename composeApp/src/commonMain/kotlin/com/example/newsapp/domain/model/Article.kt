package com.example.newsapp.domain.model

import kotlin.time.Instant

data class Article(
    val title: String,
    val description: String?,
    val content: String?,
    val author: String?,
    val publishedAt: Instant?,
    val imageUrl: String?,
    val source: String,
    val url: String
)