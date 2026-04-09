package br.com.fiap.rm552857.boardgame.features.boardgame.data.local.repository

import br.com.fiap.rm552857.boardgame.features.boardgame.data.local.dao.GameDao
import br.com.fiap.rm552857.boardgame.features.boardgame.data.local.entity.Game

class GameRepository(
    private val dao: GameDao
) {
    val games = dao.getAll()

    suspend fun insert(game: Game) {
        dao.insert(game)
    }

    suspend fun delete(game: Game) {
        dao.delete(game)
    }

    suspend fun update(game: Game) {
        dao.update(game)
    }

    suspend fun clearAll() {
        dao.clearAll()
    }
}