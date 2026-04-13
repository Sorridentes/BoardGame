package br.com.fiap.rm552857.boardgame.features.boardgame.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.fiap.rm552857.boardgame.features.boardgame.data.local.repository.getAllImg
import br.com.fiap.rm552857.boardgame.ui.theme.BoardGameTheme

@Composable
fun ChooiceImagesGames(onClick: ((Int) -> Unit)? = null) {

    var imageGameState by remember { mutableStateOf(getAllImg()) }

    Column(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(imageGameState){ img ->
                ImageGameOption(image = img,
                    onClick = {onClick?.invoke(img)})
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ChooiceImagesGamesPreview () {
    BoardGameTheme {
        ChooiceImagesGames { }
    }
}