package eu.epfc.pocketmovie.viewModel


import android.util.Log
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import eu.epfc.pocketmovie.model.Movie
import eu.epfc.pocketmovie.model.MovieRepository
import eu.epfc.pocketmovie.utils.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class PocketViewModel : ViewModel() {
    private val repository : MovieRepository = MovieRepository
    var pocketMovieList: MutableState<List<Movie>> = mutableStateOf(listOf())
    var filteredMovieList: MutableState<List<Movie>> = mutableStateOf(listOf())
    val searchQuery: MutableState<String> = mutableStateOf("")
    private val _pocketMoviesUiState = MutableStateFlow<Resource<List<Movie>>>(Resource.Loading())
    val moviesUiState: StateFlow<Resource<List<Movie>>> = _pocketMoviesUiState.asStateFlow()


    fun reload() {
        viewModelScope.launch {
            getPocketList()
        }
    }

    private fun getPocketList(){
        viewModelScope.launch {
            repository.getPocketList().collectLatest { resource ->
                when(resource) {
                    is Resource.Loading -> {
                        Log.d("PocketViewModel","loading pocket list ")
                    }
                    is Resource.Success -> {
                        pocketMovieList.value = resource.data ?: emptyList()
                        _pocketMoviesUiState.value = Resource.Success(data = pocketMovieList.value)
                    }
                    is Resource.Error -> {
                        _pocketMoviesUiState.value = Resource.Error(resource.message ?: "Error loading pocket list")
                    }
                }
            }
        }
    }

    fun updateSearchQuery(query: String) {
        searchQuery.value = query
        filterPocketMovies(query)
    }

    private fun filterPocketMovies(searchKey: String) {
        viewModelScope.launch {
            if (searchKey.isBlank()) {
                filteredMovieList.value = pocketMovieList.value
                _pocketMoviesUiState.value = Resource.Success(data = pocketMovieList.value)
            } else {
                repository.getFilteredPocketList(searchKey.lowercase()).collect { resource ->
                    when(resource) {
                        is Resource.Loading -> {
                            Log.d("PocketViewModel","loading filtered pocket list ")
                        }
                        is Resource.Success -> {
                            filteredMovieList.value = resource.data ?: emptyList()
                            _pocketMoviesUiState.value = Resource.Success(data = filteredMovieList.value)
                        }
                        is Resource.Error -> {
                            _pocketMoviesUiState.value = Resource.Error(resource.message ?: "Error loading filtered pocket list")
                        }
                    }

                }
            }
        }
    }
}
