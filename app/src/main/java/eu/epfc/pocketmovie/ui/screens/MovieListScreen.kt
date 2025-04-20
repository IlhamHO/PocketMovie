package eu.epfc.pocketmovie.ui.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.Card
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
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

    val isGrid: MutableState<Boolean> = remember{ mutableStateOf(false) }

    Surface(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            floatingActionButton = {
                FloatingActionButton(onClick = { isGrid.value = !isGrid.value }) {
                    Icon(if(isGrid.value) Icons.Default.List else Icons.Default.GridView, contentDescription = "Switch list")
                }
            }
        ) { innerPadding ->
            if(isGrid.value){
                LazyVerticalGrid(columns = GridCells.Fixed(2)) {
                    items(movies) { movie ->
                        MovieItem(
                            movie = movie,
                            onClick = {
                                movieViewModel.getMovieDetails(movie.id) {
                                    onMovieClick(movie)
                                }
                            },
                            isGrid = isGrid.value,
                            modifier = Modifier.padding(innerPadding)
                        )

                    }
                }

            }else{
                LazyColumn (contentPadding = innerPadding){
                    items(movies) { movie ->
                        MovieItem(
                            movie = movie,
                            onClick = {
                                movieViewModel.getMovieDetails(movie.id) {
                                    onMovieClick(movie)
                                }
                            },
                            isGrid = isGrid.value,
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
    }

}