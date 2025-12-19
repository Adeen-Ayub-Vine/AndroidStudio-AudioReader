package com.adeen.audioreader.MainUI.Components.delete_book

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import com.adeen.audioreader.File_Import.domain.Book
import com.adeen.audioreader.MainUI.Components.ContinueListeningCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SwipeToDeleteBook(
    book: Book,
    onDelete: (Book) -> Unit,
    onPlay: (Book) -> Unit
) {
    val dismissState = rememberSwipeToDismissBoxState(
        confirmValueChange = { value ->
            if (value == SwipeToDismissBoxValue.EndToStart) {
                onDelete(book) // delete from DB + storage
                true
            } else false
        }
    )

    SwipeToDismissBox(
        state = dismissState,
        backgroundContent = {
            DeleteBackground()
        },
        content = {
            ContinueListeningCard(
                book = book,
                onPlay = { onPlay(book) }
            )
        }
    )
}
