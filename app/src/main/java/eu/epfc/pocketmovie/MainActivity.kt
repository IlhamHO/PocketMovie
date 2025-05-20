package eu.epfc.pocketmovie

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import eu.epfc.pocketmovie.model.MovieRepository
import eu.epfc.pocketmovie.ui.screens.MainScreen
import eu.epfc.pocketmovie.ui.screens.MovieListScreen
import eu.epfc.pocketmovie.ui.theme.PocketMovieTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)

        splashScreen.setKeepOnScreenCondition{ true }
        CoroutineScope(Dispatchers.Main).launch {
            delay(3000)
            splashScreen.setKeepOnScreenCondition{ false }
        }
        setContent {
            PocketMovieTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color.Transparent // Important pour ne pas écraser le fond
                ) {
                    MainScreen()
                }
            }
        }
       /*
        setContent {
            PocketMovieTheme {
                MainScreen()
            }
        }*/
    }
}

