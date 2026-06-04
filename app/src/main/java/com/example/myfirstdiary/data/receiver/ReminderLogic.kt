package com.example.myfirstdiary.data.receiver

import android.content.Context
import com.example.myfirstdiary.utils.RepeatMode
import com.example.myfirstdiary.utils.setReminder

fun handleSetReminder(
    context: Context,
    triggerTime: Long,
    noteTitle: String,
    noteDescription: String,
    repeat: RepeatMode,
    noteId: Int
) {
    setReminder(context, triggerTime, noteTitle, noteDescription,repeat,noteId)
}