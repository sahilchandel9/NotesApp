package com.example.notesapp.data.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.notesapp.data.model.Note

/**
 *
 * VErtical
     * ImageView
     * Row
 *          COlumn
 *              Title
 *              Descriptin
 *
 *          Row
 *              Edit
 *              Delete
 *
 *
 *
 *
 *
 *
 *
 *
 *  ImageView
 *  Title
 *
 *      Edit    Delete
 *
 *  Description
 *
 */

@Dao
interface NotesDao {

    @Insert
    fun insertNote(note: Note)

    @Query("SELECT * FROM notes_table")
    fun getAllNotes() : List<Note>
    @Update
    fun updateNote(note: Note)
    @Delete
    fun deleteNote(note: Note)
}