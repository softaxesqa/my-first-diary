package com.example.myfirstdiary.ui.screens

import android.Manifest
import android.app.Activity
import android.app.AlarmManager
import android.content.Context
import android.content.ContextWrapper
import android.os.Build
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.app.NotificationManagerCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.myfirstdiary.R
import com.example.myfirstdiary.ui.components.dialogs.NotificationSettingsDialog
import com.example.myfirstdiary.data.viewmodel.NoteViewModel
import com.example.myfirstdiary.utils.CategorySelectionSheet
import com.example.myfirstdiary.utils.CreateNoteScreenTopBar
import com.example.myfirstdiary.utils.DateUtils.getStartOfDay
import com.example.myfirstdiary.utils.ExactAlarmSettingsDialog
import com.example.myfirstdiary.utils.HeadingAndCategoryRow
import com.example.myfirstdiary.utils.NoteBodyField
import com.example.myfirstdiary.utils.ReminderManager
import com.example.myfirstdiary.utils.RepeatMode
import com.example.myfirstdiary.utils.categories
import java.util.Calendar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateNoteScreen(
    paddingValues: PaddingValues,
    navController: NavController,
    viewModel: NoteViewModel,
    noteId: Int
) {
    val context = LocalContext.current
    val activity = context.findActivity()
    // --- 1. State Collections ---
    val heading by viewModel.noteTitle.collectAsStateWithLifecycle()
    val body by viewModel.noteBody.collectAsStateWithLifecycle()
    val selectedCategoryId by viewModel.selectedCategoryId.collectAsStateWithLifecycle(0)

    // --- 2. Local UI States ---
    var showSheet by remember { mutableStateOf(false) }
    var isReminderVisible by remember { mutableStateOf(false) }
    var showDateDialog by remember { mutableStateOf(false) }
    var showTimeDialog by remember { mutableStateOf(false) }
    var showRepeatDialog by remember { mutableStateOf(false) }
    var showSettingsDialog by remember { mutableStateOf(false) }
    var showExactAlarmDialog by remember { mutableStateOf(false) }
    val dateText by viewModel.reminderDate.collectAsStateWithLifecycle("Select Date")
    val timeText by viewModel.reminderTime.collectAsStateWithLifecycle("Select Time")
    val repeatText by viewModel.reminderRepeat.collectAsStateWithLifecycle(RepeatMode.ONCE)


    fun handleExactAlarmCheck(context: Context, onSuccess: () -> Unit) {
        val isSPlus = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

        if (isSPlus && !alarmManager.canScheduleExactAlarms()) {
            showExactAlarmDialog = true
        } else {
            onSuccess()
        }
    }
    val permissionMessage = stringResource(R.string.notification_permission_is_required_for_reminders)
    // --- 3. Initial Load ---
    // --- Permission Launcher Fix ---
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            // FIX: Permission milte hi seedha Exact Alarm check karo, skip mat karo
            handleExactAlarmCheck(context) {
                isReminderVisible = true
            }
        } else {
            Toast.makeText(
                context,
                permissionMessage,
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    // --- Main Permission Check Function ---
    fun checkAndSetPermission() {
        val isTiramisuPlus = Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU
        val isGranted = NotificationManagerCompat.from(context).areNotificationsEnabled()

        if (isGranted) {
            // Notification pehle se hai, Alarm check karo
            handleExactAlarmCheck(context) {
                isReminderVisible = true
            }
        } else {
            if (isTiramisuPlus) {
                if (activity?.shouldShowRequestPermissionRationale(Manifest.permission.POST_NOTIFICATIONS) == true) {
                    showSettingsDialog = true
                } else {
                    permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                }
            } else {
                showSettingsDialog = true
            }
        }
    }

    // --- Exact Alarm Helper Function ---

    LaunchedEffect(key1 = noteId) {
        if (noteId != -1) viewModel.loadNoteForEditing(noteId)
        else viewModel.resetFields()
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            CreateNoteScreenTopBar(
                onBackClick = { navController.popBackStack() },
                onSaveClick = {
                    viewModel.saveNote()
                    viewModel.scheduleAlarm(context)
                    viewModel.onTabSelected(0)
                    navController.popBackStack()
                },
                onReminderIconClick = { checkAndSetPermission() }
            )
        }
    ) { padding ->

        Box(modifier = Modifier.padding(padding)) {
            NoteInputLayout(
                heading = heading,
                body = body,
                selectedCategoryId = selectedCategoryId,
                onTitleChange = viewModel::onTitleChanged,
                onBodyChange = viewModel::onBodyChanged,
                onCategoryClick = { showSheet = true }
            )
        }
        if (showSettingsDialog) {
            NotificationSettingsDialog(
                onDismiss = { showSettingsDialog = false }
            )
        }
        if (showExactAlarmDialog) {
            ExactAlarmSettingsDialog(
                onDismiss = { showExactAlarmDialog = false }
            )
        }

        // --- 6. Bottom Sheets & Dialogs ---

        // Category Selection Sheet
        if (showSheet) {
            CategorySelectionSheet(
                currentSelectedId = selectedCategoryId,
                categoriesList = categories,
                onDismiss = { showSheet = false },
                onCategorySelect = { id ->
                    viewModel.onCategorySelected(id)
                    showSheet = false
                }
            )
        }

        // Reminder Manager
        if (isReminderVisible) {
            ReminderManager(
                dateText = dateText,
                timeText = timeText,
                repeatText = repeatText,
                showDateDialog = showDateDialog,
                showTimeDialog = showTimeDialog,
                showRepeatDialog = showRepeatDialog,
                onDismissRequest = { isReminderVisible = false },
                onDateClick = { showDateDialog = true },
                onTimeClick = { showTimeDialog = true },
                onRepeatClick = { showRepeatDialog = true },
                onSetClick = {
                    isReminderVisible = false
                },
                onDateSelected = { label, millis ->

                        viewModel.updateDate(label, millis){
                            Toast.makeText(context,"Invalid Date", Toast.LENGTH_SHORT).show()

                        }
                        showDateDialog = false

                },
                onTimeSelected = { h, m ->
                    viewModel.updateTime(h, m){
                        Toast.makeText(context,"Invalid Time", Toast.LENGTH_SHORT).show()
                    }
                    showTimeDialog = false
                },
                onRepeatSelected = { repeat ->
                    viewModel.updateRepeat(repeat)
                    showRepeatDialog = false
                },
                onSubDialogDismiss = {
                    showDateDialog = false
                    showTimeDialog = false
                    showRepeatDialog = false
                }
            )
        }
    }

}





fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}


@Composable
fun NoteInputLayout(
    heading: String,
    body: String,
    selectedCategoryId: Int,
    onTitleChange: (String) -> Unit,
    onBodyChange: (String) -> Unit,
    onCategoryClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        val currentCategory = categories.find { it.id == selectedCategoryId } ?: categories[0]
        HeadingAndCategoryRow(
            heading = heading,
            onHeadingChange = onTitleChange,
            selectedCategory = currentCategory,
            onCategoryClick = onCategoryClick
        )

        HorizontalDivider(
            modifier = Modifier.padding(vertical = 4.dp),
            thickness = 0.5.dp,
            color = Color.LightGray.copy(alpha = 0.5f)
        )

        // --- Note Body Field ---
        NoteBodyField(
            body = body,
            onBodyChange = onBodyChange
        )
    }
}











