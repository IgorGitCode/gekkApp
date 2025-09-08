package android.kotlin.magic8ball.DAO

import android.kotlin.magic8ball.entity.Movie
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface GamesDao {
    @Insert
    suspend fun insert(game: Game)

    @Query("SELECT * FROM Games")
    fun getAll(): Flow<List<Game>>

    @Delete
    suspend fun deleteGame(game: Game)

    @Update
    suspend fun updateGame(game: Game)
}