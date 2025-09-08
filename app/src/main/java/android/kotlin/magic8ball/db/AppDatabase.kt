package android.kotlin.magic8ball.db

import android.content.Context
import android.kotlin.magic8ball.DAO.MoviesDao
import android.kotlin.magic8ball.entity.Movie
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Movie::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun moviesDao(): MoviesDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "movies.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}