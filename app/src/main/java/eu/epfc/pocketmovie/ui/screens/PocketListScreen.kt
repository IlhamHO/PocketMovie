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
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import eu.epfc.pocketmovie.model.Movie
import eu.epfc.pocketmovie.ui.components.MovieItem
import eu.epfc.pocketmovie.utils.Resource
import eu.epfc.pocketmovie.viewModel.PocketViewModel


@Composable
fun PocketListScreen(
    pocketViewModel: PocketViewModel,
    onMovieClick: (Movie) -> Unit,
    isSearching: Boolean,
    isGrid: MutableState<Boolean>
) {

    LaunchedEffect(Unit) {
        pocketViewModel.reload()
    }

    val uiState by pocketViewModel.moviesUiState.collectAsStateWithLifecycle()

    when(uiState) {
        is Resource.Loading -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        is Resource.Error -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text( text = uiState.message.toString())
            }
        }

        is Resource.Success -> {

            val movies =  when {
                isSearching -> pocketViewModel.filteredMovieList.value
                else -> pocketViewModel.pocketMovieList.value
            }

            Surface(modifier = Modifier.fillMaxSize()) {
                Scaffold(
                    floatingActionButton = {
                        FloatingActionButton(onClick = { isGrid.value = !isGrid.value }, containerColor = MaterialTheme.colorScheme.primary) {
                            Icon(if(isGrid.value) Icons.Default.List else Icons.Default.GridView, contentDescription = "Switch list", tint = MaterialTheme.colorScheme.secondary )
                        }
                    }
                ) { innerPadding ->
                    if(isGrid.value){
                        LazyVerticalGrid(columns = GridCells.Fixed(2)) {
                            items(movies) { movie ->
                                MovieItem(
                                    movie = movie,
                                    onClick = {  onMovieClick(movie) },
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
                                    onClick = { onMovieClick(movie) },
                                    isGrid = isGrid.value,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}