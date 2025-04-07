package eu.epfc.pocketmovie.data.network

import com.squareup.moshi.Json

data class MovieResponse(
    @Json(name = "page") val page: Int,
    @Json(name = "results") val results: List<MovieDto>
)
