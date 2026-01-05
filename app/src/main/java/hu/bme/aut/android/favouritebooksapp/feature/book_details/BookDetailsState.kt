package hu.bme.aut.android.favouritebooksapp.feature.book_details

import hu.bme.aut.android.favouritebooksapp.domain.model.Book
import hu.bme.aut.android.favouritebooksapp.feature.common.UiText

data class BookDetailsState(
    val isLoading: Boolean = false,
    val isFavourite: Boolean = false,
    val book: Book? = null,
    val errorMessage: UiText? = null
)