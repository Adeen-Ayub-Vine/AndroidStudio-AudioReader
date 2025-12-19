package com.adeen.audioreader.MainUI.Components

import androidx.compose.foundation.Image
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.adeen.audioreader.File_Import.domain.Book
import com.adeen.audioreader.R

@Composable
fun BookCover(
    book: Book,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop,
    shape: Shape = RoundedCornerShape(8.dp)
) {
    val imageModifier = modifier.clip(shape)

    if (book.coverUri != null) {
        AsyncImage(
            model = book.coverUri,
            contentDescription = null,
            modifier = imageModifier,
            contentScale = contentScale
        )
    } else {
        Image(
            painter = painterResource(R.drawable.no_cover_image),
            contentDescription = null,
            modifier = imageModifier,
            contentScale = contentScale
        )
    }
}

@Composable
fun AsyncImage(
    model: String,
    contentDescription: Nothing?,
    modifier: Modifier,
    contentScale: ContentScale
) {
    TODO("Not yet implemented")
}
