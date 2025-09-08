package android.kotlin.magic8ball.navigation

package android.kotlin.magic8ball.navigation

import android.kotlin.magic8ball.components.movie.AddButtonComponent
import android.kotlin.magic8ball.components.movie.EditMovieDialog
import android.kotlin.magic8ball.components.movie.MovieCardComponent
import android.kotlin.magic8ball.entity.Movie
import android.kotlin.magic8ball.viewModel.MoviesViewModel
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GamesScreen(navController: NavController, viewModel: MoviesViewModel) {

    val movies by viewModel.movies.collectAsState(initial = emptyList())
    var movieToEdit by remember { mutableStateOf<Movie?>(null) }

    movieToEdit?.let { movie ->
        EditMovieDialog(
            movie = movie,
            onDismiss = { movieToEdit = null },
            onConfirm = { updateMovie ->
                viewModel.updateMovie(updateMovie)
                movieToEdit = null
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Movies List") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            AddButtonComponent(viewModel)

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(movies) { movie ->
                    MovieCardComponent(
                        movie = movie,
                        onDelete = { viewModel.deleteMovie(it) },
                        onEdit = { movieToEdit = movie }
                    )
                }
            }
        }
    }
}