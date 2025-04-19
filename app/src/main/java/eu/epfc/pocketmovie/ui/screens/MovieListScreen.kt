package eu.epfc.pocketmovie.ui.screens

import android.text.style.BackgroundColorSpan
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import eu.epfc.pocketmovie.model.Movie
import eu.epfc.pocketmovie.ui.components.MovieItem
import eu.epfc.pocketmovie.viewModel.MovieViewModel

@Composable
fun MovieListScreen(
    movieViewModel: MovieViewModel,
    onMovieClick: (Movie) -> Unit,
    isPocketView: Boolean,
    isSearching: Boolean,
    modifier: Modifier = Modifier
) {
    val movies =  when {
        isSearching -> movieViewModel.filteredMovieList.value
        isPocketView -> movieViewModel.pocketMovieList.value
        else -> movieViewModel.popularMovieList.value
    }

    Surface(modifier = Modifier.fillMaxSize()) {
        LazyColumn {
            items(movies) { movie ->
                MovieItem(
                    movie = movie,
                    onClick = {
                        movieViewModel.getMovieDetails(movie.id) {
                            onMovieClick(movie)
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
            if (!(isPocketView || isSearching)) {
                item() {
                    Card(modifier = modifier.fillMaxWidth().padding(8.dp))
                    {
                        TextButton(
                            onClick = { movieViewModel.loadNextPage() },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "NEXT PAGE...",
                                style = MaterialTheme.typography.titleMedium,
                                modifier = Modifier.padding(vertical = 8.dp),
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
        }

    }
}