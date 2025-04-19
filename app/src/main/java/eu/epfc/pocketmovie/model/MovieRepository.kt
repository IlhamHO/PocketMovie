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
        if (page == 1) {
            val movieListFromDB = movieDatabase?.let { theDatabase ->
                theDatabase.movieDao().getMovieList()
            }
            if (!movieListFromDB.isNullOrEmpty()) {
                movieList.value = movieListFromDB.map { movieEntity -> movieEntity.toMovie() }
                return movieList.value
            }
        }

        return try{
            val movieListFromApi = movieApi.getPopularMovies(page, Constants.API_KEY)

            val movieEntityList =
                movieListFromApi.results.map { movieDto -> movieDto.toMovieEntity() }

            // Sauvegarde de la liste movies dans local database
            movieDatabase?.movieDao()?.upsertMovieList(movieEntityList)

            movieList.value = movieEntityList.map { movieEntity -> movieEntity.toMovie() }

            fetchResult.value = MovieResult.SUCCESS
            movieList.value

        } catch (e: Exception) {
            Log.e("MovieRepository", "Error while fetching movies", e)
            fetchResult.value = MovieResult.ERROR
            listOf()
        }
    }

    suspend fun getMovieDetails(movieId: Int): Movie? {
        fetchResult.value = MovieResult.LOADING
        val movieFromDB = movieDatabase?.movieDao()?.getMovieById(movieId)
        if (movieFromDB != null && movieFromDB.genres.isNotEmpty()) {
            fetchResult.value = MovieResult.SUCCESS
            return movieFromDB.toMovie()
        }

        return try {
            val movieDetailDto = movieApi.getMovieDetail(movieId, Constants.API_KEY)
            val movieEntity = movieDetailDto.toMovieEntity()

            // Sauvegarde du film dans la base de données locale
            movieDatabase?.movieDao()?.upsertMovie(movieEntity)

            fetchResult.value = MovieResult.SUCCESS
            movieEntity.toMovie()
        } catch (e: Exception) {
            Log.e("MovieRepository", "Error while fetching movie", e)
            fetchResult.value = MovieResult.ERROR
            null
        }
    }

    suspend fun getPocketList(): List<Movie>{
        fetchResult.value = MovieResult.LOADING
        return try {
            val pocketFromDB = movieDatabase?.movieDao()?.getPocketList()
            fetchResult.value = MovieResult.SUCCESS
            if (pocketFromDB != null) {
                return pocketFromDB.map { pocketMovie -> pocketMovie.toMovie() }
            }else{
                listOf()
            }
        } catch (e: Exception) {
            Log.e("MovieRepository", "Error while fetching movie", e)
            fetchResult.value = MovieResult.ERROR
            listOf()
        }
    }

    suspend fun toggleMoviePocket(movie: Movie) {
        fetchResult.value = MovieResult.LOADING
        try{
            val currentFavoriteState = movieDatabase?.movieDao()?.isInPocketList(movie.id)
            currentFavoriteState?.let {
                movieDatabase?.movieDao()?.updateMovieFavoriteStatus(movie.id, !currentFavoriteState)
                movieDatabase?.movieDao()?.upsertMovie(movie = movie.toMovieEntity())
            }
            fetchResult.value = MovieResult.SUCCESS
        }catch (e: Exception){
            Log.e("MovieRepository", "Error while toggling movie", e)
            fetchResult.value = MovieResult.ERROR
        }
    }

    suspend fun getFilteredMovieList(searchKey: String): List<Movie> {
        fetchResult.value = MovieResult.LOADING
        val pattern = "%${searchKey}%"
        return try {
            val filtered = movieDatabase?.movieDao()?.findMovieByTitle(pattern)
            fetchResult.value = MovieResult.SUCCESS
            filtered?.map { it.toMovie() } ?: listOf()
        } catch (e: Exception) {
            Log.e("MovieRepository", "Error while filtering movie", e)
            fetchResult.value = MovieResult.ERROR
            listOf()
        }
    }

    suspend fun getFilteredPocketList(searchKey: String): List<Movie> {
        fetchResult.value = MovieResult.LOADING
        val pattern = "%${searchKey}%"
        return try {
            val filtered = movieDatabase?.movieDao()?.findPocketByTitle(pattern)
            Log.d("MovieDao", "Searching result: $filtered")
            fetchResult.value = MovieResult.SUCCESS
            filtered?.map { it.toMovie() } ?: listOf()
        } catch (e: Exception) {
            Log.e("MovieRepository", "Error while filtering pocket movie", e)
            fetchResult.value = MovieResult.ERROR
            listOf()
        }
    }

    suspend fun getMoviesFromDB(): List<Movie> {
        return try {
            val moviesFromDB = movieDatabase?.movieDao()?.getMovieList() ?: emptyList()
            moviesFromDB.map { it.toMovie() }
        } catch (e: Exception) {
            Log.e("MovieRepository", "Error fetching all movies", e)
            emptyList()
        }
    }
}