package com.example.myfirstdiary.utils

import com.example.myfirstdiary.data.model.NoteData

sealed class NoteState {
    object Loading : NoteState()
    object Empty : NoteState()
    data class Success(val data: List<NoteData>) : NoteState()
}