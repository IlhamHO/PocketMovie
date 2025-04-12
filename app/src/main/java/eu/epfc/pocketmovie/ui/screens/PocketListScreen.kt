package eu.epfc.pocketmovie.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import eu.epfc.pocketmovie.model.Movie
import eu.epfc.pocketmovie.ui.components.MovieItem
import eu.epfc.pocketmovie.viewModel.MovieViewModel
import eu.epfc.pocketmovie.viewModel.PocketViewModel

@Composable
fun PocketListScreen(movieViewModel: MovieViewModel,
                     onMovieClick: (Movie) -> Unit,
                     modifier: Modifier){

    val pocketViewModel : PocketViewModel = viewModel()

    val pocketMovies = pocketViewModel.pocketMovieList.value

    Box(modifier = modifier) {
        LazyColumn {
            items(pocketMovies) { movie ->
                MovieItem(
                    movie = movie,
                    onClick = {
                        movieViewModel.getMovieDetails(movie.id){
                            onMovieClick(movie)
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
        }
    }

}