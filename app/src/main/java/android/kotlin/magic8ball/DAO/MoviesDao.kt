package android.kotlin.magic8ball.DAO

import android.kotlin.magic8ball.model.Movie
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface MoviesDao {
    @Insert
    suspend fun insert(movie: Movie)

    @Query("SELECT * FROM MOVIES")
    suspend fun getAll(): List<Movie>
}