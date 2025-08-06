package android.kotlin.magic8ball

import android.kotlin.magic8ball.navigation.AppNavHost
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import android.kotlin.magic8ball.ui.theme.Magic8BallTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import kotlin.random.Random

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
    }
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