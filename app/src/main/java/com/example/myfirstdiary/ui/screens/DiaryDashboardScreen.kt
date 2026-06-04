package com.example.myfirstdiary.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavGraph.Companion.findStartDestination
import com.example.myfirstdiary.R
import com.example.myfirstdiary.data.viewmodel.NoteViewModel
import com.example.myfirstdiary.ui.navigation.Screen
import com.example.myfirstdiary.utils.AddNoteFAB
import com.example.myfirstdiary.utils.CategoryTabs
import com.example.myfirstdiary.utils.DeleteNoteDialog
import com.example.myfirstdiary.utils.DiaryBottomNav
import com.example.myfirstdiary.utils.DiaryTopBar
import com.example.myfirstdiary.utils.DoubleBackExit
import com.example.myfirstdiary.utils.Loader
import com.example.myfirstdiary.utils.NoNotes
import com.example.myfirstdiary.utils.NoteState
import com.example.myfirstdiary.utils.NotesGrid
import com.example.myfirstdiary.utils.categories
import com.example.myfirstdiary.utils.shareNote


@Composable
fun DiaryAppMainScreen(noteViewModel: NoteViewModel, onAddNoteClick: (Int) -> Unit, navController: NavController,) {
    val state by noteViewModel.filteredNotes.collectAsStateWithLifecycle(NoteState.Loading)
    val activeTab by noteViewModel.currentTabId.collectAsStateWithLifecycle(initialValue = 0)
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
     val context  = LocalContext.current
    var showDeleteDialog by remember { mutableStateOf(false) }
    var noteIdToDelete by remember { mutableStateOf<Int?>(null) }
    Scaffold(

        topBar = { DiaryTopBar {
            navController.navigate(Screen.SearchScreen.route)
        }
        },
        bottomBar = {
            DiaryBottomNav(currentRoute,{
            navController.navigate(it){
                popUpTo(navController.graph.findStartDestination().id){
                    saveState = true
                }
                launchSingleTop = true
                restoreState = true
            }
        }) },
        floatingActionButton = { AddNoteFAB {
            onAddNoteClick(-1)
            noteViewModel.onCategorySelected(1)
        } }
    ) { innerPadding ->
        DoubleBackExit()
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(Color.White)
        ) {
            CategoryTabs(
                categories = categories,
                selectedCategory = activeTab,
                onCategorySelected = {
                    noteViewModel.onTabSelected(it)
                }
            )
            when(val currentState = state){
                is NoteState.Empty -> NoNotes(stringResource(R.string.no_notes_found))
                is NoteState.Loading -> {
                    Loader()
                }
                is NoteState.Success -> {
                    NotesGrid(
                        notes = currentState.data,
                        categories = categories,
                        onNoteClick = { id -> onAddNoteClick(id) },
                        onPinClick = { id -> noteViewModel.togglePin(id) },
                        onDeleteClick = { id ->
                            showDeleteDialog = true
                            noteIdToDelete = id

                        },
                        onShareClick = {
                            shareNote(context, it.heading, it.body)
                        },
                        isTrashScreen = false,
                        onRestoreClick = {}
                    )
                }
            }


            }


        if (showDeleteDialog && noteIdToDelete != null) {
            DeleteNoteDialog(
                onDismiss = {
                    showDeleteDialog = false
                },
                onMoveToTrash = {
                    noteViewModel.moveToTrash(noteIdToDelete!!)
                    showDeleteDialog = false
                },
                onDeletePermanently = {
                    noteViewModel.deletePermanently(noteIdToDelete!!)
                    showDeleteDialog = false
                }
            )
        }
    }
}






