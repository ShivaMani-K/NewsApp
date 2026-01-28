package com.example.newsapp.domain.model

data class SearchQuery(
    val keyword: String,
    val sortBy: SortBy = SortBy.PUBLISHED_AT
)

enum class SortBy(val apiValue: String) {
    RELEVANCY("relevancy"),
    POPULARITY("popularity"),
    PUBLISHED_AT("publishedAt")
}
