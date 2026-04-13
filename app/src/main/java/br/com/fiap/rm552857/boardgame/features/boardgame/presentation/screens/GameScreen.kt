package br.com.fiap.rm552857.boardgame.features.boardgame.presentation.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.room.Room
import br.com.fiap.rm552857.boardgame.features.boardgame.data.local.db.AppDatabase
import br.com.fiap.rm552857.boardgame.features.boardgame.data.local.entity.Game
import br.com.fiap.rm552857.boardgame.features.boardgame.data.local.repository.GameRepository
import br.com.fiap.rm552857.boardgame.features.boardgame.presentation.components.AddFloatingButton
import br.com.fiap.rm552857.boardgame.features.boardgame.presentation.components.BoardGameDialog
import br.com.fiap.rm552857.boardgame.features.boardgame.presentation.components.BoardGameLogo
import br.com.fiap.rm552857.boardgame.features.boardgame.presentation.components.EmptyState
import br.com.fiap.rm552857.boardgame.features.boardgame.presentation.components.GameCard
import br.com.fiap.rm552857.boardgame.features.boardgame.presentation.components.GameListHeader
import br.com.fiap.rm552857.boardgame.ui.theme.BoardGameTheme

@Composable
fun GameScreen(
    viewModel: GameViewModel
) {
    val games by viewModel.games.collectAsState(initial = emptyList())
    var showDialog by remember { mutableStateOf(false) }
    var editingGame by remember { mutableStateOf<Game?>(null) }

    Scaffold(
        floatingActionButton = {
            AddFloatingButton {
                editingGame = null
                showDialog = true
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            BoardGameLogo()
            Spacer(Modifier.height(24.dp))
            if (games.isEmpty()) {
                EmptyState()
            } else {
                Column(modifier = Modifier.fillMaxSize()) {
                    GameListHeader(games.size) { viewModel.clearAllGames() }
                    LazyVerticalGrid(
                        columns = GridCells.Adaptive(minSize = 152.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        items(items = games) { game ->
                            GameCard(
                                game = game,
                                onEdit = {
                                    editingGame = game
                                    showDialog = true
                                },
                                onDelete = { viewModel.removeGame(game) })
                        }
                    }
                }
            }
        }
        if (showDialog) {
            val gameToEdit = editingGame
            BoardGameDialog(
                gameToEdit = gameToEdit,
                onDimiss = { showDialog = false },
                onConfirm = { name, description, img ->
                    if (gameToEdit == null) {
                        viewModel.addGame(name, description, img)
                    } else {
                        viewModel.modifyGame(gameToEdit)
                    }
                    showDialog = false
                    editingGame = null
                }
            )
        }
    }
}