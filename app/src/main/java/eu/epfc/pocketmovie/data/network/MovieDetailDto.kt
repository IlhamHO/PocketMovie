package eu.epfc.pocketmovie.data.network

data class MovieDetailDto(
    val id: Int,
    val title: String,
    val overview: String,
    val poster_path: String?,
    val backdrop_path: String?,
    val release_date: String,
    val vote_average: Double,
    val vote_count: Int,
    val adult: Boolean?,
    val original_language: String?,
    val original_title: String?,
    val popularity: Double?,
    val video: Boolean?,
    val genres: List<GenreDto>
)
