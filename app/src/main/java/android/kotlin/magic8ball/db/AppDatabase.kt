package android.kotlin.magic8ball.db

import android.kotlin.magic8ball.DAO.MoviesDao
import android.kotlin.magic8ball.model.Movie
import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [Movie::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun moviesDao(): MoviesDao
}