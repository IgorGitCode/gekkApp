package android.kotlin.magic8ball.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "books")
data class Book(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val read: Boolean,
    val reading: Boolean,
    val percentage: String,
    val date: String,
    val annotations: String
)