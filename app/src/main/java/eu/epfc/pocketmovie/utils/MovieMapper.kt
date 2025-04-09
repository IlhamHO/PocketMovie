package eu.epfc.pocketmovie.utils

import eu.epfc.pocketmovie.data.database.MovieEntity
import eu.epfc.pocketmovie.data.network.MovieDto
import eu.epfc.pocketmovie.model.Movie

fun MovieDto.toMovieEntity() : MovieEntity{
    return MovieEntity(
        id = id ?: -1,
        adult = adult ?: false,
        backdrop_path = backdrop_path ?: "",
        original_language = original_language ?: "",
        original_title = original_title ?: "",
        overview = overview ?: "",
        popularity = popularity ?: 0.0,
        poster_path = poster_path ?: "",
        release_date = release_date ?: "",
        title = title ?: "",
        video = video ?: false,
        vote_average = vote_average ?: 0.0,
        vote_count = vote_count ?: 0
    )

}

fun MovieEntity.toMovie(): Movie {
    return  Movie(
        adult = adult ?: false,
        backdrop_path = backdrop_path ?: "",
        id = id ?: -1,
        original_language = original_language ?: "",
        original_title = original_title ?: "",
        overview = overview ?: "",
        popularity = popularity ?: 0.0,
        poster_path = poster_path ?: "",
        release_date = release_date ?: "",
        title = title ?: "",
        video = video ?: false,
        vote_average = vote_average ?: 0.0,
        vote_count = vote_count ?: 0
    )
}