package eu.epfc.pocketmovie.ui.components

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import eu.epfc.pocketmovie.model.Movie

@SuppressLint("DefaultLocale")
@Composable
fun MovieItem(movie: Movie, onClick: () -> Unit, isGrid: Boolean, modifier: Modifier){
    if (isGrid) {
        Card(
            modifier = modifier
                .padding(5.dp)
                .fillMaxWidth()
                .clickable { onClick() },
            shape = RoundedCornerShape(12.dp),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Column(
                modifier = Modifier
                    .background(brush = Brush.linearGradient(
                        colors = listOf(Color(0xFF01b4e4),  Color(0xFF052c65)),
                        start = Offset.Zero,
                        end = Offset.Infinite
                    )),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                PicassoImage(
                    url = movie.fullPosterPath,
                    modifier = Modifier
                        .height(280.dp)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = movie.title,
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.secondary,
                    textAlign = TextAlign.Center,
                    maxLines = 2
                )
            }
        }
    } else {
        Card(modifier = modifier
        .fillMaxWidth()
        .clickable { onClick() }
        .padding(4.dp)
        ) {
            Row( modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
                .background(brush = Brush.linearGradient(
                    colors = listOf(Color(0xFF01b4e4),  Color(0xFF052c65)),
                    start = Offset.Zero,
                    end = Offset.Infinite
                )),
                verticalAlignment = Alignment.CenterVertically

            ) {
                PicassoImage(
                    url = movie.fullPosterPath,
                    modifier = Modifier
                        .width(120.dp)
                        .fillMaxHeight()
                        .clip(RoundedCornerShape(8.dp))
                )

                Spacer(modifier = Modifier.width(16.dp))

                Column {
                    Text(
                        text = movie.title,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.secondary
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "Rating : "+ String.format("%.1f", movie.vote_average),
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}

