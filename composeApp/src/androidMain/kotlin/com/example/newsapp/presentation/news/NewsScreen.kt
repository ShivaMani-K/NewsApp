package com.example.newsapp.presentation.news

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.newsapp.presentation.common.ArticleCard

@Composable
fun NewsScreen(
    viewModel: NewsViewModel
) {
    val state by viewModel.state.collectAsState()
    val categories = listOf("general", "business", "entertainment", "health", "science", "sports", "technology")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface)
    ) {
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(categories) { category ->
                FilterChip(
                    selected = state.category == category,
                    onClick = {
                        viewModel.onIntent(NewsIntent.ChangeCategory(category))
                    },
                    label = { 
                        Text(
                            text = category.replaceFirstChar { it.uppercase() },
                            style = MaterialTheme.typography.labelLarge
                        ) 
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                )
            }
        }

        if (state.isLoading && state.articles.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else if (state.error != null && state.articles.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = "Error: ${state.error}", color = Color.Red)
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Text(
                        text = "${state.category.replaceFirstChar { it.uppercase() }} Headlines",
                        style = MaterialTheme.typography.headlineSmall
                    )
                }
                
                itemsIndexed(state.articles) { index, article ->
                    if (index >= state.articles.size - 1 && !state.isLoading && !state.endReached) {
                        LaunchedEffect(Unit) {
                            viewModel.onIntent(NewsIntent.LoadNextPage)
                        }
                    }
                    
                    ArticleCard(
                        article = article,
                        onClick = {
                            viewModel.onIntent(NewsIntent.OpenArticle(article.url))
                        }
                    )
                }

                if (state.isLoading && state.articles.isNotEmpty()) {
                    item {
                        Box(
                            modifier = Modifier.fillMaxWidth().padding(8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(modifier = Modifier.size(24.dp))
                        }
                    }
                }
            }
        }
    }
}
