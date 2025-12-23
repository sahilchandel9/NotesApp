package com.example.notesapp.presentation.noteslisting

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.notesapp.NotesDI
import com.example.notesapp.data.model.Note
import com.example.notesapp.data.NotesRepository


class NoteListingViewmodel : ViewModel() {

    private val repository = NotesDI.getNotesRepository()

    fun getNotesV2(note: (List<Note>) -> Unit) {
        repository.notesV2 { note(it) }
    }

    fun getNotes(): List<Note>? {
        return repository.getNotes()
    }

    fun deleteNote(note: Note) {
        repository.deleteNote(note)
    }
}