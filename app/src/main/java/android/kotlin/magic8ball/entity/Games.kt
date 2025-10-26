package android.kotlin.magic8ball.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "games")
data class Game(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val played: Boolean,
    val playing: Boolean,
    val date: String,
    val annotations: String
    //val dlc
)