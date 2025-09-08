package android.kotlin.magic8ball.viewModel

import android.kotlin.magic8ball.DAO.MoviesDao
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class MoviesViewModelFactory(private val dao: MoviesDao) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MoviesViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MoviesViewModel(dao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}