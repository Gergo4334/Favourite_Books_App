package hu.bme.aut.android.favouritebooksapp.feature.book_details

import hu.bme.aut.android.favouritebooksapp.domain.model.Book

sealed interface BookDetailsEvent {
    data object onFavoutireClick : BookDetailsEvent
    data class onSelectedBookChange(val book: Book) : BookDetailsEvent
}