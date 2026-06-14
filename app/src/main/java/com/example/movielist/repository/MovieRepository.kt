package com.example.movielist.repository

import com.example.movielist.data.MovieDao
import com.example.movielist.data.MovieEntity
import com.example.movielist.network.MovieDetail
import com.example.movielist.network.RetrofitInstance
import com.example.movielist.network.SearchResult

// Repozytorium laczy baze danych (Room) z siecia (Retrofit)
class MovieRepository(private val dao: MovieDao) {

    // LiveData ze wszystkimi zapisanymi filmami
    val savedMovies = dao.getAllMovies()

    // Szukaj filmow w API - w razie bledu zwroc pusta liste
    suspend fun searchMovies(title: String): List<SearchResult> {
        return try {
            RetrofitInstance.api.searchMovies(title).results ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }

    // Pobierz szczegoly jednego filmu z API
    suspend fun getMovieDetail(imdbId: String): MovieDetail? {
        return try {
            RetrofitInstance.api.getMovieById(imdbId)
        } catch (e: Exception) {
            null
        }
    }

    // Sprawdz czy film jest juz na liscie
    suspend fun isMovieSaved(imdbId: String): Boolean {
        return dao.getMovieById(imdbId) != null
    }

    suspend fun addMovie(movie: MovieEntity) = dao.insert(movie)
    suspend fun deleteMovie(movie: MovieEntity) = dao.delete(movie)
}
