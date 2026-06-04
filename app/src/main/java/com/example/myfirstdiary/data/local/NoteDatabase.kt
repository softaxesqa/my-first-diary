package com.example.myfirstdiary.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.myfirstdiary.data.model.NoteData
import com.example.myfirstdiary.utils.Converters

@Database(entities = [NoteData::class], version = 3 , exportSchema = false)
@TypeConverters(Converters::class) // Ye line zaroori hai
abstract class NoteDatabase : RoomDatabase() {
    abstract fun noteDao (): NoteDao
}