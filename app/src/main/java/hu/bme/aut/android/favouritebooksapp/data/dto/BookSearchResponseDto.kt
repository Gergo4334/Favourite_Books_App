package hu.bme.aut.android.favouritebooksapp.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class BookSearchResponseDto(
    @SerialName("docs") val results: List<BookSearchDto>
)