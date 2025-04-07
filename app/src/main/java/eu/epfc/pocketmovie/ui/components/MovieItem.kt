package eu.epfc.pocketmovie.ui.components

import android.inputmethodservice.Keyboard
import android.widget.ImageView
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.squareup.picasso.Picasso
import eu.epfc.pocketmovie.model.Movie

@Composable
fun MovieItem(movie: Movie, modifier: Modifier){
    Card(modifier = modifier
        .fillMaxWidth()
        .padding(8.dp)

    ) {
        Row( modifier = Modifier
            .fillMaxWidth()
            .height(150.dp)
            .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically

        ) {
            PicassoImage(
                url = movie.fullPosterPath,
                modifier = Modifier
                    .width(100.dp)
                    .fillMaxHeight()
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    text = movie.title,
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Rating : ${movie.vote_average}",
                    style = MaterialTheme.typography.bodyMedium
                )
            }


        }

    }
}

@Composable
fun PicassoImage(url: String, modifier: Modifier = Modifier) {
    AndroidView(
        factory = { context ->
            ImageView(context).apply {
                scaleType = ImageView.ScaleType.CENTER_CROP
            }
        },
        modifier = modifier,
        update = {
            Picasso.get().load(url).into(it)
        }
    )
}
