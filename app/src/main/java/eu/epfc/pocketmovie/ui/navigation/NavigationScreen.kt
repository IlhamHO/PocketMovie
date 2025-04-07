package eu.epfc.pocketmovie.ui.navigation

sealed class NavigationScreen(val route: String) {
    object RecentMovies : NavigationScreen("recent_movies")
    object Pocket : NavigationScreen("pocket")
    object MovieDetails : NavigationScreen("movie_details/{movieId}") {
        fun createRoute(movieId: Int) = "movie_details/$movieId"
    }
}
