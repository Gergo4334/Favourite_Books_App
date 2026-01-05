package hu.bme.aut.android.favouritebooksapp.navigation

import androidx.navigation3.runtime.NavKey
import hu.bme.aut.android.favouritebooksapp.domain.model.Book
import kotlinx.serialization.Serializable

sealed interface Screen: NavKey {
    @Serializable
    data object BookList : Screen

    @Serializable
    data class BookDetails(val book: Book) : Screen

    @Serializable
    data object AddBook : Screen
}