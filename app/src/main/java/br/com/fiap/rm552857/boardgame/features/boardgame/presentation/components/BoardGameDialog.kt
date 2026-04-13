package br.com.fiap.rm552857.boardgame.features.boardgame.presentation.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import br.com.fiap.rm552857.boardgame.R
import br.com.fiap.rm552857.boardgame.features.boardgame.data.local.entity.Game
import br.com.fiap.rm552857.boardgame.ui.theme.BoardGameTheme
import br.com.fiap.rm552857.boardgame.ui.theme.Purple40
import br.com.fiap.rm552857.boardgame.ui.theme.PurpleGrey80

@Composable
fun BoardGameDialog(
    gameToEdit: Game? = null,
    onConfirm: (String, String, Int) -> Unit,
    onDimiss: () -> Unit
) {

    var selectedImg by remember { mutableIntStateOf(gameToEdit?.img ?: 0) }
    var inputNameGame by remember { mutableStateOf(gameToEdit?.name ?: "") }
    var inputDescriptionGame by remember { mutableStateOf(gameToEdit?.description ?: "") }

    AlertDialog(
        onDismissRequest = onDimiss,
        title = {
            Text(
                text = if (gameToEdit == null) " Novo Jogo" else " Editar Jogo"
            )
        },
        text = {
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
                        Text("Selecione uma imagem")
                        ChooiceImagesGames { imgClicked ->
                            selectedImg = imgClicked
                        }
                    } else {
                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.TopEnd
                        ) {
                            Image(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(150.dp),
                                painter = painterResource(selectedImg),
                                contentDescription = "Imagem do Jogo"
                            )
                            IconButton(onClick = { selectedImg = 0 }) {
                                Icon(
                                    imageVector = Icons.Default.Clear,
                                    contentDescription = null,
                                    tint = Color.Gray
                                )
                            }
                        }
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
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        disabledContainerColor = Color.White,
                        errorContainerColor = Color.White,
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onConfirm(inputNameGame,inputDescriptionGame, selectedImg

                    )
                    onDimiss()
                },
                enabled = (selectedImg != 0 && inputNameGame != "" && inputDescriptionGame != ""),
                colors = ButtonColors(
                    containerColor = Purple40,
                    contentColor = PurpleGrey80,
                    disabledContainerColor = Color(0xFF33058F),
                    disabledContentColor = Color(0xFF817C86)
                )
            ) {
                if (gameToEdit == null) {
                    Text("Adicionar")
                } else {
                    Text("Atualizar")
                }
            }
        },
        dismissButton = {
            Button(
                onClick = onDimiss,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White,
                    contentColor = Purple40,
                ),
                border = BorderStroke(
                    width = 1.dp,
                    color = Purple40
                )
            ) { Text("Cancelar") }
        }
    )
}


@Preview(showBackground = true)
@Composable
private fun BoardGameDialogPreview() {
    BoardGameTheme {
        BoardGameDialog(onDimiss = {}, onConfirm = {_, _, _ -> })
    }
}