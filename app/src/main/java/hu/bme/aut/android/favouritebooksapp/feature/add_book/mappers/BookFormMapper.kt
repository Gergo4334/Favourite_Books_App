package hu.bme.aut.android.favouritebooksapp.feature.add_book.mappers

import hu.bme.aut.android.favouritebooksapp.domain.model.Book
import hu.bme.aut.android.favouritebooksapp.feature.add_book.BookFormState
import java.util.UUID

fun BookFormState.toDomain() = Book(
    id = UUID.randomUUID().toString(),
    title = title,
    imageUrl = imageUrl,
    authors = authorsText.split(",").map { it.trim() },
    languages = languagesText.split(",").map { it.trim() },
    description = description.ifBlank { null },
    firstPublishYear = firstPublishYear.ifBlank { null },
    averageRating = averageRating.toDoubleOrNull(),
    numOfPages = numOfPages.toIntOrNull(),
)