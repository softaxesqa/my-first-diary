package com.example.myfirstdiary.utils

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.example.myfirstdiary.R


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateNoteScreenTopBar(
    onBackClick: () -> Unit,
    onSaveClick: () -> Unit,
    onReminderIconClick: () -> Unit
) {
    TopAppBar(
        title = { Text("") },
        navigationIcon = {
            IconButton(onClick = onBackClick) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back",
                        modifier = Modifier.scale(
                        scaleX = if (LocalLayoutDirection.current == LayoutDirection.Rtl) -1f else 1f,
                    scaleY = 1f
                ))
            }
        },
        actions = {
            IconButton(onClick = onReminderIconClick) {
                Icon(Icons.Default.Notifications, contentDescription = "Reminder")
            }
            Button(
                onClick = onSaveClick,
                modifier = Modifier.padding(end = 8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF8800)),
                shape = RoundedCornerShape(20.dp)
            ) {
                Text(stringResource(R.string.save))
            }
        }
    )
}