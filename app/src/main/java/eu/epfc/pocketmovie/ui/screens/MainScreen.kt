package eu.epfc.pocketmovie.ui.screens

import android.content.Context
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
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
import eu.epfc.pocketmovie.utils.NavigationBar
import eu.epfc.pocketmovie.viewModel.MovieDetailViewModel
import eu.epfc.pocketmovie.viewModel.MovieDetailViewModelFactory
import eu.epfc.pocketmovie.viewModel.MovieViewModelFactory
import eu.epfc.pocketmovie.viewModel.PocketViewModel


@Composable
fun MainScreen(){
    val context = LocalContext.current.applicationContext
    val movieViewModelFactory = MovieViewModelFactory(context)
    val movieViewModel: MovieViewModel = viewModel(factory = movieViewModelFactory)
    val pocketViewModel: PocketViewModel = viewModel()

    val navController = rememberNavController()
    val isSearching: MutableState<Boolean> = rememberSaveable { mutableStateOf(false) }
    val isGrid: MutableState<Boolean> = rememberSaveable { mutableStateOf(false) }
    var movieId by rememberSaveable { mutableIntStateOf(-1) }

    Scaffold(
        topBar = {PocketMovieAppBar(navController, isSearching, movieViewModel,pocketViewModel, context)},
        bottomBar = { PocketMovieBottomBar(navController, isSearching, movieViewModel, pocketViewModel)}
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = NavigationBar.RecentMovies.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(route = NavigationBar.RecentMovies.route) {
                MovieListScreen(
                    movieViewModel = movieViewModel,
                                onMovieClick = { movie ->
                                    Log.d("Navigation", "Navigating to details with movieId: ${movie.id}")
                                    movieId = movie.id
                                    navController.navigate(NavigationBar.MovieDetails.createRoute(movie.id))
                                },
                                isSearching = isSearching.value,
                                isGrid = isGrid,
                                modifier = Modifier.padding(5.dp))
            }
            composable(route = NavigationBar.PocketMovies.route) {
                PocketListScreen(pocketViewModel = pocketViewModel,
                                 onMovieClick = { movie ->
                                     Log.d("Navigation", "Navigating to details with movieId: ${movie.id}")
                                     movieId = movie.id
                                     navController.navigate(NavigationBar.MovieDetails.createRoute(movie.id))
                                 },
                                isSearching = isSearching.value,
                                isGrid = isGrid)
            }
            composable(route = NavigationBar.MovieDetails.route){

                val movieDetailViewModelFactory = MovieDetailViewModelFactory(movieId)
                val movieDetailViewModel: MovieDetailViewModel = viewModel(factory = movieDetailViewModelFactory)

                MovieDetailScreen( movieDetailViewModel = movieDetailViewModel,
                                   pocketViewModel = pocketViewModel,
                                   modifier = Modifier.padding(5.dp))
            }
            composable(route = NavigationBar.About.route) {
                AboutScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PocketMovieAppBar(navController: NavController, isSearching: MutableState<Boolean>, movieViewModel: MovieViewModel, pocketViewModel: PocketViewModel, context: Context){
    var text by rememberSaveable { mutableStateOf("") }
    var expanded by rememberSaveable { mutableStateOf(false) }

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val isInDetailOrAbout = currentRoute == NavigationBar.MovieDetails.route ||
                            currentRoute == NavigationBar.About.route

    val isInAbout = currentRoute == NavigationBar.About.route

    val isInPocket = currentRoute == NavigationBar.PocketMovies.route

    val isInRecentMovies = currentRoute == NavigationBar.RecentMovies.route

    val isInDetailMovie = currentRoute == NavigationBar.MovieDetails.route

    LaunchedEffect(isSearching.value) {
        if (isSearching.value) {
            text = ""
        }
    }
    if (isSearching.value && !isInDetailMovie) {
        Row(verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth().height(100.dp).background(Color.Black))
        {
            IconButton( onClick = { isSearching.value = false
                                    if(isInPocket){
                                        navController.navigate(NavigationBar.PocketMovies.route)
                                    }
                                    if(isInRecentMovies){
                                        navController.navigate(NavigationBar.RecentMovies.route)
                                    }
            },
                modifier = Modifier.align(Alignment.CenterVertically)) {
                Icon(
                    imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                    contentDescription = "navigate to MainScreen"
                )
            }

            SearchBar(
                modifier = Modifier.weight(1f).padding(end = 8.dp),
                query = text,
                onQueryChange = {
                    text = it
                    if(isInPocket) pocketViewModel.updateSearchQuery(it)
                    if(isInRecentMovies) movieViewModel.updateSearchQuery(it)
                },
                onSearch = {
                    if (text.isNotBlank()) {
                        if(isInPocket) {
                            pocketViewModel.searchQuery.value = text
                            pocketViewModel.updateSearchQuery(text)
                        }
                        if(isInRecentMovies) {
                            movieViewModel.searchQuery.value = text
                            movieViewModel.updateSearchQuery(text)
                        }
                        expanded = false
                    } else {
                        Toast.makeText(context, "Enter the text", Toast.LENGTH_LONG).show()
                    }
                },
                placeholder = { Text("Enter the text" ) },
                leadingIcon =  {Icon(Icons.Default.Search, contentDescription = null)},
                trailingIcon = {
                    Icon(Icons.Default.MoreVert, contentDescription = null)
                },
                active = expanded,
                onActiveChange = {}
            ){}
        }

    } else {

        TopAppBar(
            title = { Text(text = stringResource(id = R.string.app_name)) },
            colors = TopAppBarDefaults.mediumTopAppBarColors(
                containerColor = Color.Black,
                titleContentColor = Color.White,
                actionIconContentColor = Color.White
            ),
            modifier = Modifier.fillMaxWidth(),
            actions = {
                if(!isSearching.value) {
                    if(!isInDetailOrAbout) {
                        IconButton(
                            onClick = {
                                isSearching.value = true

                                if (isInPocket) pocketViewModel.updateSearchQuery("")
                                if (isInRecentMovies) movieViewModel.updateSearchQuery("")
                            }
                        )
                        {
                            Icon(
                                imageVector = Icons.Filled.Search,
                                contentDescription = "search movies"
                            )
                        }
                    }
                }
                IconButton(onClick = { navController.navigate(NavigationBar.About.route) }) {
                    Icon(
                        imageVector = Icons.Outlined.Info,
                        contentDescription = "navigate to AboutScreen",
                        tint = if(isInAbout) MaterialTheme.colorScheme.secondary else Color.White
                    )
                }
            }
        )
    }
}

@Composable
fun PocketMovieBottomBar(navController: NavController, isSearching: MutableState<Boolean>, movieViewModel: MovieViewModel, pocketViewModel: PocketViewModel){
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val isInDetailMovie = currentRoute == NavigationBar.MovieDetails.route
    val isInRecentMovies = currentRoute == NavigationBar.RecentMovies.route
    val isInPocketMovies = currentRoute == NavigationBar.PocketMovies.route

    if(!isSearching.value || isInDetailMovie) {
        NavigationBar(containerColor = Color.Black, contentColor = Color.White) {
            NavigationBarItem(selected = currentRoute == NavigationBar.RecentMovies.route,
                onClick = {
                    isSearching.value = false
                    movieViewModel.updateSearchQuery("")
                    navController.navigate(NavigationBar.RecentMovies.route)
                },
                icon = {
                    Icon(
                        imageVector = Icons.Filled.PlayArrow,
                        contentDescription = "Recent Movies",
                        tint = if(isInRecentMovies) MaterialTheme.colorScheme.secondary else Color.White)

                },
                label = { Text("Recent Movies", color = if(isInRecentMovies) MaterialTheme.colorScheme.secondary else Color.White) }
            )

            NavigationBarItem(selected = currentRoute == NavigationBar.PocketMovies.route,
                onClick = {
                    isSearching.value = false
                    pocketViewModel.updateSearchQuery("")
                    navController.navigate(NavigationBar.PocketMovies.route)
                },
                icon = {
                    Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = "Pocket Movies",
                        tint = if(isInPocketMovies) MaterialTheme.colorScheme.secondary else Color.White
                    )
                },
                label = { Text("Pocket",  color = if(isInPocketMovies) MaterialTheme.colorScheme.secondary else Color.White) }
            )
        }
    }
}