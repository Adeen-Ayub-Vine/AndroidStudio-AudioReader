package com.adeen.audioreader.File_Import.ui

import android.app.Application
import android.net.Uri
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import com.adeen.audioreader.File_Import.domain.Book
import com.adeen.audioreader.File_Import.data.ImportBookUseCaseImpl

class ImportViewModel(application: Application) : AndroidViewModel(application) {

    private val importer = ImportBookUseCaseImpl(application.contentResolver)

    val books = mutableStateListOf<Book>() //all imported books
    val continueBook = mutableStateOf<Book?>(null)

    fun onFileSelected(uri: Uri) {
        val book = importer.import(uri)
        books.add(book)
    }

}
