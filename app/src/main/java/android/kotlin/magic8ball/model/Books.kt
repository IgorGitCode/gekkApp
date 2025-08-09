package android.kotlin.magic8ball.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Books(
    @PrimaryKey(autogenerate = true) val id: Int = 0,
    val name: String,
    val read: Boolean,
    val reading: Boolean,
    val percentage: String,
    val date: String,
    val annotations: String
)