package eu.epfc.pocketmovie.ui.screens

import androidx.compose.foundation.layout.Box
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
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.repeatOnLifecycle
import eu.epfc.pocketmovie.model.Movie
import eu.epfc.pocketmovie.ui.components.MovieItem
import eu.epfc.pocketmovie.utils.Resource
import eu.epfc.pocketmovie.viewModel.MovieViewModel

@Composable
fun MovieListScreen(
    movieViewModel: MovieViewModel,
    onMovieClick: (Movie) -> Unit,
    isSearching: Boolean,
    isGrid: MutableState<Boolean>,
    modifier: Modifier = Modifier
) {

    var uiState by remember { mutableStateOf<Resource<List<Movie>>>(Resource.Loading()) }
    val lifecycleOwner = LocalLifecycleOwner.current

    LaunchedEffect(Unit) {
        lifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED){
            movieViewModel.moviesUiState.collect { state ->
                uiState = state
            }
        }
    }

    when (val state = uiState) {
        is Resource.Loading -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        is Resource.Error -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text( text = state.message.toString())
            }
        }

        is Resource.Success -> {

            val movies = if (isSearching) {
                movieViewModel.filteredMovieList.value
            } else {
                movieViewModel.movieList.value
            }


            Surface(modifier = Modifier.fillMaxSize(), color = Color.Transparent) {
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
                                    onClick = { onMovieClick(movie) },
                                    isGrid = isGrid.value,
                                    modifier = Modifier.padding(innerPadding)
                                )

                            }

                            if (!(isSearching)) {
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

                    }else{
                        LazyColumn (contentPadding = innerPadding){
                            items(movies) { movie ->
                                MovieItem(
                                    movie = movie,
                                    onClick = { onMovieClick(movie) },
                                    isGrid = isGrid.value,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }

                            if (!(isSearching)) {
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
    }
}