package com.example.myfirstdiary.data.repository

import com.example.myfirstdiary.data.local.NoteDao
import com.example.myfirstdiary.data.model.CategoryCount
import com.example.myfirstdiary.data.model.NoteData
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject



class NoteRepositoryImpl @Inject constructor(
    private val noteDao: NoteDao
) : NoteRepository {

    // 1. Suspend function for inserting
    override suspend fun insertNote(note: NoteData):Long {
      return  noteDao.insertNote(note)
    }

    // 2. Override as 'val' (No brackets here)
    override val getAllNotes: Flow<List<NoteData>> = noteDao.getAllNotes().flowOn(Dispatchers.IO)

    // 3. Functions with parameters
    override fun getNotesByCategory(categoryId: Int): Flow<List<NoteData>> =
        noteDao.getNotesByCategory( categoryId).flowOn(Dispatchers.IO)

    override fun getNotesByDate(startOfDay: Long, endOfDay: Long): Flow<List<NoteData>> =
        noteDao.getNotesByDate(startOfDay, endOfDay)

    override fun searchNotes(searchQuery: String): Flow<List<NoteData>> =
        noteDao.searchNotes(searchQuery)

    // 4. Trash notes as 'val'
    override val getTrashNotes: Flow<List<NoteData>> = noteDao.getTrashNotes()

    // 5. Suspend functions for IDs and Actions
    override suspend fun moveToTrashNotes(noteId: Int) {
        noteDao.moveToTrash(noteId) // Make sure DAO method name matches
    }

    override suspend fun getNotesById(id: Int): NoteData? =
        noteDao.getNoteById(id)

    override suspend fun restoreFromTrash(noteId: Int) {
        noteDao.restoreFromTrash(noteId)
    }

    override suspend fun deletePermanently(id: Int) {
        noteDao.deletePermanently(id)
    }

    override fun getAllReminderCounts(): Flow<List<CategoryCount>> {
        return noteDao.getAllReminderCounts()
    }

    override fun getReminderNotes(categoryId: Int): Flow<List<NoteData>> {
        return noteDao.getReminderNotes(categoryId)
    }

    override suspend fun clearReminderAfterFire(noteId: Int) {
        noteDao.clearReminderAfterFire(noteId)
    }
}
