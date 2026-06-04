package com.example.myfirstdiary.utils

import androidx.compose.ui.graphics.Color
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.myfirstdiary.R
import com.example.myfirstdiary.ui.theme.Poppins

@Composable
fun NoteHeadingField(
    modifier: Modifier = Modifier,
    heading: String,
    onHeadingChange: (String) -> Unit,
    cursorColor: Color
) {
    TextField(
        value = heading,
        onValueChange = onHeadingChange,
        placeholder = {
            Text(
                text = stringResource(R.string.heading),
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold,
                fontFamily = Poppins,
                color = Color.Gray.copy(alpha = 0.5f)
            )
        },
        modifier = modifier,
        textStyle = LocalTextStyle.current.copy(
            fontSize = 22.sp,
            fontWeight = FontWeight.ExtraBold,
            fontFamily = Poppins
        ),
        singleLine = true,
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            cursorColor = cursorColor
        )
    )
}