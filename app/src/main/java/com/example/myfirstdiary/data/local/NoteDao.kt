package com.example.myfirstdiary.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.myfirstdiary.data.model.CategoryCount
import com.example.myfirstdiary.data.model.NoteData
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNote(noteData: NoteData): Long

    @Query("SELECT * FROM notes_table WHERE isDeleted = 0 order By isPinned DESC,timeStamp DESC")
    fun getAllNotes() : Flow<List<NoteData>>

    @Query("SELECT * FROM notes_table WHERE isDeleted = 1 ORDER BY isPinned DESC, timeStamp DESC")
    fun getTrashNotes(): Flow<List<NoteData>>
     @Query("Update notes_table SET isDeleted = 1 WHERE id = :noteId")
     suspend fun  moveToTrash(noteId : Int)

    @Query("UPDATE notes_table SET isDeleted = 0 WHERE id = :noteId")
    suspend fun restoreFromTrash(noteId: Int)

    @Query("SELECT * FROM notes_table WHERE id = :noteId")
    suspend fun getNoteById(noteId: Int): NoteData?

    @Query("""
    SELECT categoryId, COUNT(*) as count 
    FROM notes_table 
    WHERE isDeleted = 0 AND reminderTime IS NOT NULL 
    GROUP BY categoryId
""")
    fun getAllReminderCounts(): Flow<List<CategoryCount>>
    @Query("DELETE FROM notes_table WHERE id = :id")
    suspend fun deletePermanently(id: Int)

    @Query("SELECT * FROM notes_table WHERE isDeleted = 0 AND (categoryId = :catId) ORDER BY isPinned DESC, timeStamp DESC" )
    fun getNotesByCategory(catId: Int): Flow<List<NoteData>>

    @Query("SELECT * FROM notes_table WHERE isDeleted = 0 AND heading LIKE '%' || :searchQuery || '%'")
    fun searchNotes(searchQuery: String): Flow<List<NoteData>>

    @Query("SELECT * FROM notes_table WHERE isDeleted = 0 AND timeStamp BETWEEN :startOfDay AND :endOfDay AND isDeleted = 0")
    fun getNotesByDate(startOfDay: Long, endOfDay: Long): Flow<List<NoteData>>


@Query("""SELECT * FROM notes_table WHERE isDeleted = 0 AND categoryId = :categoryId AND reminderTime IS NOT NULL ORDER BY isPinned DESC, reminderTime ASC """)
    fun getReminderNotes(categoryId: Int): Flow<List<NoteData>>

    @Query("UPDATE notes_table SET reminderTime = NULL, reminderRepeat = 'Once' WHERE id = :noteId")
    suspend fun clearReminderAfterFire(noteId: Int)
}