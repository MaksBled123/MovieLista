package com.example.movielist.network

import com.google.gson.annotations.SerializedName

// Model odpowiedzi na wyszukiwanie filmów
data class SearchResponse(
    @SerializedName("Search") val results: List<SearchResult>?,
    @SerializedName("Response") val response: String // "True" lub "False"
)

// Pojedynczy wynik wyszukiwania (skrócone dane)
data class SearchResult(
    @SerializedName("Title") val title: String,
    @SerializedName("Year") val year: String,
    @SerializedName("imdbID") val imdbId: String,
    @SerializedName("Poster") val poster: String
)

// Pełne szczegóły filmu (pobierane osobnym zapytaniem)
data class MovieDetail(
    @SerializedName("Title") val title: String,
    @SerializedName("Year") val year: String,
    @SerializedName("Plot") val plot: String,
    @SerializedName("Poster") val poster: String,
    @SerializedName("imdbRating") val rating: String,
    @SerializedName("imdbID") val imdbId: String,
    @SerializedName("Response") val response: String
)
