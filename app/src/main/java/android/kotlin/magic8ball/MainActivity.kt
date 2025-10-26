package android.kotlin.magic8ball

import android.kotlin.magic8ball.db.AppDatabase
import android.kotlin.magic8ball.navigation.AppNavHost
import android.kotlin.magic8ball.ui.theme.Magic8BallTheme
import android.kotlin.magic8ball.viewModel.GamesViewModel
import android.kotlin.magic8ball.viewModel.GamesViewModelFactory
import android.kotlin.magic8ball.viewModel.MoviesViewModel
import android.kotlin.magic8ball.viewModel.MoviesViewModelFactory
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.rememberNavController
import androidx.room.Room

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java, "mydb.db"
        ).fallbackToDestructiveMigration()
         .build()

        val moviesViewModel = ViewModelProvider(
            this,
            MoviesViewModelFactory(db.moviesDao())
        )[MoviesViewModel::class.java]

        val gamesViewModel = ViewModelProvider(
            this,
            GamesViewModelFactory(db.gamesDao())
        )[GamesViewModel::class.java]


        enableEdgeToEdge()
        setContent {
            Magic8BallTheme {
                val navController = rememberNavController()
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppNavHost(
                        navController = navController,
                        moviesViewModel = moviesViewModel,
                        gamesViewModel = gamesViewModel)
                    innerPadding
                }
            }
        }
    }
}
