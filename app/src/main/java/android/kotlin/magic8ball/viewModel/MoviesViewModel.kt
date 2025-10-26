package android.kotlin.magic8ball.viewModel

import android.kotlin.magic8ball.DAO.MoviesDao
import android.kotlin.magic8ball.entity.Movie
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MoviesViewModel(private val dao: MoviesDao) : ViewModel() {

    val movies: StateFlow<List<Movie>> = dao.getAll()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun addMovie(name: String) {
        viewModelScope.launch {
            val movie = Movie(name = name.uppercase(), watched = false, date = "", annotations = "")
            dao.insert(Movie(name = name, watched = false, date = "", annotations = ""))
            Log.d("moviesViewModel", "Inserted movie: ${movie.name}")
        }
    }

    fun deleteMovie(movie: Movie) {
        viewModelScope.launch {
            dao.deleteMovie(movie)
        }
    }

    fun updateMovie(movie: Movie) {
        viewModelScope.launch {
            dao.update(movie) //update to updateMovie name func
        }
    }
}