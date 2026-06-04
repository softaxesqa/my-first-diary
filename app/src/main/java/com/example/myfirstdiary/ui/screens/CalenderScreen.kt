package com.example.myfirstdiary.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.myfirstdiary.R
import com.example.myfirstdiary.data.viewmodel.NoteViewModel
import com.example.myfirstdiary.utils.CalendarGrid
import com.example.myfirstdiary.utils.Loader
import com.example.myfirstdiary.utils.MonthSelector
import com.example.myfirstdiary.utils.NoNotes
import com.example.myfirstdiary.utils.NotesGrid
import com.example.myfirstdiary.utils.YearMonthPickerDialog
import com.example.myfirstdiary.utils.categories
import com.example.myfirstdiary.utils.shareNote

@Composable
fun CalendarScreen(paddingValues: PaddingValues,noteViewModel: NoteViewModel, onAddNoteClick: (Int) -> Unit) {
    var showDatePicker by remember { mutableStateOf(false) }
     val dates by noteViewModel.calendarDates.collectAsStateWithLifecycle()
    val selectedDate by noteViewModel.selectedDate.collectAsStateWithLifecycle()
    val monthTitle by noteViewModel.monthTitle.collectAsStateWithLifecycle()
    val currentYearMonth by noteViewModel.currentYearMonth.collectAsStateWithLifecycle()
    val calenderNotesState by noteViewModel.notesByDate.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        noteViewModel.resetToday()
    }
        Box(Modifier.fillMaxSize())
    {
        Scaffold(
            topBar = { TopBar(stringResource(R.string.calender)) },
            containerColor = Color.White
        ) { padding ->
            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)
            ) {
                MonthSelector(
                    currentMonth =monthTitle,
                    onDropDownClick = { showDatePicker = true },
                    onPrevClick = { noteViewModel.moveToPreviousMonth() },
                    onNextClick = { noteViewModel.moveToNextMonth() }
                )

                Spacer(modifier = Modifier.height(24.dp))
                CalendarGrid(selectedDate = selectedDate.dayOfMonth,dates = dates) { date ->
                   noteViewModel.updateSelectedDate(date)
                }
                if (showDatePicker) {
                    YearMonthPickerDialog(
                        initialMonth = currentYearMonth.monthValue,
                        initialYear = currentYearMonth.year,
                        onDismiss = { showDatePicker = false },
                        onConfirm = { selectedMonth, selectedYear ->
                            noteViewModel.updateYearMonth(selectedYear, selectedMonth)
                            showDatePicker = false
                        }
                    )
                }

                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 12.dp),
                    thickness = 1.dp,
                    color = Color.LightGray.copy(0.3f)
                )

                // Content Area (Illustration or Notes)
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    when( val currentCalenderNotesState = calenderNotesState){
                        is com.example.myfirstdiary.utils.NoteState.Empty -> NoNotes(stringResource(R.string.no_notes_on_this_day))
                        is com.example.myfirstdiary.utils.NoteState.Loading -> {
                            Loader()
                        }
                        is com.example.myfirstdiary.utils.NoteState.Success -> {
                            NotesGrid(
                                notes = currentCalenderNotesState.data,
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
                    }

                }
            }
        }
    }

}




