package hu.bme.aut.android.favouritebooksapp.feature.add_book

data class BookFormState(
    val title: String = "",
    val imageUrl: String = "",
    val authorsText: String = "",
    val languagesText: String = "",
    val description: String = "",
    val firstPublishYear: String = "",
    val averageRating: String = "",
    val numOfPages: String = "",

    val errors: Map<Field, String> = emptyMap(),
    val isSaving: Boolean = false,
)

enum class Field {
    TITLE,
    IMAGE_URL,
    AUTHORS,
    LANGUAGES,
    DESCRIPTION,
    FIRST_PUBLISH_YEAR,
    AVERAGE_RATING,
    NUM_OF_PAGES
}
