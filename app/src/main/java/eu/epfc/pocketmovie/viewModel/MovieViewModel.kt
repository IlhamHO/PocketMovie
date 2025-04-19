package eu.epfc.pocketmovie.viewModel

import android.content.Context
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import eu.epfc.pocketmovie.model.Movie
import eu.epfc.pocketmovie.model.MovieRepository
import kotlinx.coroutines.launch

class MovieViewModel(context: Context) : ViewModel() {
    var popularMovieList: MutableState<List<Movie>> = mutableStateOf(listOf())
    var pocketMovieList: MutableState<List<Movie>> = mutableStateOf(listOf())
    var filteredMovieList: MutableState<List<Movie>> = mutableStateOf(listOf())
    var moviesDB: MutableState<List<Movie>> = mutableStateOf(listOf())
    var selectedMovie : MutableState<Movie?> = mutableStateOf(null)
    private val repository : MovieRepository = MovieRepository
    private var currentPage = 1
    private var _isPocket: MutableState<Boolean> = mutableStateOf(false)
    var isPocket: MutableState<Boolean> = _isPocket
    val searchQuery: MutableState<String> = mutableStateOf("")


    init {
        viewModelScope.launch {
            repository.initDatabase(context)
            getMovieList()
            getPocketList()
            getMoviesFromDB()
        }
    }

    private fun getMovieList(){
        viewModelScope.launch {
            popularMovieList.value = repository.getMovieList(currentPage)
        }
    }

    fun loadNextPage(){
        currentPage++
        viewModelScope.launch {
            val newMovies = repository.getMovieList(currentPage)
            popularMovieList.value += newMovies
        }
    }

    fun getMovieDetails(movieId: Int, onLoaded: () -> Unit){
        viewModelScope.launch {
            val movie = repository.getMovieDetails(movieId)
            selectedMovie.value = movie
            isPocket.value = movie?.isFavorite ?: false
            onLoaded()
        }
    }

    fun toggleMoviePocket(movie: Movie){
        viewModelScope.launch {
            repository.toggleMoviePocket(movie)
            getPocketList()
        }
    }

    fun getPocketList(){
        viewModelScope.launch {
            pocketMovieList.value = repository.getPocketList()
        }
    }

    fun updateSearchQuery(query: String) {
        searchQuery.value = query
        filterMovies(searchQuery.value)
    }

    private fun filterMovies(searchKey: String) {
        viewModelScope.launch {
            if (searchKey.isBlank()) {
                filteredMovieList.value = moviesDB.value
            } else {
                val lowered = searchKey.lowercase()
                val filteredList = repository.getFilteredMovieList(lowered)
                filteredMovieList.value = filteredList
            }
        }
    }

    private fun getMoviesFromDB() {
        viewModelScope.launch {
            moviesDB.value = repository.getMoviesFromDB()
            filteredMovieList.value = moviesDB.value
        }
    }

}

class MovieViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return MovieViewModel(context) as T
    }
}
