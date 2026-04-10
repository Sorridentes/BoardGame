package br.com.fiap.rm552857.boardgame.features.boardgame.presentation.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.fiap.rm552857.boardgame.features.boardgame.data.local.entity.Game
import br.com.fiap.rm552857.boardgame.ui.theme.BoardGameTheme
import br.com.fiap.rm552857.boardgame.ui.theme.Purple40
import br.com.fiap.rm552857.boardgame.ui.theme.PurpleGrey40

@Composable
fun AddBoardGame(onAddGame: () -> Unit) {

    var selectedImg by remember { mutableIntStateOf(0) }
    var inputNameGame by remember { mutableStateOf("") }
    var inputDescriptionGame by remember { mutableStateOf("") }
    var game: Game

    Column(
        modifier = Modifier.padding(20.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Column(
            Modifier
                .fillMaxWidth()
                .height(150.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            if (selectedImg == 0) {
                ChooiceImagesGames { imgClicked ->
                    selectedImg = imgClicked
                }
            } else {
                Row(modifier = Modifier.fillMaxWidth()) {
                    Spacer(modifier = Modifier.weight(1f))
                    IconButton(onClick = { selectedImg = 0 }) {
                        Icon(Icons.Default.Clear, contentDescription = null)
                    }
                }
                Image(
                    modifier = Modifier.height(150.dp),
                    painter = painterResource(selectedImg),
                    contentDescription = "Imagem do Jogo"
                )
            }
        }
        TextField(
            value = inputNameGame,
            onValueChange = { inputNameGame = it },
            label = { Text("Nome do Jogo") },
            singleLine = true,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                disabledContainerColor = Color.White,
                errorContainerColor = Color.White,
            ),
            modifier = Modifier.fillMaxWidth()
        )

        TextField(
            value = inputDescriptionGame,
            onValueChange = { inputDescriptionGame = it },
            label = { Text("Descrição do Jogo") },
            singleLine = true,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                disabledContainerColor = Color.White,
                errorContainerColor = Color.White,
            ),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(45.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(
                onClick = {
                    selectedImg = 0
                    inputNameGame = ""
                    inputDescriptionGame = ""
                },
                enabled = (selectedImg != 0 || inputNameGame != "" || inputDescriptionGame != ""),
                modifier = Modifier.weight(1f),
                colors = ButtonColors(
                    containerColor = Color.White,
                    contentColor = Purple40,
                    disabledContainerColor = Color.White,
                    disabledContentColor = Color.Gray
                ),
                border = BorderStroke(
                    width = 1.dp,
                    color = if (
                        selectedImg != 0 ||
                        inputNameGame != "" ||
                        inputDescriptionGame != ""
                    ) Purple40
                    else Color.Gray
                )
            ) { Text("Limpar") }
            Button(
                onClick = onAddGame,
                enabled = (selectedImg != 0 && inputNameGame != "" && inputDescriptionGame != ""),
                modifier = Modifier.weight(1f),
                colors = ButtonColors(
                    containerColor = Purple40,
                    contentColor = PurpleGrey40,
                    disabledContainerColor = Color(0xFF33058F),
                    disabledContentColor = Color(0xFF817C86)
                )
            ) { Text("Adicionar") }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AddBoardGamePreview() {
    BoardGameTheme {
        AddBoardGame { }
    }
}