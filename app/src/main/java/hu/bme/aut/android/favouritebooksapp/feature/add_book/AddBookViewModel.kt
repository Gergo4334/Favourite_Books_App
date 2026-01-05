package hu.bme.aut.android.favouritebooksapp.feature.add_book

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import hu.bme.aut.android.favouritebooksapp.domain.repository.BookRepository
import hu.bme.aut.android.favouritebooksapp.feature.add_book.mappers.toDomain
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AddBookViewModel(
    private val bookRepository: BookRepository
) : ViewModel() {
    private val _state = MutableStateFlow(BookFormState())
    val state = _state.asStateFlow()

    private val _uiEvent = MutableSharedFlow<AddBookUiEvent>()
    val uiEvent = _uiEvent.asSharedFlow()

    fun onEvent(event: AddBookEvent) {
        when (event) {
            is AddBookEvent.onFieldChange -> {
                _state.update { formState ->
                    formState
                        .updateField(field = event.field, value = event.value)
                        .clearError(field = event.field)
                }
            }
            AddBookEvent.onSaveClick -> {
                saveBook()
            }
        }
    }

    private fun BookFormState.updateField(field: Field, value: String): BookFormState =
        when (field) {
            Field.TITLE -> copy(title = value)
            Field.IMAGE_URL -> copy(imageUrl = value)
            Field.AUTHORS -> copy(authorsText = value)
            Field.LANGUAGES -> copy(languagesText = value)
            Field.DESCRIPTION -> copy(description = value)
            Field.FIRST_PUBLISH_YEAR -> copy(firstPublishYear = value)
            Field.AVERAGE_RATING -> copy(averageRating = value)
            Field.NUM_OF_PAGES -> copy(numOfPages = value)
        }

    private fun BookFormState.clearError(field: Field) = copy(errors = errors - field)

    private fun validateForm(state: BookFormState): Map<Field, String> {
        val errors = mutableMapOf<Field, String>()

        if (state.title.isBlank()) {
            errors[Field.TITLE] = "Title cannot be empty"
        }
        if (state.authorsText.isBlank()) {
            errors[Field.AUTHORS] = "Authors cannot be empty"
        }
        if (state.languagesText.isBlank()) {
            errors[Field.LANGUAGES] = "Languages cannot be empty"
        }

        if (state.firstPublishYear.isNotBlank() && state.firstPublishYear.toIntOrNull() == null) {
            errors[Field.FIRST_PUBLISH_YEAR] = "First publish year must be a whole number"
        }

        if (state.averageRating.isNotBlank() && state.averageRating.toDoubleOrNull() == null) {
            errors[Field.AVERAGE_RATING] = "Average rating must be a number"
        } else if (state.averageRating.isNotBlank() && state.averageRating.toDouble() !in 0.0..5.0) {
            errors[Field.AVERAGE_RATING] = "Average rating must be between 0.0 and 5.0"
        }

        if (state.numOfPages.isNotBlank() && state.numOfPages.toIntOrNull() == null) {
            errors[Field.NUM_OF_PAGES] = "Number of pages must be a whole number"
        }

        return errors
    }

    private fun saveBook() {
        val errors = validateForm(_state.value)
        if (errors.isNotEmpty()) {
            _state.update {
                it.copy(
                    errors = errors
                )
            }
            return
        }
        viewModelScope.launch {
            _state.update {
                it.copy(
                    isSaving = true
                )
            }

            runCatching {
                bookRepository.markBookAsFavourite(
                    book = _state.value.toDomain()
                )
            }.onSuccess {
                _state.value = BookFormState(
                    isSaving = false
                )
                _uiEvent.emit(AddBookUiEvent.SuccessfulSave)
            }.onFailure {
                _state.value = BookFormState(
                    isSaving = false
                )
                _uiEvent.emit(AddBookUiEvent.ShowFailedSaveAlert)
            }
        }
    }
}