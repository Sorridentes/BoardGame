package br.com.fiap.rm552857.boardgame.features.boardgame.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.fiap.rm552857.boardgame.ui.theme.BoardGameTheme
import br.com.fiap.rm552857.boardgame.ui.theme.Purple40
import br.com.fiap.rm552857.boardgame.ui.theme.PurpleGrey80

@Composable
fun AddFloatingButton(onClick: () -> Unit) {
    FloatingActionButton(onClick = onClick,
        containerColor = Purple40,
        contentColor = PurpleGrey80,
        shape = CircleShape
    ) {
        Icon(Icons.Default.Add,
            contentDescription = null,
            modifier = Modifier.size(30.dp))
    }
}

@Preview
@Composable
private fun AddFloatingButtonPreview() {
    BoardGameTheme {
        AddFloatingButton {  }
    }
}