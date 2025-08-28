package hr.maks.mobilne.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import hr.maks.mobilne.presentation.screens.BooksScreen
import hr.maks.mobilne.presentation.screens.BookDetailScreen
import hr.maks.mobilne.presentation.screens.FavoritesScreen

@Composable
fun BookNavigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Books.route
    ) {
        composable(Screen.Books.route) {
            BooksScreen(
                onBookClick = { bookId ->
                    navController.navigate(Screen.BookDetail.createRoute(bookId))
                }
            )
        }

        composable(Screen.BookDetail.route) { backStackEntry ->
            val bookId = backStackEntry.arguments?.getString("bookId") ?: ""
            BookDetailScreen(
                bookId = bookId,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Favorites.route) {
            FavoritesScreen()
        }
    }
}

sealed class Screen(val route: String) {
    object Books : Screen("books")
    object BookDetail : Screen("book_detail/{bookId}") {
        fun createRoute(bookId: String) = "book_detail/$bookId"
    }
    object Favorites : Screen("favorites")
}