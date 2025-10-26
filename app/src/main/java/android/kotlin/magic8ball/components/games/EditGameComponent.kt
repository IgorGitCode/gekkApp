package android.kotlin.magic8ball.components.games

import android.kotlin.magic8ball.entity.Game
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
fun EditGameComponent(
    game: Game,
    onDismiss: () -> Unit,
    onConfirm: (Game) -> Unit
) {
    var editedName by remember { mutableStateOf(game.name) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Edit Game") },
        text = {
            TextField(
                value = editedName,
                onValueChange = { editedName = it.uppercase() },
                label = { Text("Game name") }
            )
        },
        confirmButton = {
            Button(onClick = {
                onConfirm(game.copy(name = editedName))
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