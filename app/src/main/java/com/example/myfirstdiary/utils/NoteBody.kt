package com.example.myfirstdiary.utils

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Restore
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myfirstdiary.ui.theme.Poppins
import com.example.myfirstdiary.utils.DateUtils.formatReminderDisplay

// Note: Poppins aapka custom font family variable hona chahiye jo aapne pehle banaya hai.

@Composable
fun NoteBody(
    bodyText: String,
    reminderTime: Long?,
    reminderRepeat: RepeatMode, // Ye add karo
    onShareClick: () -> Unit,
    onDeleteClick: () -> Unit,
    isTrashScreen: Boolean = false,
    onRestoreClick: () -> Unit = {}
) {
    val orangeColor = Color(0xFFFF9800)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFFFF9C4))
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(
            text = bodyText,
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f), // Weight use kiya taake space fill ho
            fontFamily = Poppins,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            maxLines = 2, // 2 lines rakhen taake height control mein rahe
            lineHeight = 16.sp,
            overflow = TextOverflow.Ellipsis,
            color = Color.Black
        )

        // Reminder Section
        if (reminderTime != null && (reminderRepeat != RepeatMode.ONCE || reminderTime > System.currentTimeMillis())) {
            Row(
                modifier = Modifier.padding(vertical = 2.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Notifications,
                    contentDescription = null,
                    tint = orangeColor,
                    modifier = Modifier.size(12.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = formatReminderDisplay(reminderTime),
                    fontFamily = Poppins,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = orangeColor // Icon wala orange color yahan apply kiya
                )
            }
        } else {
            // Agar reminder nahi hai toh spacing maintain rakhne ke liye empty space
            Spacer(modifier = Modifier.height(18.dp))
        }

        HorizontalDivider(thickness = 0.5.dp, color = Color.Black.copy(alpha = 0.05f))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (!isTrashScreen) {
                IconButton(onClick = onShareClick, modifier = Modifier.size(30.dp)) {
                    Icon(Icons.Default.Share, null, Modifier.size(16.dp), Color.DarkGray)
                }
            } else {
                IconButton(onClick = onRestoreClick, modifier = Modifier.size(30.dp)) {
                    Icon(Icons.Default.Restore, null, Modifier.size(16.dp), Color.DarkGray)
                }
            }
                IconButton(onClick = onDeleteClick, modifier = Modifier.size(30.dp)) {
                    Icon(Icons.Default.Delete, null, Modifier.size(16.dp), Color.Black)
                }

        }
    }
}