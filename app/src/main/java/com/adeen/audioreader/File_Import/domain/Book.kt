package com.adeen.audioreader.File_Import.domain

enum class BookType {
    PDF, EPUB, TXT, DOCX
}

data class Book(
    val id: String,
    val uri: String,
    val name: String,
    val type: BookType,
    val coverUri: String?,      // null if no cover found
    val totalTime: Int,          // total reading/listening time in minutes
    val currentProgress: Int = 0,// default 0, updated as user listens
    val isStarted: Boolean = false // true if user has started listening
)
