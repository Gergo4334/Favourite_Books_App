package hu.bme.aut.android.favouritebooksapp.data.remote

enum class BookSearchField(val fieldName: String) {
    KEY("key"),
    TITLE("title"),
    COVER_ALTERNATIVE_KEY("cover_i"),
    AUTHOR_KEYS("author_key"),
    AUTHOR_NAMES("author_name"),
    LANGUAGES("language"),
    COVER_KEY("cover_edition_key"),
    FIRST_PUBLISH_YEAR("first_publish_year"),
    RATINGS_AVERAGE("ratings_average"),
    NUMBER_OF_PAGES("number_of_pages_median")

    ;

    companion object {
        fun getFieldNames(): String {
            return BookSearchField.entries.joinToString(",") { it.fieldName }
        }
    }

}