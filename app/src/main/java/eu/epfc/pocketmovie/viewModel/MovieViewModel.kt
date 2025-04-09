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
    var popularMovieList : MutableState<List<Movie>> = mutableStateOf(listOf())
    private val repository : MovieRepository = MovieRepository
    private var currentPage = 1

    init {
        viewModelScope.launch {
            // Initialisation de la base de données
            repository.initDatabase(context)
            // Appel de la liste movies depuis api ou database
            getMovieList()
        }
    }

    fun getMovieList(){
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

}

class MovieViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return MovieViewModel(context) as T
    }
}
