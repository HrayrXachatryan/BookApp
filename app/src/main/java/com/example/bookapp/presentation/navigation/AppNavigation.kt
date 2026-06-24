package com.example.bookapp.presentation.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.LocalLibrary
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.bookapp.presentation.detail.BookDetailScreen
import com.example.bookapp.presentation.library.LibraryScreen
import com.example.bookapp.presentation.search.SearchScreen

object AppRoutes {
    const val SEARCH = "search"
    const val LIBRARY = "library"
    const val BOOK_DETAIL = "book_detail/{bookId}"

    fun bookDetail(bookId: String) = "book_detail/$bookId"
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation(
    onToggleTheme: () -> Unit,
    isDarkTheme: Boolean
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val showBars = currentRoute != AppRoutes.BOOK_DETAIL

    Scaffold(
        topBar = {
            if (showBars) {
                TopAppBar(
                    title = {
                        Text(
                            text = "BookApp",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                    },
                    actions = {
                        IconButton(onClick = onToggleTheme) {
                            Icon(
                                imageVector = if (isDarkTheme)
                                    Icons.Default.DarkMode
                                else
                                    Icons.Default.LightMode,
                                contentDescription = "Toggle theme",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.background
                    )
                )
            }
        },
        bottomBar = {
            if (showBars) {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface
                ) {
                    NavigationBarItem(
                        selected = currentRoute == AppRoutes.SEARCH,
                        onClick = { navController.navigate(AppRoutes.SEARCH) },
                        icon = { Icon(Icons.Default.Search, contentDescription = "Search") },
                        label = { Text("Search") }
                    )
                    NavigationBarItem(
                        selected = currentRoute == AppRoutes.LIBRARY,
                        onClick = { navController.navigate(AppRoutes.LIBRARY) },
                        icon = { Icon(Icons.Default.MenuBook, contentDescription = "Library") },
                        label = { Text("Library") }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = AppRoutes.SEARCH,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(AppRoutes.SEARCH) {
                SearchScreen(
                    onBookClick = { bookId ->
                        navController.navigate(AppRoutes.bookDetail(bookId))
                    },

                )
            }
            composable(AppRoutes.LIBRARY) {
                LibraryScreen(
                    onBookClick = { bookId ->
                        navController.navigate(AppRoutes.bookDetail(bookId))
                    }
                )
            }
            composable(
                route = AppRoutes.BOOK_DETAIL,
                arguments = listOf(
                    navArgument("bookId") { type = NavType.StringType }
                )
            ) { backStackEntry ->
                val bookId = backStackEntry.arguments?.getString("bookId")
                BookDetailScreen(
                    bookId = bookId,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}