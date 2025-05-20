package eu.epfc.pocketmovie.model

import android.content.Context
import eu.epfc.pocketmovie.data.database.MovieDatabase
import eu.epfc.pocketmovie.data.network.MovieService
import eu.epfc.pocketmovie.utils.Constants
import eu.epfc.pocketmovie.utils.Resource
import eu.epfc.pocketmovie.utils.toMovie
import eu.epfc.pocketmovie.utils.toMovieEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow


object MovieRepository {
    private var movieApi = MovieService.movieClient
    private var movieDatabase: MovieDatabase? = null

    // Initializing DB
    fun initDatabase(context: Context) {
        if (movieDatabase == null) {
            movieDatabase = MovieDatabase.getInstance(context)
        }
    }

    // Get movie list function
    fun getMovieList(page: Int): Flow<Resource<List<Movie>>>  = flow {
        // Emit the state loading to true
        emit(Resource.Loading(true))
        try {
            // Get movies from DB
            val movieListFromDB = movieDatabase?.movieDao()?.getMovieList()

            // Get movies from api
            val movieListFromApi = try {
                movieApi.getPopularMovies(page, Constants.API_KEY)
            } catch (e: Exception) {
                e.printStackTrace()
                emit(Resource.Error(message = "Error loading movies"))
                return@flow
            }

            // We recover the value "isFavorite" from movies in DB and we update the new movie list that we get from Api with this value
            val movieEntitiesFromApi = movieListFromApi.results.map { movieDto ->
                val isAlreadyFavorite =
                    movieDto.id?.let { movieDatabase?.movieDao()?.isInPocketList(it) }
                        ?: false
                movieDto.toMovieEntity(isFavorite = isAlreadyFavorite)
            }

            // We check if the content of the movie list from DB is different from what we get from Api
            val forceFetchFromRemote =
                movieListFromDB?.map { it.id }?.toSet() != movieEntitiesFromApi.map { it.id }.toSet()

            // Get movie list from Api in case our DB is empty or if there is update in api
            if (!movieListFromDB.isNullOrEmpty() && !forceFetchFromRemote) {
                // Emit the state success with data
                emit(Resource.Success(movieListFromDB.map { movieEntity -> movieEntity.toMovie() }))
            } else {
                // Saving movies in the local DB
                movieDatabase?.movieDao()?.upsertMovieList(movieEntitiesFromApi)
                // Emit the state success with data
                emit(Resource.Success(movieEntitiesFromApi.map { movieEntity -> movieEntity.toMovie() }))
            }
        } catch (e: Exception) {
            e.printStackTrace()
            // Emit the state error with the appropriate message
            emit(Resource.Error(message = "Error loading movies"))
        }
    }

    // Get movie details function
    fun getMovieDetails(movieId: Int): Flow<Resource<Movie>> = flow {
        // Emit the state loading to true
        emit(Resource.Loading(true))
        val movieFromDB = movieDatabase?.movieDao()?.getMovieById(movieId)
        try {
            val movieDetailDto = movieApi.getMovieDetail(movieId, Constants.API_KEY)
            var movieEntity = movieDetailDto.toMovieEntity()

            // Checking if the current movie is favorite and keep its state
            if (movieFromDB != null) {
                movieEntity = movieEntity.copy(isFavorite = movieFromDB.isFavorite)
            }

            // Saving movies in the local DB
            movieDatabase?.movieDao()?.upsertMovie(movieEntity)
            // Emit the state success with data
            emit(Resource.Success(movieEntity.toMovie()))
        } catch (e: Exception) {
            e.printStackTrace()
            // Emit the state error with the appropriate message
            emit(Resource.Error(message = "Error loading movies"))
        }
    }

   // Get pocket movie list function
   fun getPocketList(): Flow<Resource<List<Movie>>>  = flow {
        try {
            val pocketFromDB = movieDatabase?.movieDao()?.getPocketList()

            if (pocketFromDB != null) {
                // Emit the state success with data (pocket list)
                emit(Resource.Success(pocketFromDB.map { it.toMovie() }))
            }else{
                // Emit the state success with data (empty list)
                emit(Resource.Success(listOf()))
            }
        } catch (e: Exception) {
            e.printStackTrace()
            // Emit the state error with the appropriate message
            emit(Resource.Error(message = "Error loading pocket list"))
        }
   }

    // Toggle movie function
    fun toggleMoviePocket(movie: Movie) :  Flow<Resource<Movie>> = flow  {
        try {
            // Get the current value of "isFavorite" of the selected movie
            val currentFavoriteState = movieDatabase?.movieDao()?.isInPocketList(movie.id)

            // Update the movie with the new value of "isFavorite"
            currentFavoriteState?.let { currentState ->
                val updatedMovie = movie.copy(isFavorite = !currentState)
                movieDatabase?.movieDao()?.upsertMovie(movie = updatedMovie.toMovieEntity())
                // Emit the state success with data
                emit(Resource.Success(updatedMovie))
            }?: emit(Resource.Error("Movie not found in DB"))

        } catch (e: Exception){
            e.printStackTrace()
            // Emit the state error with the appropriate message
            emit(Resource.Error(message = "Error while toggling movie"))
        }
    }

   // Get the filtered movie list function
   fun getFilteredMovieList(searchKey: String): Flow<Resource<List<Movie>>>  = flow {
        // Wrapping the value of searchKey so that we can used in the query
        val pattern = "%${searchKey}%"
        try {
            // Get the filtered movie(s)
            val filtered = movieDatabase?.movieDao()?.findMovieByTitle(pattern)
            // Emit the state success with data
            emit(Resource.Success(filtered?.map { it.toMovie() } ?: listOf()))
        } catch (e: Exception) {
            e.printStackTrace()
            // Emit the state error with the appropriate message
            emit(Resource.Error(message = "Error while filtering movie"))
        }
    }

    // Get the filtered pocket list function
    fun getFilteredPocketList(searchKey: String): Flow<Resource<List<Movie>>>  = flow {
        // Wrapping the value of searchKey so that we can used in the query
        val pattern = "%${searchKey}%"
        try {
            // Get the filtered pocket movie(s)
            val filtered = movieDatabase?.movieDao()?.findPocketByTitle(pattern)
            // Emit the state success with data
            emit(Resource.Success(filtered?.map { it.toMovie() } ?: listOf()))
        } catch (e: Exception) {
            e.printStackTrace()
            // Emit the state error with the appropriate message
            emit(Resource.Error(message = "Error while filtering pocket movie"))
        }
    }

    // Get the movie list from DB function
    fun getMoviesFromDB(): Flow<Resource<List<Movie>>>  = flow {
        try {
            val moviesFromDB = movieDatabase?.movieDao()?.getMovieList() ?: emptyList()
            // Emit the state success with data
            emit(Resource.Success(moviesFromDB.map { it.toMovie() }))
        } catch (e: Exception) {
            e.printStackTrace()
            // Emit the state error with the appropriate message
            emit(Resource.Error(message = "Error fetching movies from DB"))
        }
    }
}
