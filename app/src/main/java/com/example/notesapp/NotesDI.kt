package com.example.notesapp

import android.content.Context
import com.example.notesapp.data.NotesRepository
import com.example.notesapp.data.api.NotesApi
import com.google.firebase.firestore.FirebaseFirestore

object NotesDI {

    fun getNotesApi(): NotesApi {
        return NotesApi()
    }

    fun getNotesRepository(): NotesRepository {
        return NotesRepository()
    }

    fun getNotesDatabase() = NoteDatabase.getDatabase()

    fun getNotesFirebase() = FirebaseFirestore.getInstance().collection("notes")

    fun getSharedPref() = MyApplication.instance.getSharedPreferences("notes", Context.MODE_PRIVATE)
}