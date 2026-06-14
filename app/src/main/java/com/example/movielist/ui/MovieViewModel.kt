package com.example.movielist.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.movielist.data.MovieDatabase
import com.example.movielist.data.MovieEntity
import com.example.movielist.network.MovieDetail
import com.example.movielist.network.SearchResult
import com.example.movielist.repository.MovieRepository
import kotlinx.coroutines.launch

class MovieViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: MovieRepository

    // Lista zapisanych filmow z bazy
    val savedMovies: LiveData<List<MovieEntity>>

    // Wyniki wyszukiwania z API
    private val _searchResults = MutableLiveData<List<SearchResult>>(emptyList())
    val searchResults: LiveData<List<SearchResult>> = _searchResults

    // Szczegoly otwartego filmu
    private val _selectedMovie = MutableLiveData<MovieDetail?>()
    val selectedMovie: LiveData<MovieDetail?> = _selectedMovie

    // Czy aktualnie ogladany film jest juz na liscie
    private val _isMovieSaved = MutableLiveData<Boolean>()
    val isMovieSaved: LiveData<Boolean> = _isMovieSaved

    init {
        val dao = MovieDatabase.getDatabase(application).movieDao()
        repository = MovieRepository(dao)
        savedMovies = repository.savedMovies
    }

    // Wywolaj wyszukiwanie w API
    fun searchMovies(title: String) {
        viewModelScope.launch {
            _searchResults.value = repository.searchMovies(title)
        }
    }

    // Zaladuj szczegoly filmu i sprawdz czy jest zapisany
    fun loadMovieDetail(imdbId: String) {
        viewModelScope.launch {
            _selectedMovie.value = repository.getMovieDetail(imdbId)
            _isMovieSaved.value = repository.isMovieSaved(imdbId)
        }
    }

    // Przelacz stan: dodaj jesli nie ma, usun jesli jest
    fun toggleSaved(movie: MovieDetail) {
        viewModelScope.launch {
            if (repository.isMovieSaved(movie.imdbId)) {
                repository.deleteMovie(movie.toEntity())
                _isMovieSaved.value = false
            } else {
                repository.addMovie(movie.toEntity())
                _isMovieSaved.value = true
            }
        }
    }

    // Usun film bezposrednio (z ekranu listy, po dialogu)
    fun deleteMovie(movie: MovieEntity) {
        viewModelScope.launch {
            repository.deleteMovie(movie)
        }
    }
}

// Konwertuje MovieDetail (z API) na MovieEntity (do bazy)
fun MovieDetail.toEntity() = MovieEntity(
    imdbId = imdbId,
    title = title,
    year = year,
    poster = poster,
    plot = plot,
    rating = rating
)
