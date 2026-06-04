package com.example.myfirstdiary.utils

import androidx.compose.runtime.Composable
import com.example.myfirstdiary.ui.components.dialogs.FinalSleekClockPicker
import com.example.myfirstdiary.ui.components.dialogs.MyBuiltInDatePicker
import com.example.myfirstdiary.ui.components.dialogs.ReminderMainDialog
import com.example.myfirstdiary.ui.components.dialogs.RepeatSelectionDialog

@Composable
fun ReminderManager(
    // 1. Strings & States (Parent se aayengi)
    dateText: Any,
    timeText: Any,
    repeatText: RepeatMode,

    // 2. Control Flags (Parent batayega dialog kholna hai ya nahi)
    showDateDialog: Boolean,
    showTimeDialog: Boolean,
    showRepeatDialog: Boolean,

    // 3. Callbacks (Sari harkatein parent handle karega)
    onDismissRequest: () -> Unit,
    onDateClick: () -> Unit,
    onTimeClick: () -> Unit,
    onRepeatClick: () -> Unit,
    onSetClick: () -> Unit, // Final save logic parent mein hogi

    // Sub-dialog callbacks
    onDateSelected: (String, Long) -> Unit,
    onTimeSelected: (Int, Int) -> Unit,
    onRepeatSelected: (RepeatMode) -> Unit,
    onSubDialogDismiss: () -> Unit
) {
    // 1. Main Dialog (Sirf UI dikha raha hai)
    ReminderMainDialog(
        dateText = dateText,
        timeText = timeText,
        repeatText = repeatText,
        onDismiss = onDismissRequest,
        onDateClick = onDateClick,
        onTimeClick = onTimeClick,
        onRepeatClick = onRepeatClick,
        onSetClick = onSetClick
    )

    // 2. Sub-Dialogs (Inka control bhi parent ke callbacks par hai)
    if (showDateDialog) {
        MyBuiltInDatePicker(
            onDismiss = onSubDialogDismiss,
            onDateSelected = onDateSelected
        )
    }

    if (showTimeDialog) {
        FinalSleekClockPicker(
            onDismiss = onSubDialogDismiss,
            onTimeSelected = onTimeSelected
        )
    }

    if (showRepeatDialog) {
        RepeatSelectionDialog(
            selectedOption = repeatText,
            onDismiss = onSubDialogDismiss,
            onOptionSelected = onRepeatSelected
        )
    }
}