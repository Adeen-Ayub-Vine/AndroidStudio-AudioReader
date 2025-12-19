package com.adeen.audioreader.File_Import.domain

import android.net.Uri
import com.adeen.audioreader.File_Import.domain.Book

interface ImportBookUseCase {
    fun import(uri: Uri): Book
}
