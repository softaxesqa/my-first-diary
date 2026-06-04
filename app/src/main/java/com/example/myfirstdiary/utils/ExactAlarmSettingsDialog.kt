package com.example.myfirstdiary.utils

import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.DialogProperties
import com.example.myfirstdiary.R
import com.example.myfirstdiary.ui.theme.Poppins

@Composable
fun ExactAlarmSettingsDialog(
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    val appOrange = Color(0xFFFF9800)

    AlertDialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
        modifier = Modifier.padding(16.dp),
        title = {
            Text(
                text = "Enable Precise Alarms",
                fontFamily = Poppins, // Agar font file imported hai toh uncomment karein
                fontWeight = FontWeight.SemiBold,
                color = appOrange,
                maxLines = 1,
                softWrap = false, // Text ko wrap hone se rokta hai
                style = MaterialTheme.typography.titleMedium.copy(
                    fontSize = 18.sp // Size thora control mein rakhein taake fit aa jaye
                )
            )
        },
        text = {
            Text(
                text = "Allow 'Alarms & Reminders' for on-time notifications.",
                fontFamily = Poppins
            )
        },
        confirmButton = {
            TextButton(
                onClick = {
                    onDismiss() // Dialog band karo
                    // Settings kholne ka logic
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                    val intent = Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM).apply {
                        data = Uri.fromParts("package", context.packageName, null)

                    }
                    context.startActivity(intent)
                }
                }
            ) {
                Text(
                    text = stringResource(R.string.settings),
                    color = appOrange,
                    fontWeight = FontWeight.SemiBold
                )
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(
                    text = stringResource(R.string.cancel),
                    color = Color.Gray
                )
            }
        }
    )
}