package com.example.myfirstdiary.utils

import androidx.room.TypeConverter

class Converters {
    @TypeConverter
    fun fromRepeatMode(value: RepeatMode): String {
        return value.name
    }

    @TypeConverter
    fun toRepeatMode(value: String): RepeatMode {
        return try {
            // .uppercase() isliye taake agar DB mein "Once" ya "once" ho toh crash na ho
            RepeatMode.valueOf(value.uppercase())
        } catch (e: Exception) {
            // Agar DB mein koi aisi value mil jaye jo Enum mein nahi hai (e.g. purana data)
            // toh crash karne ki bajaye default mode set kar do.
            RepeatMode.ONCE
        }
    }
}