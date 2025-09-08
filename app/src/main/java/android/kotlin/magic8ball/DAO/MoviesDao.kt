package android.kotlin.magic8ball.DAO

import android.kotlin.magic8ball.entity.Movie
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface MoviesDao {
    @Insert
    suspend fun insert(movie: Movie)

    @Query("SELECT * FROM MOVIES")
    fun getAll(): Flow<List<Movie>>

    @Delete
    suspend fun deleteMovie(movie: Movie)

    @Update
    suspend fun update(movie: Movie)
}