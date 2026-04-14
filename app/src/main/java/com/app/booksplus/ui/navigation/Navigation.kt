package com.app.booksplus.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.app.booksplus.ui.model.SampleBooks
import com.app.booksplus.ui.screens.*

sealed class Screen(val route: String) {
    object Splash     : Screen("splash")
    object Library    : Screen("library")
    object BookDetail : Screen("book/{bookId}") {
        fun withId(id: String) = "book/$id"
    }
    object Reader     : Screen("reader/{bookId}") {
        fun withId(id: String) = "reader/$id"
    }
    object Settings   : Screen("settings")
}

@Composable
fun FolioNavGraph(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController  = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(
                onGetStarted = {
                    navController.navigate(Screen.Library.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Library.route) {
            LibraryScreen(
                books = SampleBooks,
                onBookClick = { book ->
                    navController.navigate(Screen.BookDetail.withId(book.id))
                },
                onSettingsClick = {
                    navController.navigate(Screen.Settings.route)
                }
            )
        }

        composable(
            route = Screen.BookDetail.route,
            arguments = listOf(navArgument("bookId") { type = NavType.StringType })
        ) { backStack ->
            val bookId = backStack.arguments?.getString("bookId") ?: return@composable
            val book = SampleBooks.find { it.id == bookId } ?: return@composable
            BookDetailScreen(
                book = book,
                onBack = { navController.popBackStack() },
                onRead = { navController.navigate(Screen.Reader.withId(book.id)) }
            )
        }

        composable(
            route = Screen.Reader.route,
            arguments = listOf(navArgument("bookId") { type = NavType.StringType })
        ) { backStack ->
            val bookId = backStack.arguments?.getString("bookId") ?: return@composable
            val book = SampleBooks.find { it.id == bookId } ?: return@composable
            ReaderScreen(
                book = book,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Settings.route) {
            SettingsScreen(onBack = { navController.popBackStack() })
        }
    }
}
