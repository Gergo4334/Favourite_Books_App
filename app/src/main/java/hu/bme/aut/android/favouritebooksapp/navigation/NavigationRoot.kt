package hu.bme.aut.android.favouritebooksapp.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import hu.bme.aut.android.favouritebooksapp.feature.add_book.AddBookScreen
import hu.bme.aut.android.favouritebooksapp.feature.book_details.BookDetailsScreen
import hu.bme.aut.android.favouritebooksapp.feature.book_list.BookListScreen

@Composable
fun NavigationRoot(
    modifier: Modifier
) {
    val backStack = rememberNavBackStack(Screen.BookList)
    NavDisplay(
        backStack = backStack,
        transitionSpec = {
            fadeIn(tween(300)) togetherWith fadeOut(tween(300))
        },
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<Screen.BookList> {
                BookListScreen(
                    onBookClick = { book ->
                        backStack.add(
                            Screen.BookDetails(book = book)
                        )
                    },
                    onAddBookClick = {
                        backStack.add(
                            Screen.AddBook
                        )
                    }
                )
            }

            entry<Screen.BookDetails> { key ->
                BookDetailsScreen(
                    key.book,
                    onNavigateBack = {
                        backStack.removeLastOrNull()
                    }
                )
            }

            entry<Screen.AddBook> {
                AddBookScreen(
                    onNavigateBack = {
                        backStack.removeLastOrNull()
                    }
                )
            }
        },
        modifier = modifier
    )
}