package com.example.movielist.data

import androidx.lifecycle.LiveData
import androidx.room.*

// DAO - interfejs z operacjami na bazie danych
@Dao
interface MovieDao {

    // LiveData automatycznie odświeża UI gdy zmienią się dane w bazie
    @Query("SELECT * FROM movies")
    fun getAllMovies(): LiveData<List<MovieEntity>>

    // Szukaj konkretnego filmu po ID - potrzebne do sprawdzenia czy jest zapisany
    @Query("SELECT * FROM movies WHERE imdbId = :imdbId LIMIT 1")
    suspend fun getMovieById(imdbId: String): MovieEntity?

    // Wstaw film - jeśli już istnieje, zastąp
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(movie: MovieEntity)

    // Usuń film z bazy
    @Delete
    suspend fun delete(movie: MovieEntity)
}
