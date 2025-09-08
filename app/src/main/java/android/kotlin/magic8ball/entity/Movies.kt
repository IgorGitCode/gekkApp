package android.kotlin.magic8ball.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "movies")
data class Movie (
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val watched: Boolean,
    val date: String,
    val annotations: String
)