package com.example.myfirstdiary.ui.components.dialogs

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDefaults
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.TimePickerDefaults
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.myfirstdiary.R
import com.example.myfirstdiary.ui.theme.Poppins
import com.example.myfirstdiary.utils.RepeatMode
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.TimeZone

@Composable
fun ReminderMainDialog(
    dateText: Any,      // Jo date select hogi (e.g., "Thu, April 24")
    timeText: Any,      // Jo time select hoga (e.g., "10:20 PM")
    repeatText: RepeatMode,    // Jo repeat select hoga (e.g., "None")
    onDismiss: () -> Unit, // Cancel dabane par kya ho
    onDateClick: () -> Unit,   // Date row dabane par kya ho
    onTimeClick: () -> Unit,   // Time row dabane par kya ho
    onRepeatClick: () -> Unit, // Repeat row dabane par kya ho
    onSetClick: () -> Unit     // Blue "Set" button dabane par kya ho
) {
    Dialog(onDismissRequest = onDismiss,
            properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 10.dp)
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {

                ReminderHeader(title = stringResource(R.string.set_reminder))

                Column(
                    modifier = Modifier.padding( 20.dp),
                    verticalArrangement = Arrangement.spacedBy(20.dp)
                ) {
                    // 2. Date Selection Row
                    ReminderOptionRow(
                        icon = Icons.Default.DateRange,
                        label = dateText,
                        onClick = onDateClick
                    )

                    // 3. Time Selection Row
                    ReminderOptionRow(
                        icon = Icons.Default.Notifications,
                        label = timeText,
                        onClick = onTimeClick
                    )

                    // 4. Repeat Selection Row
                    ReminderOptionRow(
                        icon = Icons.Default.Refresh,
                        label = stringResource(repeatText.labelRes),
                        onClick = onRepeatClick
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    // 5. Bottom Buttons (Cancel & Set)
                    ReminderActionButtons(
                        onCancel = onDismiss,
                        onSetClick = onSetClick
                    )
                }
            }
        }
    }
}


@Composable
fun ReminderHeader(title: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                // Purple ki jagah Orange color code (FF9800 ya jo aapki app ka hai)
                color = Color(0xFFFF9800),
                shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
            )
            .padding(vertical = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = title,
            color = Color.White,
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}


