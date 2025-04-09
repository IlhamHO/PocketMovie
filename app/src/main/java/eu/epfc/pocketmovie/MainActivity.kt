package eu.epfc.pocketmovie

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
import eu.epfc.pocketmovie.model.MovieRepository
import eu.epfc.pocketmovie.ui.screens.MainScreen
import eu.epfc.pocketmovie.ui.screens.MovieListScreen
import eu.epfc.pocketmovie.ui.theme.PocketMovieTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            PocketMovieTheme {
                MainScreen()
            }
        }
    }
}

