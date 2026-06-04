package com.example.myfirstdiary.ui.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.windowsizeclass.WindowHeightSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.myfirstdiary.data.viewmodel.NoteViewModel
import com.example.myfirstdiary.ui.screens.LanguageScreen
import com.example.myfirstdiary.ui.screens.SearchScreen

@Composable
fun AppNavigation(noteViewModel: NoteViewModel, paddingValues: PaddingValues) {
    val navController = rememberNavController()
    LaunchedEffect(navController) {
        navController.addOnDestinationChangedListener { controller, destination, bundle ->
            if (destination.route == Screen.Diary.route) {
                noteViewModel.onTabSelected(0)
            }
        }
    }
    NavHost(
        navController = navController,
        startDestination = Screen.WelcomeScreen.route // Ab ye match karega niche wale composable se
    ) {

        composable(Screen.Diary.route) {
            _root_ide_package_.com.example.myfirstdiary.ui.screens.DiaryAppMainScreen(
                noteViewModel = noteViewModel,
                onAddNoteClick = { navController.navigate(Screen.CreateNote.route + "?noteId=$it") },
                navController = navController
            )
        }

        // Create Note (Ye bottom bar mein nahi hai, is liye alag route theek hai)
        composable(route = Screen.CreateNote.route + "?noteId={noteId}",
            arguments = listOf(navArgument("noteId"){
                type = NavType.IntType
                defaultValue = -1
            }
            )

        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("noteId") ?: -1
            _root_ide_package_.com.example.myfirstdiary.ui.screens.CreateNoteScreen(
                navController = navController,
                viewModel = noteViewModel,
                paddingValues = paddingValues,
                noteId = id
            )
        }

        // Reminders
        composable(Screen.Reminders.route) {
            _root_ide_package_.com.example.myfirstdiary.ui.screens.ReminderScreen(noteViewModel) {
                navController.navigate(
                    Screen.ReminderDetail.route
                )
            }
        }

        // Calendar
        composable(Screen.Calendar.route) {
            _root_ide_package_.com.example.myfirstdiary.ui.screens.CalendarScreen(
                paddingValues,
                noteViewModel,
                { navController.navigate(Screen.CreateNote.route + "?noteId=$it") }


            )
        }

        // Settings
        composable(Screen.Settings.route) {
            _root_ide_package_.com.example.myfirstdiary.ui.screens.SettingsScreen(navController)
        }
        composable(Screen.Trash.route) {
            _root_ide_package_.com.example.myfirstdiary.ui.screens.TrashScreen(noteViewModel)
        }


        composable(Screen.WelcomeScreen.route) {
            _root_ide_package_.com.example.myfirstdiary.ui.screens.WelcomeScreen(
                WindowHeightSizeClass.Compact,paddingValues,navController)
        }

        composable(Screen.ReminderDetail.route) {
            _root_ide_package_.com.example.myfirstdiary.ui.screens.ReminderDetailScreen(
                noteViewModel,
                { navController.navigate(Screen.CreateNote.route + "?noteId=$it") }
            )
        }

        composable(Screen.LanguageScreen.route) {
            LanguageScreen(onBackClick = { navController.popBackStack() },noteViewModel)
        }
        composable(Screen.SearchScreen.route) {
            SearchScreen(noteViewModel,onBackClick = { navController.popBackStack() })
        }
    }
}

sealed class Screen(val route:String){
    object Diary : Screen("diary_screen")
    object Reminders : Screen("reminders_screen")
    object Calendar : Screen("calendar_screen")
    object Settings : Screen("settings_screen")
    object Trash : Screen("trash_screen")

    object CreateNote : Screen("create_note_screen")
    object ReminderDetail : Screen("reminder_detail_note_screen")

    object WelcomeScreen : Screen ("Welcome_Screen")

    object LanguageScreen : Screen("Language_Screen")
    object SearchScreen : Screen("Search_Screen")
}