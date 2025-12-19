package com.adeen.audioreader.File_Import.data

import android.content.ContentResolver
import android.net.Uri
import com.adeen.audioreader.File_Import.domain.Book
import com.adeen.audioreader.File_Import.domain.BookType
import com.adeen.audioreader.File_Import.domain.ImportBookUseCase
import com.adeen.audioreader.R

class ImportBookUseCaseImpl(
    private val contentResolver: ContentResolver
) : ImportBookUseCase {

    override fun import(uri: Uri): Book {
        val name = getFileName(uri)
        val type = detectType(name)
        val coverUri = tryGetCover(uri, type)
        val estimatedTime = estimateReadingTime(uri, type)

        return Book(
            id = generateBookId(uri),
            uri = uri.toString(),
            name = name,
            type = type,
            coverUri = coverUri,
            totalTime = estimatedTime
        )
    }

    private fun generateBookId(uri: Uri): String {
        return "${uri}_${System.currentTimeMillis()}"
    }

    private fun detectType(name: String): BookType =
        when {
            name.endsWith(".pdf", true) -> BookType.PDF
            name.endsWith(".epub", true) -> BookType.EPUB
            name.endsWith(".txt", true) -> BookType.TXT
            name.endsWith(".docx", true) -> BookType.DOCX
            else -> throw IllegalArgumentException("Unsupported file type")
        }

    private fun getFileName(uri: Uri): String {
        val cursor = contentResolver.query(uri, null, null, null, null)
        cursor?.use {
            val index = it.getColumnIndex("_display_name")
            if (it.moveToFirst() && index >= 0) {
                return it.getString(index)
            }
        }
        return "Unknown file"
    }

    private fun tryGetCover(uri: Uri, type: BookType): String? {
        return try {
            when (type) {
                BookType.PDF -> extractPdfCover(uri)
                BookType.EPUB -> extractEpubCover(uri)
                else -> R.drawable.no_cover_image.toString()
            }
        } catch (e: Exception) {
            return e.toString()
        }
    }

    private fun extractPdfCover(uri: Uri): String? {
        // PDF cover extraction is expensive
        // For now: return null (fallback will be used)
        return null
    }

    private fun extractEpubCover(uri: Uri): String? {
        // EPUB parsing requires a library
        return null
    }

    private fun estimateReadingTime(uri: Uri, type: BookType): Int {
        return when (type) {
            BookType.TXT -> estimateFromText(uri)
            BookType.PDF -> 60 // placeholder
            BookType.EPUB -> 90
            BookType.DOCX -> 45
        }
    }

    private fun estimateFromText(uri: Uri): Int {
        contentResolver.openInputStream(uri)?.bufferedReader()?.use { reader ->
            val words = reader.readText().split("\\s+".toRegex()).size
            val wordsPerMinute = 150
            return (words / wordsPerMinute).coerceAtLeast(1)
        }
        return 30
    }


}
