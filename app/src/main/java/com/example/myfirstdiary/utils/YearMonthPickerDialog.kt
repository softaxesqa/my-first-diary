package com.example.myfirstdiary.utils

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.myfirstdiary.R
import com.example.myfirstdiary.ui.theme.Poppins

@OptIn(ExperimentalFoundationApi::class) // Snap behavior ke liye zaroori hai
@Composable
fun YearMonthPickerDialog(
    initialMonth: Int,
    initialYear: Int,
    onDismiss: () -> Unit,
    onConfirm: (Int, Int) -> Unit
) {
    var tempMonth by remember { mutableIntStateOf(initialMonth) }
    var tempYear by remember { mutableIntStateOf(initialYear) }

    // In ko false hi rakhte hain jab tak scroll logic simple hai
    val monthScrollInProgress = false
    val yearScrollInProgress = false

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            shape = RoundedCornerShape(28.dp),
            color = Color.White,
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .padding(16.dp)
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text(
                    text = stringResource(R.string.select_month_and_year),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = Poppins
                )
                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp), // Height thori kam ki taake center alignment clear dikhay
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Month Picker
                    Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                        // Blue line ya highlight jo center dikhaye
                        WheelPicker(
                            items = months,
                            initialIndex = initialMonth - 1,
                            onItemSelected = { tempMonth = it + 1 }
                        )
                    }

                    VerticalDivider(modifier = Modifier
                        .height(100.dp)
                        .padding(horizontal = 8.dp))

                    // Year Picker
                    Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                        WheelPicker(
                            items = years.map { it.toString() },
                            initialIndex = years.indexOf(initialYear).coerceAtLeast(0),
                            onItemSelected = { tempYear = years[it] }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(onClick = onDismiss) {
                        Text("Cancel", color = Color.Gray)
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = { onConfirm(tempMonth, tempYear) },
                        enabled = !monthScrollInProgress && !yearScrollInProgress,
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6C63FF)),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(stringResource(R.string.confirm), color = Color.White)
                    }
                }
            }
        }
    }
}