package com.example.myfirstdiary.data.model

import androidx.annotation.Keep
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.myfirstdiary.utils.RepeatMode

@Keep
@Entity(tableName = "notes_table")
data class NoteData(
    @PrimaryKey(autoGenerate = true)
    val id: Int? = 0,
    val heading: String,
    val body: String = "",
    val categoryId: Int,
    val timeStamp: Long = System.currentTimeMillis(),
    val reminderTime: Long? = null,
    val isDeleted: Boolean = false,
     val reminderRepeat: RepeatMode = RepeatMode.ONCE,
    val isPinned: Boolean = false
)