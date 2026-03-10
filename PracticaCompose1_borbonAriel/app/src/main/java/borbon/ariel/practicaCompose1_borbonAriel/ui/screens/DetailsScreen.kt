package borbon.ariel.practicaCompose1_borbonAriel.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import borbon.ariel.practicaCompose1_borbonAriel.model.sampleFilms


@Composable
fun DetailsScreen(filmId: Int){
    val film = sampleFilms.find { it.id == filmId }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (film != null) {
            Text(
                text = film.title,
                style = MaterialTheme.typography.headlineLarge,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp))
            Image(
                painter = painterResource(id = film.imageRes),
                contentDescription = film.title,
                modifier = Modifier.size(250.dp)
            )
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "Descripcion:",
                style = MaterialTheme.typography.headlineMedium


            )
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = film.description,
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Justify
            )
        } else {
            Text(text = "Película no encontrada")
        }
    }
}



@Preview(showBackground = true)
@Composable
fun PreviewDetailsScree(){
    DetailsScreen(1)
}
