package br.com.fiap.rm552857.boardgame

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.room.Room
import br.com.fiap.rm552857.boardgame.features.boardgame.data.local.db.AppDatabase
import br.com.fiap.rm552857.boardgame.features.boardgame.data.local.repository.GameRepository
import br.com.fiap.rm552857.boardgame.features.boardgame.presentation.screens.GameScreen
import br.com.fiap.rm552857.boardgame.features.boardgame.presentation.screens.GameViewModel
import br.com.fiap.rm552857.boardgame.ui.theme.BoardGameTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "game_db"
        ).build()

        val repository = GameRepository(db.gameDao())

        val viewModel = GameViewModel(repository)

        setContent {
            BoardGameTheme {
                Surface(modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    GameScreen(viewModel)
                }
            }
        }
    }
}
