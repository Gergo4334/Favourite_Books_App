package hu.bme.aut.android.favouritebooksapp.feature.di

import hu.bme.aut.android.favouritebooksapp.domain.model.Book
import hu.bme.aut.android.favouritebooksapp.feature.add_book.AddBookViewModel
import hu.bme.aut.android.favouritebooksapp.feature.book_details.BookDetailsViewModel
import hu.bme.aut.android.favouritebooksapp.feature.book_list.BookListViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val viewModelModule = module {
    viewModel {
        BookListViewModel(
            bookRepository = get()
        )
    }

    viewModel { (book: Book) ->
        BookDetailsViewModel(
            book = book,
            bookRepository = get()
        )
    }

    viewModel {
        AddBookViewModel(
            bookRepository = get()
        )
    }
}