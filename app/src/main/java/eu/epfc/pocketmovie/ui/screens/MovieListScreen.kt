package eu.epfc.pocketmovie.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import eu.epfc.pocketmovie.ui.components.MovieItem
import eu.epfc.pocketmovie.viewModel.MovieViewModel

@Composable
fun MovieListScreen(
    movieViewModel: MovieViewModel,
    modifier: Modifier = Modifier
) {
    val movies = movieViewModel.popularMovieList.value

    Box(modifier = modifier) {
        LazyColumn {
            items(movies) { movie ->
                MovieItem(
                    movie = movie,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
        }
    }
}