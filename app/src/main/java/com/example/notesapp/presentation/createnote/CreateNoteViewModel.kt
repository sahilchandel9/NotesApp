package com.example.notesapp.presentation.createnote

import androidx.lifecycle.ViewModel
import com.example.notesapp.NotesDI
import com.example.notesapp.data.model.Note
import com.example.notesapp.data.NotesRepository

class CreateNoteViewModel: ViewModel() {
    
    private val notesRepository = NotesDI.getNotesRepository()

    fun addNote(note: Note) {
       notesRepository.addNote(note)
    }
    fun updateNote(note: Note) {
        notesRepository.updateNote(note)
    }
    fun deleteNote(note: Note){
        notesRepository.deleteNote(note)
    }


}
