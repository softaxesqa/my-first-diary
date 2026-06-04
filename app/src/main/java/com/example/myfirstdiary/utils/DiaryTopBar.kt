package com.example.myfirstdiary.utils

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.myfirstdiary.R
import com.example.myfirstdiary.ui.theme.Poppins

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DiaryTopBar(
    onSearchClick : () -> Unit,
)
 {
    TopAppBar(
        title = {
                Text(
                    stringResource(R.string.my_diary),
                    fontFamily = Poppins,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 22.sp
                )
        },
        actions = {
                IconButton(onClick = {
                    onSearchClick()
                }) {
                    Icon(Icons.Default.Search, contentDescription = "Search")
                }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
    )
}
