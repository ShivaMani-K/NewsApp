package com.example.newsapp.presentation.navigation

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar(
    navController: NavController,
    isDarkTheme: Boolean,
    onThemeToggle: () -> Unit
) {
    val currentRoute =
        navController.currentBackStackEntryAsState()
            .value?.destination?.route

    TopAppBar(
        title = {
            Text(
                text = "NewsApp",
                fontWeight = FontWeight.Bold
            )
        },
        actions = {
            IconButton(onClick = onThemeToggle) {
                Text(if (isDarkTheme) "☀️" else "🌙")
            }

            TextButton(
                onClick = {
                    if (currentRoute != NavRoutes.NEWS) {
                        navController.navigate(NavRoutes.NEWS) {
                            popUpTo(NavRoutes.NEWS) { inclusive = true }
                        }
                    }
                }
            ) {
                Text(
                    "Headlines",
                    color = if (currentRoute == NavRoutes.NEWS)
                        MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.onSurface
                )
            }

            TextButton(
                onClick = {
                    if (currentRoute != NavRoutes.SEARCH) {
                        navController.navigate(NavRoutes.SEARCH)
                    }
                }
            ) {
                Text(
                    "Search",
                    color = if (currentRoute == NavRoutes.SEARCH)
                        MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.onSurface
                )
            }
        }
    )
}
