package hu.bme.aut.android.favouritebooksapp.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Book(
    val id: String,
    val title: String,
    val imageUrl: String,
    val authors: List<String>,
    val languages: List<String>,
    val description: String?,
    val firstPublishYear: String?,
    val averageRating: Double?,
    val numOfPages: Int?
)

val sampleBooks = (1..20).map {
    Book(
        id = it.toString(),
        title = "Standard ZH szabályok",
        imageUrl = "",
        authors = listOf("Orosz László"),
        languages = listOf("HU"),
        description = "Description $it",
        firstPublishYear = "2018",
        averageRating = 5.0,
        numOfPages = 100
    )
}