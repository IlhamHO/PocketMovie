package eu.epfc.pocketmovie.viewModel

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import eu.epfc.pocketmovie.model.Movie
import eu.epfc.pocketmovie.model.MovieRepository
import kotlinx.coroutines.launch

class PocketViewModel : ViewModel(){
    private val repository : MovieRepository = MovieRepository
    var pocketMovieList : MutableState<List<Movie>> = mutableStateOf(listOf())

    init {
        viewModelScope.launch {
           pocketMovieList.value = repository.getPocketList()
        }
    }
}