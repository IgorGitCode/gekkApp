package android.kotlin.magic8ball.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Games(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val played: Boolean,
    val playing: Boolean,
    val date: String,
    val annotation: String
)