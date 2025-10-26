package android.kotlin.magic8ball.navigation

import android.kotlin.magic8ball.components.games.AddGameComponent
import android.kotlin.magic8ball.components.games.EditGameComponent
import android.kotlin.magic8ball.components.games.GameCardComponent
import android.kotlin.magic8ball.entity.Game
import android.kotlin.magic8ball.viewModel.GamesViewModel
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
fun GamesScreen(navController: NavController, viewModel: GamesViewModel) {

    val games by viewModel.games.collectAsState(initial = emptyList())
    var gameToEdit by remember { mutableStateOf<Game?>(null) }

    gameToEdit?.let { game ->
        EditGameComponent(
            game = game,
            onDismiss = { gameToEdit = null },
            onConfirm = { updateGame ->
                viewModel.updateGame(game)
                println("HERE IM I")
                gameToEdit = null
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Games List") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            AddGameComponent(viewModel)

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(games) { game ->
                    GameCardComponent(
                        game = game,
                        onDelete = { viewModel.deleteGame(it) },
                        onEdit = { gameToEdit = game }
                    )
                }
            }
        }
    }
}