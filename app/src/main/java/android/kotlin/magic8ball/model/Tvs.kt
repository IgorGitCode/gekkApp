package android.kotlin.magic8ball.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Tvs(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val watched: Boolean,
    val watching: Boolean,
    val season: Number,
    val episode: Number,
    val date: String,
    val annotations: String
)