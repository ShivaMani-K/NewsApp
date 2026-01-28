package com.example.newsapp.presentation.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.newsapp.presentation.news.NewsScreen
import com.example.newsapp.presentation.news.NewsViewModel
import com.example.newsapp.presentation.search.SearchScreen
import com.example.newsapp.presentation.search.SearchViewModel
import com.example.newsapp.presentation.welcome.WelcomeScreen

@Composable
fun AppNavGraph(
    newsViewModel: NewsViewModel,
    searchViewModel: SearchViewModel,
    isDarkTheme: Boolean,
    onThemeToggle: () -> Unit
) {
    val navController = rememberNavController()
    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            if (currentRoute != NavRoutes.WELCOME) {
                AppTopBar(
                    navController = navController,
                    isDarkTheme = isDarkTheme,
                    onThemeToggle = onThemeToggle
                )
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = NavRoutes.WELCOME,
            modifier = Modifier
                .fillMaxSize()
                .padding(if (currentRoute == NavRoutes.WELCOME) PaddingValues(0.dp) else paddingValues)
        ) {
            composable(NavRoutes.WELCOME) {
                WelcomeScreen(
                    onGetStarted = {
                        navController.navigate(NavRoutes.NEWS) {
                            popUpTo(NavRoutes.WELCOME) { inclusive = true }
                        }
                    }
                )
            }
            composable(NavRoutes.NEWS) {
                NewsScreen(newsViewModel)
            }
            composable(NavRoutes.SEARCH) {
                SearchScreen(searchViewModel)
            }
        }
    }
}
