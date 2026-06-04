package com.example.myfirstdiary

import android.annotation.SuppressLint
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.ActivityInfo
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.myfirstdiary.ui.theme.MyFirstDairyTheme
import com.example.myfirstdiary.data.viewmodel.NoteViewModel
import com.example.myfirstdiary.ui.navigation.AppNavigation
import com.example.myfirstdiary.utils.LocaleHelper
import dagger.hilt.android.AndroidEntryPoint

@SuppressLint("SourceLockedOrientationActivity")
@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun attachBaseContext(newBase: Context) {
        val localizedContext = LocaleHelper.applyLanguage(newBase)
        super.attachBaseContext(localizedContext)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
        createNotificationChannel(this)
        setContent {
            MyFirstDairyTheme {
                val viewModel : NoteViewModel = hiltViewModel()
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppNavigation(
                        noteViewModel = viewModel,
                        paddingValues = innerPadding
                    )
                }
            }
        }
    }
    
}


private fun createNotificationChannel(context: Context) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        val name = context.getString(R.string.diary_reminders)
        val descriptionText = context.getString(R.string.notes_ke_reminders_ke_liye_notifications)
        val importance = NotificationManager.IMPORTANCE_HIGH // Taaki pop-up nazar aaye

        val channel = NotificationChannel(context.getString(R.string.diary_reminders_channel), name, importance).apply {
            description = descriptionText
        }
        val notificationManager: NotificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.createNotificationChannel(channel)
    }
}

