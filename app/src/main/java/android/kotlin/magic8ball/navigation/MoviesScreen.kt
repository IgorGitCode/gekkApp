package android.kotlin.magic8ball.navigation

import android.kotlin.magic8ball.components.MovieCardComponent
import android.kotlin.magic8ball.model.Movie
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MoviesScreen(navController: NavController) {
    val movies = listOf(
        Movie(id = 1, name = "vingadores", watched = true, date = "2019", annotations = "Surreal"),
        Movie(name = "Inception", watched = false, date = "2010", annotations = "Mind-bending"),
        Movie(name = "Matrix", watched = true, date = "1999", annotations = "Classic sci-fi"),
        Movie(id = 1, name = "vingadores", watched = true, date = "2019", annotations = "Surreal"),
        Movie(name = "Inception", watched = false, date = "2010", annotations = "Mind-bending"),
        Movie(name = "Matrix", watched = true, date = "1999", annotations = "Classic sci-fi"),
        Movie(id = 1, name = "vingadores", watched = true, date = "2019", annotations = "Surreal"),
        Movie(name = "Inception", watched = false, date = "2010", annotations = "Mind-bending"),
        Movie(name = "Matrix", watched = true, date = "1999", annotations = "Classic sci-fi"),
        Movie(id = 1, name = "vingadores", watched = true, date = "2019", annotations = "Surreal"),
        Movie(name = "Inception", watched = false, date = "2010", annotations = "Mind-bending"),
        Movie(name = "Matrix", watched = true, date = "1999", annotations = "Classic sci-fi"),
        Movie(id = 1, name = "vingadores", watched = true, date = "2019", annotations = "Surreal"),
        Movie(name = "Inception", watched = false, date = "2010", annotations = "Mind-bending"),
        Movie(name = "Matrix", watched = true, date = "1999", annotations = "Classic sci-fi"),
        Movie(id = 1, name = "vingadores", watched = true, date = "2019", annotations = "Surreal"),
        Movie(name = "Inception", watched = false, date = "2010", annotations = "Mind-bending"),
        Movie(name = "Matrix", watched = true, date = "1999", annotations = "Classic sci-fi"),
        Movie(id = 1, name = "vingadores", watched = true, date = "2019", annotations = "Surreal"),
        Movie(name = "Inception", watched = false, date = "2010", annotations = "Mind-bending"),
        Movie(name = "Matrix", watched = true, date = "1999", annotations = "Classic sci-fi"),
        Movie(id = 1, name = "vingadores", watched = true, date = "2019", annotations = "Surreal"),
        Movie(name = "Inception", watched = false, date = "2010", annotations = "Mind-bending"),
        Movie(name = "Matrix", watched = true, date = "1999", annotations = "Classic sci-fi"),
        Movie(id = 1, name = "vingadores", watched = true, date = "2019", annotations = "Surreal"),
        Movie(name = "Inception", watched = false, date = "2010", annotations = "Mind-bending"),
        Movie(name = "Matrix", watched = true, date = "1999", annotations = "Classic sci-fi"),
        Movie(id = 1, name = "vingadores", watched = true, date = "2019", annotations = "Surreal"),
        Movie(name = "Inception", watched = false, date = "2010", annotations = "Mind-bending"),
        Movie(name = "Matrix", watched = true, date = "1999", annotations = "Classic sci-fi"),
        Movie(id = 1, name = "vingadores", watched = true, date = "2019", annotations = "Surreal"),
        Movie(name = "Inception", watched = false, date = "2010", annotations = "Mind-bending"),
        Movie(name = "Matrix", watched = true, date = "1999", annotations = "Classic sci-fi"),
        Movie(id = 1, name = "vingadores", watched = true, date = "2019", annotations = "Surreal"),
        Movie(name = "Inception", watched = false, date = "2010", annotations = "Mind-bending"),
        Movie(name = "Matrix", watched = true, date = "1999", annotations = "Classic sci-fi")
    )

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Movies List") })
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(movies) { movie ->
                MovieCardComponent(movie)
            }
        }

    }
}