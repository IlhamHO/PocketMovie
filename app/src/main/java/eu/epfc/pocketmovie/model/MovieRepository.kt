package eu.epfc.pocketmovie.model

import android.content.Context
import android.util.Log
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import eu.epfc.pocketmovie.data.database.MovieDatabase
import eu.epfc.pocketmovie.data.network.MovieService
import eu.epfc.pocketmovie.utils.Constants
import eu.epfc.pocketmovie.utils.toMovie
import eu.epfc.pocketmovie.utils.toMovieEntity

enum class MovieResult() {
    SUCCESS,
    ERROR,
    LOADING;
}


object MovieRepository {
    var movieApi = MovieService.movieClient
    private var movieDatabase: MovieDatabase? = null
    val fetchResult = mutableStateOf(MovieResult.LOADING)
    var movieList: MutableState<List<Movie>> = mutableStateOf(listOf())

    // Initialisation de la base de données
    fun initDatabase(context: Context) {
        if (movieDatabase == null) {
            movieDatabase = MovieDatabase.getInstance(context)

        }
    }

    suspend fun getMovieList(page: Int): List<Movie> {
        fetchResult.value = MovieResult.LOADING
        if(page == 1){
            val movieListFromDB = movieDatabase?.let { theDatabase ->
                theDatabase.movieDao().getMovieList()
            }
            if (!movieListFromDB.isNullOrEmpty()) {
                movieList.value = movieListFromDB.map { movieEntity -> movieEntity.toMovie() }
                return movieList.value
            }
        }


        try {
            val movieListFromApi = movieApi.getPopularMovies(page, Constants.API_KEY)

            val movieEntityList = movieListFromApi.results.map { movieDto -> movieDto.toMovieEntity() }

            // Sauvegarde de la liste movies dans local database
            movieDatabase?.movieDao()?.upsertMovieList(movieEntityList)

            movieList.value = movieEntityList.map { movieEntity -> movieEntity.toMovie() }

            fetchResult.value = MovieResult.SUCCESS
            return movieList.value

        } catch (e: Exception) {
            Log.e("MovieRepository", "Error while fetching movies", e)
            fetchResult.value = MovieResult.ERROR
            return listOf()
        }
    }

    suspend fun getMovieDetails(movieId : Int) : Movie? {
        return try{
            val movieDetailDto = movieApi.getMovieDetail(movieId, Constants.API_KEY)
            fetchResult.value = MovieResult.SUCCESS
            movieDetailDto.toMovieEntity().toMovie()
        }catch (e: Exception){
            Log.e("MovieRepository", "Error while fetching movie")
            fetchResult.value = MovieResult.ERROR
            null
        }
    }
}