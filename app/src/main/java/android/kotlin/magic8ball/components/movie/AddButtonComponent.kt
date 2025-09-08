package android.kotlin.magic8ball.components.movie

import android.kotlin.magic8ball.viewModel.MoviesViewModel
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

@Composable
fun AddButtonComponent(viewModel: MoviesViewModel) {
    val viewModel = viewModel
    var movieName by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        TextField(
            value = movieName,
            onValueChange = { movieName = it.uppercase() },
            label = { Text("Movie name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                if (movieName.isNotBlank()) {
                    viewModel.addMovie(movieName)
                    movieName = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("add Movie")
        }
    }
}