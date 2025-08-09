package android.kotlin.magic8ball.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "movies")
data class Movies (
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val watched: Boolean,
    val date: String,
    val annotations: String
)