package com.example.movielist.data

import androidx.room.Entity
import androidx.room.PrimaryKey

// Encja Room - jeden obiekt = jeden wiersz w tabeli "movies"
@Entity(tableName = "movies")
data class MovieEntity(
    @PrimaryKey
    val imdbId: String,   // klucz główny - unikalny ID z IMDb
    val title: String,
    val year: String,
    val poster: String,   // URL do obrazka plakatu
    val plot: String,
    val rating: String    // ocena IMDb np. "8.5"
)
