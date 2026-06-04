package com.example.myfirstdiary.utils

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import com.example.myfirstdiary.R
import com.example.myfirstdiary.data.model.Category
import com.example.myfirstdiary.data.model.LanguageItem
import com.example.myfirstdiary.data.model.NavItem
import com.example.myfirstdiary.data.model.SettingsItem
import com.example.myfirstdiary.ui.navigation.Screen
import androidx.compose.ui.res.stringResource

val categories = listOf(
    Category(1, R.string.personal, Color(0xFFFFF9E6), Color(0xFFCCA617)),
    Category(2, R.string.work, Color(0xFFF3E5F5), Color(0xFFCE93D8)),
    Category(3, R.string.study, Color(0xFFFCE4EC), Color(0xFFF06292)),
    Category(4, R.string.urgent, Color(0xFFFFEBEE), Color(0xFFEF9A9A)),
    Category(5, R.string.to_do, Color(0xFFE1F5FE), Color(0xFF81D4FA)),
    Category(6, R.string.ideas, Color(0xFFFFF3E0), Color(0xFFFFCCBC)),
    Category(7, R.string.miscellaneous, Color(0xFFE8F5E9), Color(0xFFA5D6A7)),
    Category(8, R.string.office, Color(0xFFE3F2FD), Color(0xFFBBDEFB))
)






val languages = listOf(
    LanguageItem("English", R.drawable.english_flag, "en"),
    LanguageItem("Arabic", R.drawable.arabic_flag, "ar"),
    LanguageItem("German", R.drawable.german_flag, "de"),
    LanguageItem("Russian", R.drawable.russian_flag, "ru"),
    LanguageItem("Italian", R.drawable.italian_flag, "it"),
    LanguageItem("Hindi", R.drawable.hindi_flag, "hi"),
    LanguageItem("Spanish", R.drawable.spanish_flag, "es"),
    LanguageItem("Japanese", R.drawable.japan_flag, "ja"),
    LanguageItem("Turkish", R.drawable.turkish_flag, "tr"),
    LanguageItem("Malaysian", R.drawable.malaysian_flag, "ms"),
    LanguageItem("Urdu", R.drawable.urdu_flag, "ur")
)
val generalItems = listOf(
    SettingsItem(1,
        R.string.language,
       R.string.change_app_language, R.drawable.languageicon),
    SettingsItem(2, R.string.trash,
        R.string.deleted_notes, R.drawable.trash_icon)
)

val items = listOf(
    NavItem(R.string.diary, Icons.Default.Home, Screen.Diary.route),
    NavItem(R.string.reminders, Icons.Default.Notifications, Screen.Reminders.route),
    NavItem(R.string.calendar, Icons.Default.Menu, Screen.Calendar.route),
    NavItem(R.string.settings, Icons.Default.Settings, Screen.Settings.route)
)
val months = listOf("Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec")
val years = (1998..2099).toList()




val appItems = listOf(
    SettingsItem(1, R.string.share_app,null,  icon = R.drawable.shareappicon),
    SettingsItem(2, R.string.feedback,null, icon = R.drawable.feedbackicon),
    SettingsItem(3,
       R.string.privacy_policy, null, icon = R.drawable.privacypolicyicon)
)

fun shareNote(context: Context, title: String, body: String) {
    val shareIntent = Intent().apply {
        action = Intent.ACTION_SEND
        putExtra(Intent.EXTRA_TEXT, "$title\n\n$body")
        type = "text/plain"
    }

    val chooser = Intent.createChooser(shareIntent, "Share Note via")
    context.startActivity(chooser)
}



@Composable
fun DoubleBackExit() {
    val context = LocalContext.current
    // rememberSaveable use karein taake configuration change par bhi time save rahe
    var backPressedTime by rememberSaveable { mutableLongStateOf(0L) }
    val exitMessage = stringResource(R.string.press_back_again_to_exit)

    BackHandler(enabled = true) {
        val currentTime = System.currentTimeMillis()

        // Check karein ke kya 2 seconds ke andar dobara click hua?
        if (currentTime - backPressedTime < 2000) {
            // Activity ko finish karein
            (context as? Activity)?.finish()
        } else {
            // Pehli baar click par toast dikhayein aur time save karein
            backPressedTime = currentTime
            Toast.makeText(context, exitMessage, Toast.LENGTH_SHORT).show()
        }
    }
}