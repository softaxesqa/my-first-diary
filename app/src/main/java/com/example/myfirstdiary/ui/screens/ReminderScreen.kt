package com.example.myfirstdiary.ui.screens


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.myfirstdiary.R
import com.example.myfirstdiary.data.viewmodel.NoteViewModel
import com.example.myfirstdiary.ui.theme.Poppins
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.ui.res.stringResource
import com.example.myfirstdiary.utils.ReminderScreenCategoryRow

@Composable
fun ReminderScreen(noteViewModel: NoteViewModel, onClick: () -> Unit) {

    // 1. Database se active categories aur unka count observe karein
    val reminderCounts by noteViewModel.visibleCategoryCounts.collectAsStateWithLifecycle()

    // 2. Check karein ke screen khali dikhani hai ya list
    val hasReminders = reminderCounts.isNotEmpty()

    Scaffold(
        topBar = {
            TopBar(stringResource(R.string.reminders))
        },
        containerColor = Color.White
    ) { padding ->

        if (!hasReminders) {
            // Agar koi reminder nahi hai to Empty State dikhao
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Image(
                        painter = painterResource(id = R.drawable.no_notes_img),
                        contentDescription = null,
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = stringResource(R.string.no_reminder_found),
                        fontFamily = Poppins,
                        fontSize = 18.sp,
                        color = Color.Gray,
                        textAlign = TextAlign.Center
                    )
                }
            }
        } else {
            // Agar reminders hain to List dikhao
            LazyColumn(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(items = reminderCounts) { pair ->
                        val category = pair.first
                        val count = pair.second
                    ReminderScreenCategoryRow(
                        category = category,
                        count = count
                    ) {
                        // ViewModel mein data save karein aur agay jayein
                        noteViewModel.onCategorySelected(category.id)
                        onClick()
                    }
                    }
                }
            }
        }

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar(title: String ) {
    TopAppBar(
        title = {
            Text(
                title,
                fontFamily = Poppins,
                fontWeight = FontWeight.SemiBold,
                fontSize = 22.sp
            )
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White))
}




