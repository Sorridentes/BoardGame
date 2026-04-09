package br.com.fiap.rm552857.boardgame.features.boardgame.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import br.com.fiap.rm552857.boardgame.features.boardgame.data.local.dao.GameDao
import br.com.fiap.rm552857.boardgame.features.boardgame.data.local.entity.Game

@Database(entities = [Game::class], version = 1)
abstract class AppDatabase: RoomDatabase(){

    abstract fun gameDao(): GameDao
}