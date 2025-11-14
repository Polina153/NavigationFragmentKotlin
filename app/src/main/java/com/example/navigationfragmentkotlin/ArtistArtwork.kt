package com.example.navigationfragmentkotlin

import android.content.SharedPreferences
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty
import androidx.core.content.edit

import androidx.room.Entity
import androidx.room.PrimaryKey

/*data class ArtistArtwork(
    val id: Int,
    val artistName: String,
    val paintingName: String,
    val description: String,

)*/
@Entity(tableName = "artworks")
data class ArtistArtwork(
    @PrimaryKey val id: Int,
    val artistName: String,
    val paintingName: String,
    val description: String
)
