package hu.bme.aut.android.favouritebooksapp.data.database

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface FavouriteBookDao {

    @Upsert
    suspend fun upsertFavouriteBook(book: BookEntity)

    @Query("SELECT * FROM FavouriteBooks")
    fun getAllFavouriteBook(): Flow<List<BookEntity>>

    @Query("SELECT * FROM FavouriteBooks WHERE id = :id")
    suspend fun getFavouriteBookById(id: String): BookEntity?

    @Query("DELETE FROM FavouriteBooks WHERE id = :id")
    suspend fun deleteFavouriteBook(id: String)
}