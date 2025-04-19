package eu.epfc.pocketmovie.data.database
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Upsert

@Dao
interface MovieDao {

    @Query("SELECT * FROM movies")
    suspend fun getMovieList(): List<MovieEntity>

    @Query("SELECT * FROM movies WHERE id = :id")
    suspend fun getMovieById(id: Int): MovieEntity

    @Upsert
    suspend fun upsertMovie(movie: MovieEntity)

    @Upsert
    suspend fun upsertMovieList(movies: List<MovieEntity>)

    @Query("SELECT isFavorite FROM movies WHERE id = :id")
    suspend fun isInPocketList(id: Int) : Boolean

    @Query("SELECT * FROM movies WHERE isFavorite = 1")
    suspend fun getPocketList() : List<MovieEntity>

    @Query("UPDATE movies SET isFavorite = :isFavorite WHERE id = :movieId")
    suspend fun updateMovieFavoriteStatus(movieId: Int, isFavorite: Boolean)

    @Query("SELECT * FROM movies WHERE title LIKE :search COLLATE NOCASE")
    suspend fun findMovieByTitle(search: String): List<MovieEntity>

    @Query("SELECT * FROM movies WHERE title LIKE :search COLLATE NOCASE AND isFavorite = 1")
    suspend fun findPocketByTitle(search: String): List<MovieEntity>
}
