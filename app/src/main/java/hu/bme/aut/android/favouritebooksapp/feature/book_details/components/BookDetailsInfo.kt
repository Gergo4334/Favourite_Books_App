package hu.bme.aut.android.favouritebooksapp.feature.book_details.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import hu.bme.aut.android.favouritebooksapp.R
import hu.bme.aut.android.favouritebooksapp.ui.theme.SandYellow
import kotlin.math.round

@Composable
fun BookDetailsInfo(
    title: String,
    authors: List<String>,
    pages: Int?,
    rating: Double?,
    languages: List<String>,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineSmall,
            textAlign = TextAlign.Center
        )
        Text(
            text = authors.joinToString(),
            style = MaterialTheme.typography.titleMedium,
            textAlign = TextAlign.Center
        )
        Row(
            modifier = Modifier
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            rating?.let { averageRating ->
                BookChip(
                    title = stringResource(R.string.book_details_rating),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "${round(rating * 10) / 10.0}"
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = SandYellow
                        )
                    }
                }
            }
            pages?.let { pageCount ->
                BookChip(
                    title = stringResource(R.string.book_details_pages)
                ) {
                    Text(text = pageCount.toString())
                }
            }
        }
        if(languages.isNotEmpty()) {
            Text(
                text = stringResource(R.string.book_details_languages),
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleSmall
            )
            FlowRow(
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.wrapContentSize(Alignment.Center)
            ) {
                languages.forEach { language ->
                    BookChip(
                        title = null,
                        modifier = Modifier.padding(2.dp)
                    ) {
                        Text(
                            text = language.uppercase(),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }
    }
}

@Preview
@Composable
private fun BookDetailsInfoPreview() {
    BookDetailsInfo(
        title = "Title",
        authors = listOf("Orosz László"),
        pages = 432,
        rating = 4.8976,
        languages = listOf("HU", "EN"),
    )
}