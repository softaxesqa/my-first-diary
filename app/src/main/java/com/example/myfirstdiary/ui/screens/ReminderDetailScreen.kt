package com.example.myfirstdiary.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.myfirstdiary.R
import com.example.myfirstdiary.data.viewmodel.NoteViewModel
import com.example.myfirstdiary.ui.theme.Poppins
import com.example.myfirstdiary.utils.Loader
import com.example.myfirstdiary.utils.NoNotes
import com.example.myfirstdiary.utils.NoteState
import com.example.myfirstdiary.utils.NotesGrid
import com.example.myfirstdiary.utils.categories
import com.example.myfirstdiary.utils.shareNote

@Composable
fun ReminderDetailScreen(noteViewModel: NoteViewModel, onAddNoteClick: (Int) -> Unit) {
    val filterNotesState by noteViewModel.remindersNotes.collectAsStateWithLifecycle(NoteState.Loading)
    val selectedId by noteViewModel.selectedCategoryId.collectAsStateWithLifecycle(0)
     val currentCategory = categories.find { it.id == selectedId } ?: categories[0]
    val context = LocalContext.current
    Scaffold(
        topBar = {
           TopBar(stringResource(currentCategory.name))
        },
        containerColor = Color.White
    ) { padding ->
        when (val filterNotesCurrentState = filterNotesState) {
            is NoteState.Empty -> {
                NoNotes(stringResource(R.string.no_reminder_found))
            }

            is NoteState.Loading -> {
                Loader()
            }

            is NoteState.Success -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),

                    ){
                NotesGrid(
                    notes = filterNotesCurrentState.data,
                    categories = categories,
                    onNoteClick = { id -> onAddNoteClick(id) },
                    onPinClick = { id -> noteViewModel.togglePin(id) },
                    onDeleteClick = { id -> noteViewModel.moveToTrash(id) },
                    onShareClick = {
                        shareNote(context, it.heading, it.body)
                    },
                    isTrashScreen = false,
                    onRestoreClick = {}
                )
            }
        }}
    }
}
