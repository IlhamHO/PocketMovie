package eu.epfc.pocketmovie.model

import android.content.Context
import eu.epfc.pocketmovie.data.database.MovieDatabase
import eu.epfc.pocketmovie.data.database.MovieEntity

object MovieRepository {
    private var database : MovieDatabase? = null

    fun initDatabase(context : Context){
        if(database == null) {
            database = MovieDatabase.getInstance(context)
        }
    }

    suspend fun getAllMovies() : List<MovieEntity>{
        database?.let{ theDatabase ->
            return theDatabase.movieDao().getMovieList()
        }
        return listOf()
    }
}