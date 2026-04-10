package br.com.fiap.rm552857.boardgame.features.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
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
fun BoardGameLogo() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            modifier = Modifier
                .height(150.dp)
                .padding(16.dp),
            painter = painterResource(R.drawable.logo),
            contentDescription = "Logo do BoardGame"
        )
        Text("BOARDGAME", color = Color(0xff0A425E))
    }
}

@Preview
@Composable
private fun BoardGameLogoPreview() {
    BoardGameTheme {
        BoardGameLogo()
    }
}