package android.kotlin.magic8ball.components.movie

import android.kotlin.magic8ball.entity.Movie
import androidx.compose.material3.OutlinedButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

@Composable
fun EditMovieDialog(
    movie: Movie,
    onDismiss: () -> Unit,
    onConfirm: (Movie) -> Unit
) {
    var editedName by remember { mutableStateOf(movie.name) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Edit Movie") },
        text = {
            TextField(
            value = editedName,
            onValueChange = { editedName = it.uppercase() },
            label = { Text("Movie name") }
            )
        },
        confirmButton = {
            Button(onClick = {
                onConfirm(movie.copy(name = editedName))
            }) {
                Text("Save")
            }
        },
        dismissButton = {
            OutlinedButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}