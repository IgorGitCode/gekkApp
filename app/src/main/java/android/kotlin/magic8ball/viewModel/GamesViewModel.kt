package android.kotlin.magic8ball.viewModel

import android.kotlin.magic8ball.DAO.GamesDao
import android.kotlin.magic8ball.entity.Game
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class GamesViewModel(private val dao: GamesDao) : ViewModel() {

    val games: StateFlow<List<Game>> = dao.getAll()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun addGame(name: String) {
        viewModelScope.launch {
            val game = Game(name = name.uppercase(), played = false, playing = false, date = "", annotations = "")
            dao.insert(Game(name = name, played = false,playing = false, date = "", annotations = ""))
            Log.d("moviesViewModel", "Inserted movie: ${game.name}")
        }
    }

    fun deleteGame(game: Game) {
        viewModelScope.launch {
            dao.deleteGame(game)
        }
        println("HERE IM I INSIDE DELETE -------------------")
    }

    fun updateGame(game: Game) {
        println("HERE IM I inside viewModel ----------------")
        viewModelScope.launch {
            dao.updateGame(game)
        }
    }
} 