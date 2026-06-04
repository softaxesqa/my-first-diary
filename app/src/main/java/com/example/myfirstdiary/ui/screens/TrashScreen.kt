package com.example.myfirstdiary.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.myfirstdiary.R
import com.example.myfirstdiary.data.viewmodel.NoteViewModel
import com.example.myfirstdiary.utils.Loader
import com.example.myfirstdiary.utils.NoNotes
import com.example.myfirstdiary.utils.NotesGrid
import com.example.myfirstdiary.utils.categories

//@Preview(showSystemUi = true, showBackground = true)
@Composable
fun TrashScreen(noteViewModel: NoteViewModel) {
    val trashNoteState by noteViewModel.allTrashNotes.collectAsStateWithLifecycle()
    Scaffold(
        containerColor = Color.White,
        topBar = {
            TopBar(stringResource(R.string.trash))
        }

    ) { padding ->
        when(val trashNoteState = trashNoteState){
            is com.example.myfirstdiary.utils.NoteState.Empty -> {
                NoNotes(stringResource(R.string.no_deleted_notes_found))
            }
            is com.example.myfirstdiary.utils.NoteState.Loading -> {
                Loader()
            }
           is com.example.myfirstdiary.utils.NoteState.Success -> {
               Box(
                   modifier = Modifier
                       .fillMaxSize()
                       .padding(padding),

                   ){
                   NotesGrid(
                       notes = trashNoteState.data,
                       categories = categories,
                       onNoteClick = {  },
                       onPinClick = { id -> noteViewModel.togglePin(id) },
                       onDeleteClick = { id -> noteViewModel.deletePermanently(id) },
                       onShareClick = {
                       },
                       isTrashScreen = true,
                       onRestoreClick = { id -> noteViewModel.restoreFromTrash(id) }
                   )
               }
           }
        }
            }

    }


















