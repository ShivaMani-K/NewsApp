package com.example.newsapp.data.mapper

import com.example.newsapp.data.remote.ArticleDto
import com.example.newsapp.domain.model.Article
import kotlin.time.Instant

fun ArticleDto.toDomain(): Article {
    return Article(
        title = title,
        description = description,
        content = content,
        author = author,
        publishedAt = publishedAt?.let { Instant.parse(it) },
        imageUrl = urlToImage,
        source = source.name,
        url = url
    )
}
