package android.kotlin.magic8ball

import android.kotlin.magic8ball.db.AppDatabase
import android.kotlin.magic8ball.model.Movie
import android.kotlin.magic8ball.navigation.AppNavHost
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import android.kotlin.magic8ball.ui.theme.Magic8BallTheme
import androidx.lifecycle.lifecycleScope
import androidx.room.Room
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java, "mydb.db"
        ).build()

        enableEdgeToEdge()
        setContent {
            Magic8BallTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppNavHost()
                    innerPadding
                }
            }
        }

        lifecycleScope.launch {
            db.moviesDao().insert(Movie(name = "vingadores", watched = true, date = "2019", annotations = "surreal"))
            val movies = db.moviesDao().getAll()
        }
    }
}
