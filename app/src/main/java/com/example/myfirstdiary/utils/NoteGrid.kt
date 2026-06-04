package com.example.myfirstdiary.utils

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myfirstdiary.data.model.Category
import com.example.myfirstdiary.data.model.NoteData
@Composable
fun NotesGrid(
    notes: List<NoteData>,
    categories: List<Category>,
    onNoteClick: (Int) -> Unit,
    onPinClick: (Int) -> Unit,
    onDeleteClick: (Int) -> Unit,
    onShareClick: (NoteData) -> Unit,
    isTrashScreen: Boolean = false,
    onRestoreClick: (Int) -> Unit = {}

) {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 160.dp),
        modifier = Modifier.fillMaxSize().padding(8.dp)
    ) {
        items( notes, key = { it.id ?: 0 }) { note ->
            val category = categories.find { it.id == note.categoryId } ?: categories[0]
            val id = note.id ?: 0

            NoteCard(
                noteData = note,
                category = category,
                onEditClick = { onNoteClick(id) },
                onPinClick = { onPinClick(id) },
                onDeleteClick = { onDeleteClick(id) },
                onShareClick = { onShareClick(note) },
                isTrashScreen = isTrashScreen,
                onRestoreClick = { onRestoreClick(id)}
            )
        }
    }
}