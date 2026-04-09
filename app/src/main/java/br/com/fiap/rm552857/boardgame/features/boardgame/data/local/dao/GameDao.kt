package br.com.fiap.rm552857.boardgame.features.boardgame.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import br.com.fiap.rm552857.boardgame.features.boardgame.data.local.entity.Game
import kotlinx.coroutines.flow.Flow

@Dao
interface GameDao {

    @Insert
    suspend fun insert(game: Game)

    @Delete
    suspend fun delete(game: Game)

    @Update
    suspend fun update(game: Game)

    @Query("SELECT * FROM games ORDER BY id DESC")
    fun getAll(): Flow<List<Game>>

    @Query("DELETE FROM games")
    suspend fun clearAll()
}