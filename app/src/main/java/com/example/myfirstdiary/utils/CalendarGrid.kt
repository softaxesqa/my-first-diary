package com.example.myfirstdiary.utils

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CalendarGrid(
    selectedDate: Int,
    dates: List<Int?>,
    onDateSelected: (Int) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        DayNamesRow()

        LazyVerticalGrid(
            columns = GridCells.Fixed(7),
            userScrollEnabled = false,
            modifier = Modifier.heightIn(max = 300.dp)
        ) {
            items(
                count = dates.size,
                key = { index ->
                    val d = dates[index]
                    if (d != null) "date_$d" else "empty_$index"
                },
                contentType = { index ->
                    if (dates[index] != null) "date" else "spacer"
                }
            ) { index ->
                val date = dates[index]
                if (date != null) {
                    val isSelected = remember(selectedDate) { date == selectedDate }

                    DateCircleItem(
                        date = date,
                        isSelected = isSelected,
                        hasNote = false,
                        onClick = { onDateSelected(date) }
                    )
                } else {
                    Spacer(modifier = Modifier.size(40.dp))
                }
            }
        }
    }
}