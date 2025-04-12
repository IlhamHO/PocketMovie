package eu.epfc.pocketmovie.ui.screens

import android.util.Log
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import eu.epfc.pocketmovie.R
import eu.epfc.pocketmovie.viewModel.MovieViewModel
import eu.epfc.pocketmovie.utils.NavigationScreen
import eu.epfc.pocketmovie.viewModel.MovieViewModelFactory
import eu.epfc.pocketmovie.viewModel.PocketViewModel

@Composable
fun MainScreen(){
    val context = LocalContext.current.applicationContext
    val viewModelFactory = MovieViewModelFactory(context)
    val movieViewModel: MovieViewModel = viewModel(factory = viewModelFactory)
    val pocketViewModel: PocketViewModel = viewModel()
    val navController = rememberNavController()

    Scaffold(
        topBar = {PocketMovieAppBar(navController)},
        bottomBar = { PocketMovieBottomBar(navController)}
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = NavigationScreen.RecentMovies.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(route = NavigationScreen.RecentMovies.route) {
                MovieListScreen(movieViewModel = movieViewModel,
                                onMovieClick = { movie ->
                                    Log.d("Navigation", "Navigating to details with movieId: ${movie.id}")

                                     navController.navigate(NavigationScreen.MovieDetails.createRoute(movie.id))
                                },

                                modifier = Modifier.padding(5.dp))
            }
            composable(route = NavigationScreen.PocketMovies.route) {
                PocketListScreen(movieViewModel = movieViewModel,
                                onMovieClick = { movie ->
                                    Log.d("Navigation", "Navigating to details with movieId: ${movie.id}")

                                    navController.navigate(NavigationScreen.MovieDetails.createRoute(movie.id))
                                },
                                modifier = Modifier.padding(5.dp))
            }
            composable(route = NavigationScreen.MovieDetails.route){
                MovieDetailScreen(movieViewModel = movieViewModel,modifier = Modifier.padding(5.dp))
            }
            composable(route = NavigationScreen.About.route) {
                AboutScreen()
            }
        }
    }

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PocketMovieAppBar(navController: NavController){
    TopAppBar(
        title = { Text(text = stringResource(id = R.string.app_name))},
        colors = TopAppBarDefaults.mediumTopAppBarColors(
            containerColor = Color.Black,
            titleContentColor = Color.White,
            actionIconContentColor = Color.White
        ),
        modifier = Modifier.fillMaxWidth(),
        actions =  {
            IconButton(onClick = { }) {
                Icon(
                    imageVector = Icons.Filled.Search,
                    contentDescription = "search movies"
                )
            }
            IconButton(onClick = { navController.navigate(NavigationScreen.About.route) }) {
                Icon(
                    imageVector = Icons.Outlined.Info,
                    contentDescription = "navigate to AboutScreen"
                )
            }
        }
    )
}

@Composable
fun PocketMovieBottomBar(navController: NavController){
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationBar(containerColor = Color.Black, contentColor = Color.White) {
        NavigationBarItem(  selected = currentRoute == NavigationScreen.RecentMovies.route,
                            onClick = { navController.navigate(NavigationScreen.RecentMovies.route)},
                            icon = {Icon( imageVector = Icons.Filled.PlayArrow,
                                          contentDescription = "Recent Movies")},
                            label = { Text("Recent Movies", color = Color.White) }
        )

        NavigationBarItem(  selected = currentRoute == NavigationScreen.PocketMovies.route,
                            onClick = {navController.navigate(NavigationScreen.PocketMovies.route)},
                            icon = { Icon( imageVector = Icons.Filled.Star,
                                           contentDescription = "Pocket Movies")},
                            label = { Text("Pocket", color = Color.White) }
        )
    }
}