package eu.epfc.pocketmovie.utils

import eu.epfc.pocketmovie.data.database.MovieEntity
import eu.epfc.pocketmovie.data.network.MovieDetailDto
import eu.epfc.pocketmovie.data.network.MovieDto
import eu.epfc.pocketmovie.model.Movie


fun MovieDto.toMovieEntity(isFavorite: Boolean = false) : MovieEntity{
    return MovieEntity(
        id = id ?: -1,
        title = title ?: "",
        overview = overview ?: "",
        poster_path = poster_path ?: "",
        backdrop_path = backdrop_path ?: "",
        release_date = release_date ?: "",
        vote_average = vote_average ?: 0.0,
        vote_count = vote_count ?: 0,
        adult = adult ?: false,
        original_language = original_language ?: "",
        original_title = original_title ?: "",
        popularity = popularity ?: 0.0,
        video = video ?: false,
        isFavorite = isFavorite
    )

}


fun MovieDetailDto.toMovieEntity(isFavorite: Boolean = false) : MovieEntity {
    return MovieEntity(
        id = id,
        title = title,
        overview = overview,
        poster_path = poster_path,
        backdrop_path = backdrop_path,
        release_date = release_date,
        vote_average = vote_average,
        vote_count = vote_count,
        adult = adult ?: false,
        original_language = original_language ?: "",
        original_title = original_title ?: "",
        popularity = popularity ?: 0.0,
        video = video ?: false,
        genres = genres.map { it.name },
        isFavorite = isFavorite)
}


fun MovieEntity.toMovie(): Movie {
    return  Movie(
        id = id,
        title = title,
        overview = overview,
        poster_path = poster_path ?: "",
        backdrop_path = backdrop_path ?: "",
        release_date = release_date,
        vote_average = vote_average,
        vote_count = vote_count,
        adult = adult ?: false,
        original_language = original_language ?: "",
        original_title = original_title ?: "",
        popularity = popularity ?: 0.0,
        video = video ?: false,
        genres = genres,
        isFavorite = isFavorite
    )
}

fun Movie.toMovieEntity() : MovieEntity{
    return MovieEntity(
        id = this.id,
        title = this.title,
        overview = this.overview,
        poster_path = this.poster_path,
        backdrop_path = this.backdrop_path,
        release_date = this.release_date,
        vote_average = this.vote_average,
        vote_count = this.vote_count,
        adult = this.adult ?: false,
        original_language = this.original_language ?: "",
        original_title = this.original_title ?: "",
        popularity = this.popularity ?: 0.0,
        video = this.video ?: false,
        genres = this.genres,
        isFavorite = this.isFavorite)
}
