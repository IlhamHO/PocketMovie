package eu.epfc.pocketmovie.data.network

import eu.epfc.pocketmovie.utils.Constants
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

object MovieService {
    private const val baseURL = Constants.BASE_URL
    private const val API_KEY = Constants.API_KEY
    val movieClient : MovieHttpClient

    init {
        // create a converter JSON -> Kotlin
        val jsonConverter = MoshiConverterFactory.create()
        // create a Retrofit builder
        val retrofitBuilder : Retrofit.Builder =
            Retrofit.Builder().addConverterFactory(jsonConverter)
                .baseUrl(baseURL)
        // create a Retrofit instance
        val retrofit : Retrofit = retrofitBuilder.build()
        // create our client
        movieClient = retrofit.create(MovieHttpClient::class.java)
    }

}