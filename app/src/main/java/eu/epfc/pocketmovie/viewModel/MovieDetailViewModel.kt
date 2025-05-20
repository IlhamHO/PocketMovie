package eu.epfc.pocketmovie.viewModel

import android.util.Log
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import eu.epfc.pocketmovie.model.Movie
import eu.epfc.pocketmovie.model.MovieRepository
import eu.epfc.pocketmovie.utils.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MovieDetailViewModel(val movieId : Int) : ViewModel(){
    private val repository : MovieRepository = MovieRepository
    private var selectedMovie : MutableState<Movie?> = mutableStateOf(null)
    private val _movieUiState = MutableStateFlow<Resource<Movie>>(Resource.Loading())
    val movieUiState: StateFlow<Resource<Movie>> = _movieUiState
    var isPocket: MutableState<Boolean> = mutableStateOf(false)

    init {
        viewModelScope.launch {
            getMovieDetails(movieId)
        }
    }

    fun toggleMoviePocket(movie: Movie){
        viewModelScope.launch {
           repository.toggleMoviePocket(movie).collect { resource ->
               when (resource) {
                   is Resource.Loading -> {
                       _movieUiState.value = resource
                   }

                   is Resource.Success -> {
                       selectedMovie.value = resource.data
                       isPocket.value = selectedMovie.value?.isFavorite ?: false
                       _movieUiState.value = Resource.Success(data = selectedMovie.value)

                   }

                   is Resource.Error -> {
                       _movieUiState.value = Resource.Error(message = resource.message.toString())
                   }
               }
           }
        }
    }

    private fun getMovieDetails(movieId: Int) {
        viewModelScope.launch {
            repository.getMovieDetails(movieId).collect { resource ->
                when (resource) {
                    is Resource.Loading -> {
                        //_movieUiState.value = resource
                        Log.d("MovieDetailViewModel", "loading movie detail")
                    }

                    is Resource.Success -> {
                        selectedMovie.value = resource.data
                        _movieUiState.value = Resource.Success(data = selectedMovie.value)
                        isPocket.value = selectedMovie.value?.isFavorite ?: false
                    }

                    is Resource.Error -> {
                        _movieUiState.value =
                            Resource.Error(message = resource.message.toString())
                    }
                }
            }
        }

    }
}

@Suppress("UNCHECKED_CAST")
class MovieDetailViewModelFactory(private val movieId: Int) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return MovieDetailViewModel(movieId) as T
    }
}