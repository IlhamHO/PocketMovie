package eu.epfc.pocketmovie.utils

sealed class NavigationBar(val route: String) {
    object RecentMovies : NavigationBar("recent_movies")
    object PocketMovies : NavigationBar("pocket_movies")
    object MovieDetails : NavigationBar("movie_details/{movieId}") {
        fun createRoute(movieId: Int) = "movie_details/$movieId"
    }
    object About : NavigationBar("about")
}
