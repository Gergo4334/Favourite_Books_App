package hu.bme.aut.android.favouritebooksapp.feature.book_list

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import hu.bme.aut.android.favouritebooksapp.domain.model.Book
import hu.bme.aut.android.favouritebooksapp.domain.repository.BookRepository
import hu.bme.aut.android.favouritebooksapp.feature.common.toUiText
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class BookListViewModel(
    private val bookRepository: BookRepository
): ViewModel() {
    private var cachedBooks = emptyList<Book>()
    private var searchJob: Job? = null
    private var observeFavouriteBookJob: Job? = null
    private val _state = MutableStateFlow(BookListState())
    val state = _state.asStateFlow()

    init {
        observeSearchQuery()
        observeFavouriteBooks()
    }

    fun onEvent(event: BookListEvent) {
        when(event) {
            is BookListEvent.SearchQueryChange -> {
                _state.update {
                    it.copy(searchQuery = event.query)
                }
            }
            is BookListEvent.TabIndexChange -> {
                _state.update {
                    it.copy(selectedTabIndex = event.index)
                }
            }

            is BookListEvent.AddBookToFavourites -> {
                viewModelScope.launch {
                    bookRepository.markBookAsFavourite(book = event.book)
                }
            }
        }
    }

    private fun observeSearchQuery() {
        _state
            .map { it.searchQuery }
            .distinctUntilChanged()
            .debounce(500)
            .onEach { query ->
                when {
                    query.isBlank() -> {
                        _state.update {
                            it.copy(
                                errorMessage = null,
                                searchResults = cachedBooks
                            )
                        }
                    }
                    query.length >= 2 -> {
                        searchJob?.cancel()
                        searchJob = searchBooks(query)
                    }
                }
            }
            .launchIn(viewModelScope)
    }

    private fun searchBooks(query: String) =
        viewModelScope.launch {
            _state.update { it.copy(
                isLoading = true
            ) }

            bookRepository
                .searchBooks(query)
                .onSuccess { searchResults ->
                    cachedBooks = searchResults
                    _state.update { it.copy(
                        isLoading = false,
                        errorMessage = null,
                        searchResults = searchResults
                    ) }
                }
                .onFailure { error ->
                    _state.update { it.copy(
                        isLoading = false,
                        errorMessage = error.toUiText(),
                        searchResults = emptyList()
                    ) }
                    error.printStackTrace()
                }
        }

    private fun observeFavouriteBooks() {
        observeFavouriteBookJob?.cancel()
        observeFavouriteBookJob = bookRepository
            .getFavouriteBooks()
            .onEach { favouriteBooks ->
                _state.update { it.copy(
                    favouriteBooks = favouriteBooks
                ) }
            }
            .launchIn(viewModelScope)
    }
}
