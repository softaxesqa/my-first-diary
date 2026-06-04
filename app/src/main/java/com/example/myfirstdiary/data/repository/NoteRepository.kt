package com.example.myfirstdiary.data.repository

import com.example.myfirstdiary.data.model.CategoryCount
import com.example.myfirstdiary.data.model.NoteData
import kotlinx.coroutines.flow.Flow

interface NoteRepository {

    suspend fun insertNote(note: NoteData): Long

    val getAllNotes : Flow<List<NoteData>>

    fun getNotesByCategory(categoryId: Int): Flow<List<NoteData>>

    fun getNotesByDate(startOfDay: Long, endOfDay: Long): Flow<List<NoteData>>
    fun searchNotes(searchQuery: String): Flow<List<NoteData>>


    fun getAllReminderCounts() : Flow<List<CategoryCount>>
    val getTrashNotes : Flow<List<NoteData>>

    suspend fun moveToTrashNotes(noteId : Int)


    suspend fun  getNotesById(id: Int) : NoteData?


    suspend fun restoreFromTrash(noteId : Int)

    suspend fun deletePermanently(id: Int)
     fun getReminderNotes(categoryId: Int): Flow<List<NoteData>>

     suspend fun clearReminderAfterFire(noteId: Int)


}