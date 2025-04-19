package eu.epfc.pocketmovie.ui.screens

import android.annotation.SuppressLint
import android.graphics.Paint.Align
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import eu.epfc.pocketmovie.model.Movie
import eu.epfc.pocketmovie.ui.components.PicassoImage
import eu.epfc.pocketmovie.viewModel.MovieViewModel

@SuppressLint("DefaultLocale")
@Composable
fun MovieDetailScreen(movieViewModel: MovieViewModel, modifier: Modifier){
    val movie : Movie? = movieViewModel.selectedMovie.value
    val isPocket = remember {  movieViewModel.isPocket }

    LaunchedEffect(movie) {
        isPocket.value = movie?.isFavorite ?: false
    }

    Surface( modifier = Modifier.fillMaxSize()) {
        Column()
        {

            Column {
                movie?.let { PicassoImage(url = it.fullBackdropPath, modifier = Modifier.fillMaxWidth().height(230.dp)) }
            }

            Spacer(modifier = Modifier.height(8.dp))

            movie?.let {
                Text( text = it.title.uppercase(),
                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                    color = Color.White,
                    modifier = Modifier.padding(start = 10.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween)
            {
                movie?.let { Text(text = it.release_date, color = Color.White, modifier = modifier) }
                movie?.let { Text(text = movie.genres.joinToString ("-"), maxLines = 1, color = Color.White, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f).padding(horizontal = 8.dp), fontSize = 12.sp)}
                movie?.let {Text(text = String.format("%.1f", movie.vote_average), color = Color.White, modifier = modifier)}
            }

            Spacer(modifier = Modifier.height(10.dp))

            movie?.let {
                Text(text = it.overview,
                     color = Color.White,
                     style = MaterialTheme.typography.bodyLarge,
                     textAlign = TextAlign.Justify,
                     modifier = Modifier.padding(start = 10.dp))
            }

            Row(modifier = Modifier.fillMaxWidth().fillMaxHeight(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.End)
            {
                Box(modifier = Modifier.border(width = 3.dp, color = Color.White, shape = RoundedCornerShape(4.dp))
                    .size(20.dp,20.dp)
                    .padding(5.dp))
                {
                    Checkbox(
                        checked = isPocket.value,
                        onCheckedChange = { checked ->
                            isPocket.value = checked
                            movie?.copy(isFavorite = checked)?.let {
                                movieViewModel.toggleMoviePocket(it)
                            }
                        }
                    )
                }
                Text(text = "Pocket", color = Color.White, modifier = Modifier.padding(8.dp), fontWeight = FontWeight.Bold)
            }

        }

    }
}