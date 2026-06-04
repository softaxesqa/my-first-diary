package com.example.myfirstdiary.utils

import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myfirstdiary.R
import com.example.myfirstdiary.ui.theme.Poppins

@Composable
fun NoteBodyField(
    body: String,
    onBodyChange: (String) -> Unit
) {
    TextField(
        value = body,
        onValueChange = onBodyChange,
        placeholder = {
            Text(
                text = stringResource(R.string.note_here),
                fontFamily = Poppins,
                fontSize = 16.sp,
                color = Color.Gray.copy(alpha = 0.6f)
            )
        },
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp)
            .fillMaxHeight(),
        textStyle = LocalTextStyle.current.copy(
            fontFamily = Poppins,
            fontSize = 16.sp
        ),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        )
    )
}