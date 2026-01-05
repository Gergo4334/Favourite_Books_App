package hu.bme.aut.android.favouritebooksapp.data.remote

import hu.bme.aut.android.favouritebooksapp.data.dto.BookDescriptionDto
import hu.bme.aut.android.favouritebooksapp.data.dto.BookSearchResponseDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface OpenLibraryApi {

    @GET("search.json")
    suspend fun searchBooks(
        @Query("q") query: String,
        @Query("page") page: Int = 1,
        @Query("fields") fields: String = BookSearchField.getFieldNames()
    ) : BookSearchResponseDto

    @GET("/works/{workId}.json")
    suspend fun getBookDescription(
        @Path("workId") workId: String
    ) : BookDescriptionDto
}