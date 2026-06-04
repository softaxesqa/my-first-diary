package com.example.myfirstdiary.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.LayoutDirection
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.myfirstdiary.R
import com.example.myfirstdiary.data.viewmodel.NoteViewModel
import com.example.myfirstdiary.utils.Loader
import com.example.myfirstdiary.utils.MySearchBar
import com.example.myfirstdiary.utils.NoNotes
import com.example.myfirstdiary.utils.NotesGrid
import com.example.myfirstdiary.utils.categories

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(noteViewModel: NoteViewModel, onBackClick: () -> Unit) {
    val searchedNotesState by noteViewModel.searchedNotes.collectAsStateWithLifecycle()
    val searchQuery by noteViewModel.searchQuery.collectAsStateWithLifecycle()
    Scaffold(
        containerColor = Color.White,
        topBar = {
            TopAppBar(
                title = {
                    MySearchBar(searchQuery,{
                        noteViewModel.onSearchQueryChanged(it)
                    })
                },
                navigationIcon = {
                    IconButton(onClick = { onBackClick() }) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            modifier = Modifier.scale(
                                scaleX = if (LocalLayoutDirection.current == LayoutDirection.Rtl) -1f else 1f,
                                scaleY = 1f
                            )
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White,
                    scrolledContainerColor = Color.White
                )
            )
        }

    ) { padding ->
       when(val searchedNotesCurrentState = searchedNotesState){
           is com.example.myfirstdiary.utils.NoteState.Empty -> {
               NoNotes(stringResource(R.string.no_notes_found))
           }
           is com.example.myfirstdiary.utils.NoteState.Loading -> {
               Loader()
           }
           is com.example.myfirstdiary.utils.NoteState.Success -> {

               Box(
                   modifier = Modifier
                       .fillMaxSize()
                       .padding(padding),

                   ) {
                   NotesGrid(
                       notes = searchedNotesCurrentState.data,
                       categories = categories,
                       onNoteClick = { },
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
