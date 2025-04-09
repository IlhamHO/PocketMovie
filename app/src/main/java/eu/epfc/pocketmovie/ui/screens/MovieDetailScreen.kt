package eu.epfc.pocketmovie.ui.screens

import android.graphics.Paint.Align
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.PointerIcon.Companion.Text
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import eu.epfc.pocketmovie.model.Movie
import eu.epfc.pocketmovie.ui.components.PicassoImage
import eu.epfc.pocketmovie.viewModel.MovieViewModel

@Composable
fun MovieDetailScreen(movieViewModel: MovieViewModel, modifier: Modifier){
 /*   val movie : Movie = movieViewModel.movie.value
Column(horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier.fillMaxSize()
            .background(Color.DarkGray)
   )
{

    PicassoImage(url = movie.fullPosterPath)

    Spacer(modifier = Modifier.height(5.dp))

    Text( text = movie.title,
          style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
          color = Color.White,
          modifier = modifier.align(Alignment.Start)
    )

    Spacer(modifier = Modifier.height(5.dp))

    Row(modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween)
    {

        Text(text = movie.release_date, color = Color.White,modifier = modifier)
        Text(text = movie.vote_average.toString(), color = Color.White,modifier = modifier)
    }
    Spacer(modifier = Modifier.height(5.dp))

    Text(text = movie.overview,
         color = Color.White,
         style = MaterialTheme.typography.bodyLarge,
         textAlign = TextAlign.Justify,
         modifier = modifier)

    Spacer(modifier = Modifier.height(5.dp))

    Row(  modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.Bottom,
          horizontalArrangement = Arrangement.End)
    {
        Checkbox(
            checked = true,
            onCheckedChange = {}
        )

    }
}

*/

}