//@Preview
//@Composable
//fun chack() {
//    ReminderMainDialog(
//        dateText = "Thu, April 24",
//        timeText = "10:20 PM",
//        repeatText = "None",
//        onDismiss = { /* close */ },
//        onDateClick = { /* open calendar */ },
//        onTimeClick = { /* open clock */ },
//        onRepeatClick = { /* open repeat */ },
//        onSetClick = { /* save reminder */ }
//    )
//
////    MyBuiltInDatePicker({},{})
//}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FinalSleekClockPicker(
    initialTimeMillis: Long? = null, // Saved time pass karein
    onDismiss: () -> Unit,
    onTimeSelected: (Int, Int) -> Unit
) {
    val calender = remember(initialTimeMillis) {
        Calendar.getInstance().apply {
            timeInMillis = initialTimeMillis ?: System.currentTimeMillis()
        }

    }
    val state = rememberTimePickerState(
        initialHour = calender.get(Calendar.HOUR_OF_DAY),
        initialMinute = calender.get(Calendar.MINUTE),
        is24Hour = false
    )
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .width(IntrinsicSize.Min)
                .padding(16.dp),
            shape = RoundedCornerShape(28.dp),
            color = Color.White,
            shadowElevation = 8.dp
        ) {
            Column(
                modifier = Modifier.padding(24.dp), // Card ke andar ki spacing
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = stringResource(R.string.select_time),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    fontSize = 14.sp,
                    fontFamily = Poppins,
                    color = Color.Gray,
                    fontWeight = FontWeight.Normal
                )


                Box(contentAlignment = Alignment.Center, modifier = Modifier.scale(0.85f)) {
                    TimePicker(
                        state = state,
                        colors = TimePickerDefaults.colors(
                            // Dial colors
                            clockDialColor = Color(0xFFF5F5F5),
                            selectorColor = Color(0xFFFF9800),
                            clockDialSelectedContentColor = Color.White,

                            // Input Boxes colors
                            timeSelectorSelectedContainerColor = Color(0xFFFF9800),
                            timeSelectorSelectedContentColor = Color.White,
                            timeSelectorUnselectedContainerColor = Color(0xFFF5F5F5),

                            // AM/PM colors
                            periodSelectorSelectedContainerColor = Color(0xFFFF9800),
                            periodSelectorSelectedContentColor = Color.White
                        )
                    )
                }

                // Extra gap khatam karne ke liye negative spacer ya fixed size Column
                Spacer(modifier = Modifier.height(IntrinsicSize.Min))

                // 3. Bottom Buttons (Compact Alignment)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(onClick = onDismiss) {
                        Text(stringResource(R.string.cancel), color = Color.Gray, fontSize = 14.sp)
                    }
                    TextButton(
                        onClick = {
                            onTimeSelected(state.hour, state.minute)
                            onDismiss()
                        },
                        modifier = Modifier.padding(start = 8.dp, end = 8.dp) // Buttons ke beech gap
                    ) {
                        Text(
                            text = stringResource(R.string.ok),
                            color = Color(0xFFFF9800), // Orange Color
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true, name = "Screenshot Tight Design")
@Composable
fun PreviewScreenshotTightDesign() {
    MaterialTheme {
        Box(modifier = Modifier
            .background(Color.Gray)
            .padding(20.dp)) {
            // Hum yahan seedha dialog call kar sakty hain preview ke liye
//            FinalSleekClockPicker(onDismiss = {}, onTimeSelected = {_, _ -> })
//            RepeatSelectionDialog("Once",{},{})
        }
    }
}


@Composable
fun RepeatSelectionDialog(
    selectedOption: RepeatMode,
    onDismiss: () -> Unit,
    onOptionSelected: (RepeatMode) -> Unit
) {
    val options = RepeatMode.entries
    var selectedOption by remember { mutableStateOf(selectedOption) }

    AlertDialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
        containerColor = Color.White,
        shape = RoundedCornerShape(28.dp),
        confirmButton = {
            TextButton(onClick = {
                onOptionSelected(selectedOption)
                onDismiss()
            }) {
                Text(stringResource(R.string.ok), color = Color(0xFFFF9800), fontWeight = FontWeight.Bold, fontFamily = Poppins)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(R.string.cancel), color = Color.Gray, fontFamily = Poppins)
            }
        },
        title = {
            Text(
                text = stringResource(R.string.repeat),
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = Poppins,
                color = Color(0xFF1D1B20)
            )
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp) // Dabbo ke darmiyan gap
            ) {
                options.forEach { option ->
                    val isSelected = selectedOption == option

                    // Har option aik dabba hai
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .clickable { selectedOption = option },
                        shape = RoundedCornerShape(12.dp),
                        // Agar select ho toh halka orange border, warna gray
                        border = BorderStroke(
                            width = 1.dp,
                            color = if (isSelected) Color(0xFFFF9800) else Color(0xFFE0E0E0)
                        ),
                        color = Color.White
                    ) {
                        Row(
                            modifier = Modifier
                                .padding(horizontal = 16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = stringResource(option.labelRes),
                                fontSize = 16.sp,
                                fontFamily = Poppins,
                                color = if (isSelected) Color(0xFFFF9800) else Color.Black
                            )

                            RadioButton(
                                selected = isSelected,
                                onClick = { selectedOption = option },
                                colors = RadioButtonDefaults.colors(
                                    selectedColor = Color(0xFFFF9800), // Orange Radio
                                    unselectedColor = Color.Gray
                                )
                            )
                        }
                    }
                }
            }
        }
    )
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyBuiltInDatePicker(
    initialDateMillis: Long? = null,
    onDismiss: () -> Unit,
    onDateSelected: (String,Long) -> Unit // Date ka text wapis bhejne ke liye
) {
    val calendar = Calendar.getInstance()

    // 2. Agar koi purani date bhejni hai (Edit mode), to wo set karein
    val timeToUse = initialDateMillis ?: System.currentTimeMillis()
    calendar.timeInMillis = timeToUse

    // 3. UTC ka masla hal karne ke liye: Local time ko UTC ke midnight par le jayen
    // Is se Picker ko majboor karenge ke wo local date hi dikhaye
    val utcTimeMillis = calendar.let {
        it.set(Calendar.HOUR_OF_DAY, 0)
        it.set(Calendar.MINUTE, 0)
        it.set(Calendar.SECOND, 0)
        it.set(Calendar.MILLISECOND, 0)
        // Pakistan ka offset (ya jo bhi local hai) khud adjust ho jayega
        it.timeInMillis + TimeZone.getDefault().getOffset(it.timeInMillis)
    }
    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = utcTimeMillis,
        initialDisplayedMonthMillis = utcTimeMillis
    )

    DatePickerDialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
        confirmButton = {
            TextButton(
                onClick = {
                    val selectedDate = datePickerState.selectedDateMillis
                    if (selectedDate != null ) {
                        val formatter = SimpleDateFormat("EEE, MMMM dd", Locale.getDefault())
                        val dateString = formatter.format(Date(selectedDate))
                        onDateSelected(dateString,selectedDate)
                    }
                    onDismiss()
                }
            ) {
                Text(stringResource(R.string.ok), color = Color(0xFF494240), fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            // Ye "Cancel" button ka lambda hai
            TextButton(onClick = onDismiss) {
                Text(stringResource(R.string.cancel), color = Color(0xFF494240), fontWeight = FontWeight.Bold)
            }
        }
    ) {
        // Asli Calendar yahan render ho raha hai
        DatePicker(
            state = datePickerState,
            showModeToggle = true,
            colors = DatePickerDefaults.colors(
                selectedDayContainerColor = Color(0xFFFF9800),
                subheadContentColor = Color(0xFF1D1B20),
                navigationContentColor = Color(0xFF1D1B20),
                selectedDayContentColor = Color.White,
                todayDateBorderColor = Color.Transparent
            )
        )

    }
}

