package com.example.notesapp.data.model

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize


@Parcelize
@Entity(tableName = "notes_table")
data class Note(
    val title: String,
    val description: String,
    @PrimaryKey(autoGenerate = true)
    val localDbId: Int = 0,
    val firebaseID: String = ""
): Parcelable
