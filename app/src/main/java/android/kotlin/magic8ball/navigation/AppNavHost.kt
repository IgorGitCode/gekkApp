package android.kotlin.magic8ball.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavHost(navController: NavHostController = rememberNavController()) {
    NavHost(navController, startDestination = "home") {
        composable("home") { HomeScreen(navController) }
        composable("Movies") { MoviesScreen(navController) }
        //composable("TVs") { TVsScreen(navController) }
        //composable("Books") { BooksScreen(navController) }
        //composable("Games") { GamesScreen(navController) }
    }
}