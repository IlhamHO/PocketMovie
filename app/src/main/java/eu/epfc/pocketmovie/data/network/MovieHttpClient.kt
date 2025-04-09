package eu.epfc.pocketmovie.data.network


import eu.epfc.pocketmovie.utils.Constants
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface MovieHttpClient {

    @GET("movie/popular")
    suspend fun getPopularMovies(
        @Query("page") page: Int,
        @Query("api_key") apikey: String = Constants.API_KEY
    ) : MovieResponse
/*
    @GET("movie/{id}")
    suspend fun getMovieDetail(
        @Path("id") id: Int,
        @Query("api_key") apikey: String = Constants.API_KEY
    ) : MovieDto

 */

}