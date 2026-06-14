package com.example.movielist.network

import retrofit2.http.GET
import retrofit2.http.Query

// Interfejs Retrofit - definiuje zapytania do OMDb API
// Klucz API uzyskasz bezplatnie na omdbapi.com
interface OmdbApiService {

    // Szukaj filmow po tytule (?s=tytul&apikey=...)
    @GET("/")
    suspend fun searchMovies(
        @Query("s") title: String,
        @Query("apikey") apiKey: String = "8d64feac"
    ): SearchResponse

    // Pobierz szczegoly po ID (?i=tt1234567&plot=full&apikey=...)
    @GET("/")
    suspend fun getMovieById(
        @Query("i") imdbId: String,
        @Query("plot") plot: String = "full",
        @Query("apikey") apiKey: String = "8d64feac"
    ): MovieDetail
}
