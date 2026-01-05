package hu.bme.aut.android.favouritebooksapp.feature.add_book

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import hu.bme.aut.android.favouritebooksapp.R
import hu.bme.aut.android.favouritebooksapp.feature.add_book.components.BookFormField
import hu.bme.aut.android.favouritebooksapp.feature.common.LoadingOverlay
import hu.bme.aut.android.favouritebooksapp.ui.theme.DarkBlue
import hu.bme.aut.android.favouritebooksapp.ui.theme.DesertWhite
import hu.bme.aut.android.favouritebooksapp.ui.theme.SandYellow
import org.koin.androidx.compose.koinViewModel

@Composable
fun AddBookScreen(
    viewModel: AddBookViewModel = koinViewModel(),
    onNavigateBack: () -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    var showFailedSaveAlert by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        viewModel.uiEvent.collect { event ->
            when(event) {
                AddBookUiEvent.ShowFailedSaveAlert -> {
                    showFailedSaveAlert = true
                }
                AddBookUiEvent.SuccessfulSave -> {
                    onNavigateBack()
                }
            }
        }
    }

    if (showFailedSaveAlert) {
        AlertDialog(
            onDismissRequest = { showFailedSaveAlert = false },
            title = { Text(stringResource(R.string.add_book_failed_save_title)) },
            text = { Text(stringResource(R.string.add_book_failed_save_message)) },
            confirmButton = {
                TextButton(
                    onClick = {
                        showFailedSaveAlert = false }
                ) {
                    Text(stringResource(android.R.string.ok))
                }
            }
        )
    }

    AddBookScreenContent(
        state = state,
        onEvent = viewModel::onEvent,
        onBackClick = onNavigateBack
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddBookScreenContent(
    state: BookFormState,
    onEvent: (AddBookEvent) -> Unit,
    onBackClick: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {
        if (state.isSaving) {
            LoadingOverlay(text = "Saving...")
        }
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = stringResource(R.string.add_book_to_favourites),
                            color = DesertWhite,
                            fontWeight = FontWeight.SemiBold
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = onBackClick) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = null,
                                tint = DesertWhite
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = DarkBlue
                    )
                )
            },
            containerColor = DarkBlue
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = paddingValues.calculateTopPadding())
            ) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    color = DesertWhite,
                    shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp)
                            .verticalScroll(rememberScrollState()),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        BookFormField(
                            value = state.title,
                            onValueChange = { text ->
                                onEvent(
                                    AddBookEvent.onFieldChange(
                                        Field.TITLE,
                                        text
                                    )
                                )
                            },
                            label = stringResource(R.string.add_book_dialog_book_title) + "*",
                            error = state.errors[Field.TITLE],
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Book,
                                    contentDescription = null
                                )
                            }
                        )

                        BookFormField(
                            value = state.imageUrl,
                            onValueChange = { text ->
                                onEvent(
                                    AddBookEvent.onFieldChange(
                                        Field.IMAGE_URL,
                                        text
                                    )
                                )
                            },
                            label = stringResource(R.string.add_book_dialog_image_url) + "*",
                            error = state.errors[Field.IMAGE_URL],
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Image,
                                    contentDescription = null
                                )
                            }
                        )

                        BookFormField(
                            value = state.authorsText,
                            onValueChange = { text ->
                                onEvent(
                                    AddBookEvent.onFieldChange(
                                        Field.AUTHORS,
                                        text
                                    )
                                )
                            },
                            label = stringResource(R.string.add_book_dialog_authors) + "*",
                            error = state.errors[Field.AUTHORS],
                            placeholder = "Author 1, Author 2",
                            supportingText = stringResource(R.string.add_book_dialog_comma_separated_hint),
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Group,
                                    contentDescription = null
                                )
                            }
                        )

                        BookFormField(
                            value = state.languagesText,
                            onValueChange = { text ->
                                onEvent(
                                    AddBookEvent.onFieldChange(
                                        Field.LANGUAGES,
                                        text
                                    )
                                )
                            },
                            label = stringResource(R.string.add_book_dialog_languages) + "*",
                            error = state.errors[Field.LANGUAGES],
                            placeholder = "en, hu",
                            supportingText = stringResource(R.string.add_book_dialog_comma_separated_hint),
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Language,
                                    contentDescription = null
                                )
                            }
                        )

                        BookFormField(
                            value = state.description,
                            onValueChange = { text ->
                                onEvent(
                                    AddBookEvent.onFieldChange(
                                        Field.DESCRIPTION,
                                        text
                                    )
                                )
                            },
                            label = stringResource(R.string.add_book_dialog_book_description),
                            error = state.errors[Field.DESCRIPTION],
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Description,
                                    contentDescription = null
                                )
                            }
                        )

                        BookFormField(
                            value = state.firstPublishYear,
                            onValueChange = { text ->
                                onEvent(
                                    AddBookEvent.onFieldChange(
                                        Field.FIRST_PUBLISH_YEAR,
                                        text
                                    )
                                )
                            },
                            label = stringResource(R.string.add_book_dialog_publish_year),
                            error = state.errors[Field.FIRST_PUBLISH_YEAR],
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Event,
                                    contentDescription = null
                                )
                            }
                        )

                        BookFormField(
                            value = state.averageRating,
                            onValueChange = { text ->
                                onEvent(
                                    AddBookEvent.onFieldChange(
                                        Field.AVERAGE_RATING,
                                        text
                                    )
                                )
                            },
                            label = stringResource(R.string.add_book_dialog_rating),
                            error = state.errors[Field.AVERAGE_RATING],
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = null
                                )
                            }
                        )

                        BookFormField(
                            value = state.numOfPages,
                            onValueChange = { text ->
                                onEvent(
                                    AddBookEvent.onFieldChange(
                                        Field.NUM_OF_PAGES,
                                        text
                                    )
                                )
                            },
                            label = stringResource(R.string.add_book_dialog_pages),
                            error = state.errors[Field.NUM_OF_PAGES],
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.MenuBook,
                                    contentDescription = null
                                )
                            }
                        )

                        Button(
                            onClick = { onEvent(AddBookEvent.onSaveClick) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 16.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = SandYellow,
                                contentColor = DarkBlue
                            ),
                            shape = RoundedCornerShape(100)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = null,
                                modifier = Modifier.padding(end = 4.dp)
                            )
                            Text(
                                text = stringResource(R.string.add_book_dialog_confirm_button),
                                fontWeight = FontWeight.Bold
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
fun AddBookScreenPreview() {
    AddBookScreenContent(
        state = BookFormState(),
        onEvent = {},
        onBackClick = {}
    )
}
