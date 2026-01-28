package com.example.newsapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.lifecycleScope
import com.example.newsapp.presentation.navigation.AppNavGraph
import com.example.newsapp.presentation.news.NewsEffect
import com.example.newsapp.presentation.news.NewsViewModel
import com.example.newsapp.presentation.search.SearchEffect
import com.example.newsapp.presentation.search.SearchViewModel
import com.example.newsapp.presentation.theme.NewsAppTheme
import kotlinx.coroutines.launch
import org.koin.android.ext.android.get

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val newsViewModel: NewsViewModel = get()
        val searchViewModel: SearchViewModel = get()

        lifecycleScope.launch {
            launch {
                newsViewModel.effect.collect { effect ->
                    if (effect is NewsEffect.OpenBrowser) {
                        startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(effect.url)))
                    }
                }
            }
            launch {
                searchViewModel.effect.collect { effect ->
                    if (effect is SearchEffect.OpenBrowser) {
                        startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(effect.url)))
                    }
                }
            }
        }

        setContent {
            val systemTheme = isSystemInDarkTheme()
            var isDarkTheme by remember { mutableStateOf(systemTheme) }

            NewsAppTheme(darkTheme = isDarkTheme) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                ) {
                    AppNavGraph(
                        newsViewModel = newsViewModel,
                        searchViewModel = searchViewModel,
                        isDarkTheme = isDarkTheme,
                        onThemeToggle = { isDarkTheme = !isDarkTheme }
                    )
                }
            }
        }
    }
}
