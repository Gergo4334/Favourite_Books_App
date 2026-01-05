package hu.bme.aut.android.favouritebooksapp.data.mappers

import hu.bme.aut.android.favouritebooksapp.data.database.BookEntity
import hu.bme.aut.android.favouritebooksapp.data.dto.BookSearchDto
import hu.bme.aut.android.favouritebooksapp.domain.model.Book

private const val COVER_BASE_URL = "https://covers.openlibrary.org"

fun BookSearchDto.toDomain(): Book =
    Book(
        id = id.substringAfterLast("/"),
        title = title,
        imageUrl = buildCoverUrl(),
        authors = authorNames ?: emptyList(),
        languages = languages ?: emptyList(),
        description = null,
        firstPublishYear = firstPublishYear?.toString(),
        averageRating = ratingsAverage,
        numOfPages = numPagesMedian
    )

fun BookEntity.toDomain() = Book(
    id = id,
    title = title,
    imageUrl = imageUrl,
    authors = authors,
    languages = languages,
    description = description,
    firstPublishYear = firstPublishYear,
    averageRating = averageRating,
    numOfPages = numPages
)

fun Book.toEntity() = BookEntity(
    id = id,
    title = title,
    imageUrl = imageUrl,
    authors = authors,
    languages = languages,
    description = description,
    firstPublishYear = firstPublishYear,
    averageRating = averageRating,
    numPages = numOfPages
)

private fun BookSearchDto.buildCoverUrl(): String {
    return when {
        coverAlternativeKey != null ->
            "$COVER_BASE_URL/b/id/$coverAlternativeKey-L.jpg"

        coverKey != null ->
            "$COVER_BASE_URL/b/olid/$coverKey-L.jpg"

        else ->
            ""
    }
}