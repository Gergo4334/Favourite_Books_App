package hu.bme.aut.android.favouritebooksapp.feature.add_book

sealed interface AddBookEvent {
    data class onFieldChange(val field: Field, val value: String) : AddBookEvent
    data object onSaveClick : AddBookEvent
}

sealed interface AddBookUiEvent {
    object SuccessfulSave : AddBookUiEvent
    object ShowFailedSaveAlert : AddBookUiEvent
}