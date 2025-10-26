package android.kotlin.magic8ball.components.games

import android.kotlin.magic8ball.viewModel.GamesViewModel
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
fun AddGameComponent(viewModel: GamesViewModel) {
    val viewModel = viewModel
    var gameName by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        TextField(
            value = gameName,
            onValueChange = { gameName = it.uppercase() },
            label = { Text("Game name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                if (gameName.isNotBlank()) {
                    viewModel.addGame(gameName)
                    gameName = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("add Game")
        }
    }
}