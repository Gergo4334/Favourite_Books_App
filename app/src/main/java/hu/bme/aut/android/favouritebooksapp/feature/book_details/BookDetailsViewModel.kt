package hu.bme.aut.android.favouritebooksapp.feature.book_details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import hu.bme.aut.android.favouritebooksapp.domain.model.Book
import hu.bme.aut.android.favouritebooksapp.domain.repository.BookRepository
import hu.bme.aut.android.favouritebooksapp.feature.common.toUiText
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class BookDetailsViewModel(
    private val book: Book,
    private val bookRepository: BookRepository
) : ViewModel() {
    private val _state = MutableStateFlow(BookDetailsState(book = book))
    val state = _state
        .onStart {
            fetchBookDescription()
            observeFavouriteStatus()
        }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000L),
            _state.value
        )

    fun onEvent(event: BookDetailsEvent) {
        when (event) {
            BookDetailsEvent.onFavoutireClick -> {
                handleOnFavouriteClick()
            }

            is BookDetailsEvent.onSelectedBookChange -> {
                _state.update {
                    it.copy(book = event.book)
                }
            }
        }
    }

    private fun fetchBookDescription() {
        viewModelScope.launch {
            _state.update { it.copy(
                isLoading = true
            ) }
            bookRepository
                .getBookDescription(book.id)
                .onSuccess { description ->
                    _state.update {
                        it.copy(
                            book = it.book?.copy(
                                description = description
                            ),
                            isLoading = false,
                            errorMessage = null
                        )
                    }
                }
                .onFailure { error ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = error.toUiText()
                        )
                    }
                    error.printStackTrace()
                }
        }
    }

    private fun observeFavouriteStatus() {
        bookRepository
            .isBookFavourite(bookId = book.id)
            .onEach { isFavourite ->
                _state.update { it.copy(
                    isFavourite = isFavourite
                ) }
            }
            .launchIn(viewModelScope)
    }

    private fun handleOnFavouriteClick() {
        viewModelScope.launch {
            if(state.value.isFavourite) {
                bookRepository.deleteBookFromFavourites(bookId = book.id)
            } else {
                state.value.book?.let { book ->
                    bookRepository.markBookAsFavourite(book = book)
                }
            }
        }
    }
}