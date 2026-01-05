package hu.bme.aut.android.favouritebooksapp.feature.book_details

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import hu.bme.aut.android.favouritebooksapp.R
import hu.bme.aut.android.favouritebooksapp.domain.model.Book
import hu.bme.aut.android.favouritebooksapp.domain.model.sampleBooks
import hu.bme.aut.android.favouritebooksapp.feature.book_details.components.BlurredImageBackground
import hu.bme.aut.android.favouritebooksapp.feature.book_details.components.BookDetailsInfo
import hu.bme.aut.android.favouritebooksapp.feature.common.toUiText
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun BookDetailsScreen(
    book: Book,
    viewModel: BookDetailsViewModel = koinViewModel(key = book.id) { parametersOf(book) },
    onNavigateBack: () -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    BookDetailsScreenContent(
        state = state,
        onEvent = viewModel::onEvent,
        onBackClick = onNavigateBack
    )
}

@Composable
fun BookDetailsScreenContent(
    state: BookDetailsState,
    onEvent: (BookDetailsEvent) -> Unit,
    onBackClick: () -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            BlurredImageBackground(
                imageUrl = state.book?.imageUrl,
                isFavourite = state.isFavourite,
                onFavouriteClick = {
                    onEvent(BookDetailsEvent.onFavoutireClick)
                },
                onBackClick = onBackClick,
                modifier = Modifier
                    .fillMaxSize()
            ) {
                if (state.book != null) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                vertical = 16.dp,
                                horizontal = 8.dp
                            )
                            .verticalScroll(rememberScrollState()),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        BookDetailsInfo(
                            title = state.book.title,
                            authors = state.book.authors,
                            pages = state.book.numOfPages,
                            rating = state.book.averageRating,
                            languages = state.book.languages,
                        )
                        Text(
                            text = stringResource(R.string.book_details_synopsis),
                            style = MaterialTheme.typography.titleLarge,
                            modifier = Modifier
                                .align(Alignment.Start)
                                .fillMaxWidth()
                                .padding(
                                    top = 24.dp,
                                    bottom = 8.dp
                                )
                        )
                        if (state.isLoading) {
                            CircularProgressIndicator()
                        } else if (state.errorMessage != null){
                            Text(
                                text = stringResource(R.string.book_details_error),
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.error,
                                textAlign = TextAlign.Center
                            )
                        } else if (state.errorMessage == null) {
                            Text(
                                text = if(state.book.description.isNullOrBlank()) {
                                    stringResource(R.string.book_details_description_unavailable)
                                } else {
                                    state.book.description
                                },
                                style = MaterialTheme.typography.bodyMedium,
                                textAlign = TextAlign.Justify,
                                color = if(state.book.description.isNullOrBlank()) {
                                    Color.Black.copy(alpha = 0.4f)
                                } else Color.Black,
                                modifier = Modifier
                                    .padding(vertical = 8.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview
@Composable
private fun BookDetailsScreenPreview() {
    BookDetailsScreenContent(
        state = BookDetailsState(
            isLoading = false,
            isFavourite = false,
            book = sampleBooks.first(),
            errorMessage = Exception("Something went wrong").toUiText()
        ),
        onEvent = {},
        onBackClick = {}
    )
}