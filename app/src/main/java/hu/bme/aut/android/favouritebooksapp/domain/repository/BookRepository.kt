package hu.bme.aut.android.favouritebooksapp.domain.repository

import hu.bme.aut.android.favouritebooksapp.domain.model.Book
import kotlinx.coroutines.flow.Flow

interface BookRepository {
    suspend fun searchBooks(query: String): Result<List<Book>>
    suspend fun getBookDescription(bookId: String): Result<String?>

    fun getFavouriteBooks(): Flow<List<Book>>

    fun isBookFavourite(bookId: String): Flow<Boolean>

    suspend fun markBookAsFavourite(book: Book): Result<Unit>

    suspend fun deleteBookFromFavourites(bookId: String)
}