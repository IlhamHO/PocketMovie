package eu.epfc.pocketmovie.data.database
import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert

@Dao
interface MovieDao {

    @Query("SELECT * FROM movie_table")
    suspend fun getMovieList(): List<MovieEntity>

    @Query("SELECT * FROM movie_table WHERE id = :id")
    suspend fun getMovieById(id: Int): MovieEntity

    @Upsert
    suspend fun upsertMovie(movie: MovieEntity)

    @Upsert
    suspend fun upsertMovieList(movies: List<MovieEntity>)
}
