package com.example.notesapp.data.api

import android.content.Context
import com.example.notesapp.NotesDI
import com.example.notesapp.data.model.Note
import com.google.firebase.firestore.FirebaseFirestore

/**
 * use firebase id to identify which item to edit
 *
 *
 *
 *          Title   Edit
 * Image
 *          dESCRPTION   Delete
 *
 */

class NotesApi {

    private val database by lazy {
        NotesDI.getNotesFirebase()
    }

    fun addNote(note: Note) {
        val map = hashMapOf<String, String>(
            "title" to note.title,
            "description" to note.description
        )
        database.add(map)
    }

    fun editNote(note: Note) {
        val map = hashMapOf<String, Any>(
            "firebaseID" to note.firebaseID,
            "title" to note.title,
            "description" to note.description
        )
        database.document(note.firebaseID).update(map).addOnCompleteListener() { task ->
            if (note.firebaseID.isNotEmpty()) {
                println("note:editNote")
                return@addOnCompleteListener
            }
        }

    }
    fun getAllNotes(notes: (List<Note>) -> Unit) {
        database.get().addOnCompleteListener { task ->
            if (task.isSuccessful) {
                 val newNotes = task.result.map {

                    val map = it.data
                    val note = Note(
                        firebaseID  = it.id,
                        title = map["title"].toString(),
                        description = map["description"].toString()
                    )
                    note
                }
                notes(newNotes)
            }
        }
    }
    fun deleteNote(note: Note) {

        database.document(note.firebaseID).delete().addOnCompleteListener() {}
    }
}

    fun getAllNotes(notes: (List<Note>) -> Unit) {

    }
