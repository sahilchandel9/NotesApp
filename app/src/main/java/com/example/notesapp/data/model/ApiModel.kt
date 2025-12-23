package com.example.notesapp.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

/**
 *
 * | Name | | | | | |
 * | Ankit |
 * Name - Ankit
 *
 *
 *
 * {
 *  [
 *  {},{}
 *  ]
 * }
 */

@Parcelize
 class ApiModel(
) : Parcelable, ArrayList<ApiItem>()

@Parcelize
data class ApiItem(
    val url: String,
    val id: String,
    val width: Int,
    val height: Int,
): Parcelable
