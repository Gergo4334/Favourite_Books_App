package hu.bme.aut.android.favouritebooksapp.feature.book_list

import hu.bme.aut.android.favouritebooksapp.domain.model.Book

sealed interface BookListEvent {
    data class SearchQueryChange(val query: String) : BookListEvent
    data class TabIndexChange(val index: Int) : BookListEvent

    data class AddBookToFavourites(val book: Book) : BookListEvent
}