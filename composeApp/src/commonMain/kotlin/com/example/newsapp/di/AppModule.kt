package com.example.newsapp.di

import com.example.newsapp.core.createHttpClient
import com.example.newsapp.data.remote.NewsApiService
import com.example.newsapp.data.repository.NewsRepositoryImpl
import com.example.newsapp.domain.repository.NewsRepository
import com.example.newsapp.domain.usecase.GetTopHeadlinesUseCase
import com.example.newsapp.domain.usecase.SearchNewsUseCase
import com.example.newsapp.presentation.news.NewsViewModel
import com.example.newsapp.presentation.search.SearchViewModel
import org.koin.dsl.module

fun appModule() = module {

    single { createHttpClient() }
    single { NewsApiService(get()) }
    single<NewsRepository> {
        NewsRepositoryImpl(
            api = get()
        )
    }

    factory { GetTopHeadlinesUseCase(get()) }
    factory { SearchNewsUseCase(get()) }

    factory { NewsViewModel(get()) }
    factory { SearchViewModel(get()) }
}
