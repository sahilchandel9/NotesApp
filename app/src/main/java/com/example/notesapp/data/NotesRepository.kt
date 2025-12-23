package com.example.notesapp.data

import android.content.SharedPreferences
import com.example.notesapp.NotesDI
import com.example.notesapp.data.api.Notes2Api
import com.example.notesapp.data.model.ApiModel
import com.example.notesapp.data.model.Note
import com.google.firebase.firestore.auth.User
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import androidx.core.content.edit


/**
 * Complete edit note functionality
 * Add delete button on right of edit button
 */


class NotesRepository {

    private val notesDatabase by lazy { NotesDI.getNotesDatabase() }
    private val api by lazy { NotesDI.getNotesApi() }

    var retrofit: Retrofit = Retrofit.Builder()
        .baseUrl("https://api.thecatapi.com/") // Replace with your API base URL
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    var apiService = retrofit.create(Notes2Api::class.java)

    private val prefs = NotesDI.getSharedPref()


    fun getNotes() : List<Note>? {

        // Asynchronous call
        apiService.getUser()!!.enqueue(object : Callback<ApiModel?> {
            override fun onResponse(call: Call<ApiModel?>, response: Response<ApiModel?>) {
                if (response.isSuccessful) {
                    println("response: ${response.body()}")
                } else {
                    // Handle error response
                }
            }


            override fun onFailure(call: Call<ApiModel?>, t: Throwable) {
                println("error: ${t.message}")
            }
        })
        return notesDatabase?.notesDao()?.getAllNotes()
    }

    fun notesV2(notes: (List<Note>) -> Unit) {
        api.getAllNotes(notes)
        getNotes()
    }

    fun addNote (note: Note) {
        prefs.edit { putString("description", note.description) }

        notesDatabase?.notesDao()?.insertNote(note)
        api.addNote(note)
    }
    fun updateNote (note: Note){
        notesDatabase?.notesDao()?.updateNote(note)
        api.editNote(note)
    }
    fun deleteNote (note: Note){
            notesDatabase?.notesDao()?.deleteNote(note)
        api.deleteNote(note)
    }
    companion object {
        val instance = NotesRepository()
    }
}