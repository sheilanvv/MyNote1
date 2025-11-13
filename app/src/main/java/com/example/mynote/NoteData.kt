package com.example.mynote

data class Note(
    val title: String,
    val content: String,
    val priority: String
)

object NoteData {
    val notes = arrayListOf<Note>()
}