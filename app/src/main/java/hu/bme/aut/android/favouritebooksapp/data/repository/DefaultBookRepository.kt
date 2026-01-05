package hu.bme.aut.android.favouritebooksapp.data.repository

import hu.bme.aut.android.favouritebooksapp.data.database.FavouriteBookDao
import hu.bme.aut.android.favouritebooksapp.data.mappers.toDomain
import hu.bme.aut.android.favouritebooksapp.data.mappers.toEntity
import hu.bme.aut.android.favouritebooksapp.data.remote.OpenLibraryApi
import hu.bme.aut.android.favouritebooksapp.domain.model.Book
import hu.bme.aut.android.favouritebooksapp.domain.repository.BookRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class DefaultBookRepository(
    private val openLibraryApi: OpenLibraryApi,
    private val favouriteBookDao: FavouriteBookDao
) : BookRepository {
    override suspend fun searchBooks(query: String): Result<List<Book>> =
        runCatching {
            openLibraryApi
                .searchBooks(query)
                .results
                .map { it.toDomain() }
        }

    override suspend fun getBookDescription(bookId: String): Result<String?> =
        runCatching {
            val localResult = favouriteBookDao.getFavouriteBookById(bookId)

            if(localResult == null) {
                openLibraryApi
                    .getBookDescription(bookId)
                    .description
            } else {
                localResult.description
            }
        }

    override fun getFavouriteBooks(): Flow<List<Book>> =
        favouriteBookDao
            .getAllFavouriteBook()
            .map { bookEntities ->
                bookEntities.map { it.toDomain() }
            }

    override fun isBookFavourite(bookId: String): Flow<Boolean> =
        favouriteBookDao
            .getAllFavouriteBook()
            .map { bookEntities ->
                bookEntities.any { it.id == bookId }
            }

    override suspend fun markBookAsFavourite(book: Book): Result<Unit> =
        runCatching {
            favouriteBookDao.upsertFavouriteBook(book.toEntity())
        }

    override suspend fun deleteBookFromFavourites(bookId: String) =
        favouriteBookDao.deleteFavouriteBook(id = bookId)
}