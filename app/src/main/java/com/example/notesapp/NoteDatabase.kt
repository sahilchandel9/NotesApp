package com.example.notesapp

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.notesapp.data.model.Note
import com.example.notesapp.data.db.NotesDao
import kotlin.concurrent.Volatile

data class Burger(
    val cheese: Boolean = true,
    val meat: Boolean = true,
    val saurce: Boolean = true
)

data class Pizza(
    val base: String,
    val veggies: String,
    val cheeseQty: Int,
    val mcheeseQty: Int = 0,
    val sauceQty: Int = 0
)

fun main() {
   val burgeFOrAnkit = Burger(saurce = false)
    val burgerForSahil = Burger()
}


@Database(entities = [Note::class], version = 1, exportSchema = false)
abstract class NoteDatabase: RoomDatabase() {

    abstract fun notesDao(): NotesDao

        companion object {
            @Volatile private var instance: NoteDatabase? = null

            fun getDatabase(context: Context = MyApplication.instance): NoteDatabase {
                return instance ?: synchronized(this) {
                    val tempInstance = Room.databaseBuilder(
                        context.applicationContext,
                        NoteDatabase::class.java,
                        "notes_database"
                    ).allowMainThreadQueries()
                        .build()
                    instance = tempInstance
                    tempInstance
                }
            }

    }
}