package android.kotlin.magic8ball.navigation

import android.kotlin.magic8ball.components.ButtonComponent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun HomeScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        ButtonComponent(text = "Filmes", onClick = {navController.navigate("Movies") })
        ButtonComponent(text = "Series", onClick = {navController.navigate("TVs") })
        ButtonComponent(text = "Livros", onClick = {navController.navigate("Books") })
        ButtonComponent(text = "Games", onClick = {navController.navigate("Games")})
    }
}