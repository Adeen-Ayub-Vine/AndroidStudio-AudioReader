package com.adeen.audioreader.MainUI

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

import com.adeen.audioreader.File_Import.domain.Book
import com.adeen.audioreader.File_Import.ui.ImportViewModel
import com.adeen.audioreader.MainUI.Components.BookListRow
import com.adeen.audioreader.MainUI.Components.ContinueListeningCard
import com.adeen.audioreader.MainUI.Components.Header
import com.adeen.audioreader.MainUI.Components.LiveReadingCard
import com.adeen.audioreader.MainUI.Components.SearchBar

@Composable
fun BookLibrary(
    viewModel: ImportViewModel,
    onLiveReadingClick: () -> Unit,
    onBookClick: (Book) -> Unit
) {
    /* ---------- FILE PICKER ---------- */
    val filePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenMultipleDocuments()
    ) { uris: List<Uri> ->
        uris.forEach { uri ->
            viewModel.onFileSelected(uri)
        }
    }


    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        /* ---------- TOP BLUE SECTION ---------- */
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.primary) // top blue background
            .statusBarsPadding()
                .padding(bottom = 15.dp)
        ) {

            Header(
                onImportClick = {
                    filePickerLauncher.launch(
                        arrayOf(
                            "application/pdf",
                            "text/plain",
                            "application/epub+zip",
                            "application/vnd.openxmlformats-officedocument.wordprocessingml.document"
                        )
                    )
                }
            )

            SearchBar(
                modifier = Modifier.background(
                    MaterialTheme.colorScheme.secondary,
                    shape = RoundedCornerShape(8.dp)
                )
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    color = MaterialTheme.colorScheme.background,
                    shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
                )
                .padding(top = 5.dp)
        ) {

            LiveReadingCard(
                onClick = onLiveReadingClick
            )

            Text(
                text = "Continue Listening",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.SemiBold
                ),
                color = MaterialTheme.colorScheme.onSecondary,
                modifier = Modifier.padding(start = 16.dp, bottom = 10.dp),
            )

            // Only show continue listening if a book exists
            viewModel.continueBook.value?.let { continueBook ->
                ContinueListeningCard(book = continueBook, onPlay = {} )
            }


            Text(
                text = "Your Library",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.SemiBold
                ),
                color = MaterialTheme.colorScheme.onSecondary,
                modifier = Modifier.padding(start = 16.dp, top = 10.dp, bottom = 10.dp),
            )

            LazyColumn {
                items(viewModel.books) { book ->
                    BookListRow(
                        book = book,
                        onClick = { onBookClick(book) }
                    )
                }
            }
        }
    }
}
