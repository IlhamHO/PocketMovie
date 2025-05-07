package eu.epfc.pocketmovie.viewModel


import android.content.Context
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
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MovieViewModel(context : Context) : ViewModel() {
    private val repository : MovieRepository = MovieRepository
    var movieList: MutableState<List<Movie>> = mutableStateOf(listOf())
    var filteredMovieList: MutableState<List<Movie>> = mutableStateOf(listOf())
    private var moviesDB: MutableState<List<Movie>> = mutableStateOf(listOf())
    val searchQuery: MutableState<String> = mutableStateOf("")
    private val _moviesUiState = MutableStateFlow<Resource<List<Movie>>>(Resource.Loading())
    val moviesUiState: StateFlow<Resource<List<Movie>>> = _moviesUiState.asStateFlow()

    private var currentPage = 1

    init {
        viewModelScope.launch {
            repository.initDatabase(context)
            getMovieList()
            getMoviesFromDB()
        }
    }

    private fun getMovieList(){
        viewModelScope.launch {
            repository.getMovieList(currentPage).collect { resource ->
                when(resource) {
                    is Resource.Loading -> {
                        _moviesUiState.value = resource
                    }
                    is Resource.Success -> {
                        movieList.value = resource.data ?: emptyList()
                        _moviesUiState.value = Resource.Success(data = movieList.value)
                    }
                    is Resource.Error -> {
                        _moviesUiState.value = Resource.Error(resource.message ?: "Error loading movies")
                    }
                }
            }
        }
    }

    fun loadNextPage(){
        currentPage++
        viewModelScope.launch {
            repository.getMovieList(currentPage).collect { resource ->
                when(resource) {
                    is Resource.Loading -> {
                        Log.d("MovieViewModel", "loading next page movie list ")
                    }
                    is Resource.Success -> {
                        movieList.value += resource.data ?: emptyList()
                        _moviesUiState.value = Resource.Success(data = movieList.value)
                    }
                    is Resource.Error -> {
                        _moviesUiState.value = Resource.Error(resource.message ?: "Error loading movies")
                    }
                }
            }
        }
    }

    fun updateSearchQuery(query: String) {
        searchQuery.value = query
        filterMovies(query)
    }

    private fun filterMovies(searchKey: String) {
        viewModelScope.launch {
            if (searchKey.isBlank()) {
                filteredMovieList.value = moviesDB.value
                _moviesUiState.value = Resource.Success(data = moviesDB.value)
            } else {
                repository.getFilteredMovieList(searchKey.lowercase()).collect { resource ->
                    when (resource) {
                        is Resource.Loading -> {
                            Log.d("MovieViewModel", "loading filtered movie list ")
                        }

                        is Resource.Success -> {
                            filteredMovieList.value = resource.data ?: emptyList()
                            _moviesUiState.value =
                                Resource.Success(data = filteredMovieList.value)
                        }

                        is Resource.Error -> {
                            _moviesUiState.value = Resource.Error(
                                resource.message ?: "Error loading filtered movie list"
                            )
                        }
                    }
                }
            }
        }
    }

    private fun getMoviesFromDB() {
            viewModelScope.launch {
                    repository.getMoviesFromDB().collect { resource ->
                    when (resource) {
                        is Resource.Loading -> {
                            Log.d("PocketViewModel", "loading movie list from DB")
                        }

                        is Resource.Success -> {
                            moviesDB.value = resource.data ?: emptyList()
                          //  filteredMovieList.value = moviesDB.value
                            _moviesUiState.value = Resource.Success(data = moviesDB.value)
                        }

                        is Resource.Error -> {
                            _moviesUiState.value = Resource.Error(
                                resource.message ?: "Error loading loading movie list from DB"
                            )
                        }
                    }
                }
            }
    }
}

class MovieViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return MovieViewModel(context) as T
    }
}
