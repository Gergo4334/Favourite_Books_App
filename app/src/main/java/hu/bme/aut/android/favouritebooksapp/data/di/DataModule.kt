package hu.bme.aut.android.favouritebooksapp.data.di

import androidx.room.Room
import hu.bme.aut.android.favouritebooksapp.data.database.FavouriteBookDatabase
import hu.bme.aut.android.favouritebooksapp.data.repository.DefaultBookRepository
import hu.bme.aut.android.favouritebooksapp.domain.repository.BookRepository
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val dataModule = module {
    single {
        Room.databaseBuilder(
            androidContext(),
            FavouriteBookDatabase::class.java,
            FavouriteBookDatabase.DATABASE_NAME
        ).build()
    }

    single { get<FavouriteBookDatabase>().favouriteBookDao }

    single<BookRepository> { 
        DefaultBookRepository(
            openLibraryApi = get(),
            favouriteBookDao = get()
        ) 
    }
}
