package eu.epfc.pocketmovie.utils

sealed class NavigationScreen(val route: String) {
    object RecentMovies : NavigationScreen("recent_movies")
    object PocketMovies : NavigationScreen("pocket_movies")
    object MovieDetails : NavigationScreen("movie_details/{movieId}") {
        fun createRoute(movieId: Int) = "movie_details/$movieId"
    }
    object About : NavigationScreen("about")
}
