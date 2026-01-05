package hu.bme.aut.android.favouritebooksapp.feature.book_list.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import hu.bme.aut.android.favouritebooksapp.R
import hu.bme.aut.android.favouritebooksapp.domain.model.Book
import hu.bme.aut.android.favouritebooksapp.ui.theme.LightBlue
import java.util.UUID

@Composable
fun AddBookDialog(
    onDismiss: () -> Unit,
    onConfirm: (Book) -> Unit,
    modifier: Modifier = Modifier
) {
    var title by remember { mutableStateOf("") }
    var imageUrl by remember { mutableStateOf("") }
    var authors by remember { mutableStateOf("") }
    var languages by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var firstPublishYear by remember { mutableStateOf("") }
    var averageRating by remember { mutableStateOf("") }
    var numOfPages by remember { mutableStateOf("") }

    val isFormValid by remember {
        derivedStateOf {
            title.isNotBlank() &&
                    imageUrl.isNotBlank() &&
                    authors.isNotBlank() &&
                    languages.isNotBlank()
        }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = stringResource(R.string.add_book_to_favourites),
                style = MaterialTheme.typography.headlineSmall
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
            ) {
                // Required fields
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text(stringResource(R.string.add_book_dialog_book_title) + "*") },
                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
                )
                OutlinedTextField(
                    value = imageUrl,
                    onValueChange = { imageUrl = it },
                    label = { Text(stringResource(R.string.add_book_dialog_image_url) + "*") },
                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
                )
                OutlinedTextField(
                    value = authors,
                    onValueChange = { authors = it },
                    label = { Text(stringResource(R.string.add_book_dialog_authors) + "*") },
                    placeholder = { Text("Author 1, Author 2") },
                    supportingText = { Text(stringResource(R.string.add_book_dialog_comma_separated_hint)) },
                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
                )
                OutlinedTextField(
                    value = languages,
                    onValueChange = { languages = it },
                    label = { Text(stringResource(R.string.add_book_dialog_languages) + "*") },
                    placeholder = { Text("en, hu") },
                    supportingText = { Text(stringResource(R.string.add_book_dialog_comma_separated_hint)) },
                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
                )

                // Optional fields
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text(stringResource(R.string.add_book_dialog_book_description)) },
                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
                )
                OutlinedTextField(
                    value = firstPublishYear,
                    onValueChange = { firstPublishYear = it },
                    label = { Text(stringResource(R.string.add_book_dialog_publish_year)) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
                )
                OutlinedTextField(
                    value = averageRating,
                    onValueChange = { averageRating = it },
                    label = { Text(stringResource(R.string.add_book_dialog_rating)) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
                )
                OutlinedTextField(
                    value = numOfPages,
                    onValueChange = { numOfPages = it },
                    label = { Text(stringResource(R.string.add_book_dialog_pages)) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (isFormValid) {
                        val book = Book(
                            id = UUID.randomUUID().toString(),
                            title = title,
                            imageUrl = imageUrl,
                            authors = authors.split(",").map { it.trim() }.filter { it.isNotEmpty() },
                            languages = languages.split(",").map { it.trim() }.filter { it.isNotEmpty() },
                            description = description.takeIf { it.isNotBlank() },
                            firstPublishYear = firstPublishYear.takeIf { it.isNotBlank() },
                            averageRating = averageRating.toDoubleOrNull(),
                            numOfPages = numOfPages.toIntOrNull()
                        )
                        onConfirm(book)
                        onDismiss()
                    }
                },
                enabled = isFormValid
            ) {
                Text(stringResource(R.string.add_book_dialog_confirm_button))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(R.string.add_book_dialog_cancel_button))
            }
        },
        containerColor = LightBlue,
        modifier = modifier
    )
}

@Preview
@Composable
private fun AddBookDialogPreview() {
    AddBookDialog(
        onDismiss = {},
        onConfirm = {}
    )
}
