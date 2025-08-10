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
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Magic8BallTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppNavHost()
                }
            }
        }
        lifecycleScope.launch {
            db.moviesDao().insert((Movie(name = "vingadores", watched = true, date = "2019", annotations = "surreal")))
            val movies = db.moviesDao().getAll()
        }
    }

    val db = Room.databaseBuilder(
        applicationContext,
        AppDatabase::class.java, "mydb.db"
    ).build()

}

//@Composable
//fun App(name: String, modifier: Modifier = Modifier) {
//    val message = remember { mutableStateOf("") }
//    Column(
//        modifier = modifier.fillMaxSize(),
//        horizontalAlignment = Alignment.CenterHorizontally,
//        verticalArrangement = Arrangement.Center
//    ) {
//        Text(
//            text = "fluxo",
//            style = MaterialTheme.typography.titleMedium,
//            fontWeight = FontWeight.Bold,
//            modifier = modifier
//        )
//        Text(
//            text = "Inabalavel como uma montanha",
//            style = MaterialTheme.typography.bodyMedium
//        )
//        Text(
//            text = message.value,
//            style = MaterialTheme.typography.titleLarge,
//            fontWeight = FontWeight.Bold
//        )
//        Button(
//            onClick = {
//                val results = listOf("SP", "PR", "CE?")
//                val index = Random.Default.nextInt(results.size)
//
//                message.value = results[index]
//            },
//
//        ) {
//            Text("you, always you")
//        }
//    }
//
//}

//@Preview(showBackground = true)
//@Composable
//fun GreetingPreview() {
//    Magic8BallTheme {
//        App("Android")
//    }
//}