package com.example.myfirstdiary.utils

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myfirstdiary.data.model.Category
import com.example.myfirstdiary.data.model.NoteData
@Composable
fun NoteCard(
    noteData: NoteData,
    category: Category,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit,
    onPinClick: () -> Unit,
    onShareClick: () -> Unit,
    isTrashScreen: Boolean = false,
    onRestoreClick: () -> Unit,

) {
    Card(
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(4.dp)
            .height(180.dp) // FIXED HEIGHT: Ab card chhote bare nahi honge
            .clickable { onEditClick() }
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            NoteHeader(
                heading = noteData.heading,
                timeStamp = noteData.timeStamp,
                isPinned = noteData.isPinned,
                onPinClick = onPinClick
            )
            // NoteBody ab baqi bachi hui space (weight 1f) lega
            Box(modifier = Modifier.weight(1f)) {
                NoteBody(
                    bodyText = noteData.body,
                    reminderTime = noteData.reminderTime,
                    reminderRepeat = noteData.reminderRepeat,
                    onShareClick = onShareClick,
                    onDeleteClick = onDeleteClick,
                    onRestoreClick =onRestoreClick,
                   isTrashScreen =  isTrashScreen

                )
            }
        }
    }
}