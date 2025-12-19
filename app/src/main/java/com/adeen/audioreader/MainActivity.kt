package com.adeen.audioreader

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.*
import com.adeen.audioreader.File_Import.ui.ImportViewModel
import com.adeen.audioreader.MainUI.BookLibrary
import com.adeen.audioreader.ui.theme.LightColors

class MainActivity : ComponentActivity() {

    // Use AndroidX ViewModel delegate
    private val importViewModel: ImportViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme(colorScheme = LightColors) {
                BookLibrary(
                    viewModel = importViewModel,
                    onLiveReadingClick = { /* later */ },
                    onBookClick = { /* open reader */ }
                )
            }
        }
    }
}

