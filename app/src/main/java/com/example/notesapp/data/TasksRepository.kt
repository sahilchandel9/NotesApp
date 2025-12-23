package com.example.notesapp.data

import com.example.notesapp.NotesDI
import com.example.notesapp.data.api.NotesApi

class TasksRepository {

    private val api = NotesDI.getNotesApi()
}