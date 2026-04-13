package br.com.fiap.rm552857.boardgame.features.boardgame.presentation.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.fiap.rm552857.boardgame.features.boardgame.data.local.entity.Game
import br.com.fiap.rm552857.boardgame.features.boardgame.data.local.repository.GameRepository
import kotlinx.coroutines.launch

class GameViewModel(
    private val repository: GameRepository
) : ViewModel() {
    val games = repository.games
    fun addGame(name: String, description: String, img: Int) {
        viewModelScope.launch {
            repository.insert(Game(name = name, description = description, img = img))
        }
    }

    fun removeGame(game: Game) {
        viewModelScope.launch {
            repository.delete(game)
        }
    }

    fun modifyGame(game: Game) {
        viewModelScope.launch {
            repository.update(game)
        }
    }

    fun clearAllGames() {
        viewModelScope.launch {
            repository.clearAll()
        }
    }
}