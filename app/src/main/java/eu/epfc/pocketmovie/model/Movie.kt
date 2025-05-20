package eu.epfc.pocketmovie.model

data class Movie(
    val id: Int,
    val title: String,
    val overview: String,
    val poster_path: String?,
    val backdrop_path: String?,
    val vote_average: Double,
    val release_date: String,
    val vote_count: Int,
    val adult: Boolean?,
    val original_language: String?,
    val original_title: String?,
    val popularity: Double?,
    val video: Boolean?,
    val genres: List<String> = emptyList(),
    val isFavorite: Boolean = false
)
{
    val fullPosterPath: String
        get() = "https://image.tmdb.org/t/p/w500/$poster_path"

    val fullBackdropPath: String
        get() = "https://image.tmdb.org/t/p/w500/$backdrop_path"
}
