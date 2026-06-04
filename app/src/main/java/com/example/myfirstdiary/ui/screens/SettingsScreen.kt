package com.example.myfirstdiary.ui.screens


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.myfirstdiary.R
import com.example.myfirstdiary.ui.components.SettingsGroupCard
import com.example.myfirstdiary.utils.appItems
import com.example.myfirstdiary.utils.generalItems


@Composable
fun SettingsScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopBar(stringResource(R.string.settings))
        },
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(Color(0xFFFBFBFB))
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState()) // Scrolling enable
        ) {
            SettingsGroupCard(title = stringResource(R.string.general), items = generalItems, onClick = {
                when (it) {
                    1 -> navController.navigate(_root_ide_package_.com.example.myfirstdiary.ui.navigation.Screen.LanguageScreen.route)
                    2 -> navController.navigate(_root_ide_package_.com.example.myfirstdiary.ui.navigation.Screen.Trash.route)
                }
            })
            SettingsGroupCard(title = stringResource(R.string.others), items = appItems, onClick = {
            })
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}







