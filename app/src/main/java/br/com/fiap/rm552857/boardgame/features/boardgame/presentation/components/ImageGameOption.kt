package br.com.fiap.rm552857.boardgame.features.boardgame.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.fiap.rm552857.boardgame.R
import br.com.fiap.rm552857.boardgame.ui.theme.BoardGameTheme

@Composable
fun ImageGameOption(
    image: Int = R.drawable.lunar,
    onClick: ((Int) -> Unit)? = null
) {
    Card(
        shape = CircleShape,
        modifier = Modifier
            .size(90.dp)
            .clickable(enabled = onClick != null) {
                onClick?.invoke(image)
            }
            .border(width = 1.dp,
                color = Color(0xFFD3D3D3),
                shape = CircleShape),
        elevation = CardDefaults.cardElevation(defaultElevation = 20.dp),
        colors = CardColors(
            Color.White,
            Color.White,
            Color.White,
            Color.White
        )
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                modifier = Modifier.height(100.dp),
                painter = painterResource(image),
                contentDescription = "Imagem do Jogo"
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ImageGameOptionPreview() {
    BoardGameTheme {
        ImageGameOption { }
    }
}