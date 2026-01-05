package hu.bme.aut.android.favouritebooksapp.feature.book_list.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImagePainter
import coil.compose.SubcomposeAsyncImage
import coil.compose.SubcomposeAsyncImageContent
import hu.bme.aut.android.favouritebooksapp.R
import hu.bme.aut.android.favouritebooksapp.feature.book_list.util.containsPalindromeWord
import hu.bme.aut.android.favouritebooksapp.ui.theme.DesertWhite
import hu.bme.aut.android.favouritebooksapp.ui.theme.LightBlue
import hu.bme.aut.android.favouritebooksapp.ui.theme.SandYellow
import hu.bme.aut.android.favouritebooksapp.ui.theme.SoftTeal
import kotlin.math.round

@Composable
fun BookListItem(
    title: String,
    imageUrl: String,
    authors: List<String> = emptyList(),
    rating: Double? = null,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val hasPalindrome = remember(title) { containsPalindromeWord(title) }

    Surface(
        shape = RoundedCornerShape(25),
        modifier = modifier
            .clickable(onClick = onClick),
        color =if (hasPalindrome) {
            SoftTeal.copy(alpha = 0.6f)
        } else {
            LightBlue.copy(alpha = 0.2f)
        }
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .height(100.dp),
                contentAlignment = Alignment.Center
            ) {
                SubcomposeAsyncImage(
                    model = imageUrl,
                    contentDescription = title,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .aspectRatio(
                            ratio = 0.65f,
                            matchHeightConstraintsFirst = true
                        )
                ) {
                    when (painter.state) {
                        AsyncImagePainter.State.Empty,
                        is AsyncImagePainter.State.Loading -> {
                            CircularProgressIndicator()
                        }

                        is AsyncImagePainter.State.Error -> {
                            Image(
                                painter = painterResource(R.drawable.booklistitem_error),
                                contentDescription = null,
                                contentScale = ContentScale.Fit
                            )
                        }

                        is AsyncImagePainter.State.Success -> {
                            SubcomposeAsyncImageContent()
                        }
                    }
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .weight(1f),
                verticalArrangement = Arrangement.Center,
            ) {
                Row(
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                    if (hasPalindrome) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = null,
                            modifier = Modifier
                                .padding(horizontal = 3.dp),
                            tint = DesertWhite
                        )
                    }
                }

                authors.firstOrNull()?.let { author ->
                    Text(
                        text = author,
                        style = MaterialTheme.typography.bodyLarge,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }

                rating?.let { rating ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${round(rating * 10.0) / 10.0}",
                            style = MaterialTheme.typography.bodyMedium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = SandYellow
                        )
                    }
                }
            }

            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
            )
        }
    }
}

@Preview
@Composable
fun BookListItemPreview() {
    BookListItem(
        title = "Standard ZH Szabályok",
        imageUrl = "asd",
        authors = listOf(
            "Orosz László",
        ),
        rating = 5.0,
        onClick = {},
    )
}