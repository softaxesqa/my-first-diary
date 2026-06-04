package com.example.myfirstdiary.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.WindowHeightSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.res.painterResource
import com.example.myfirstdiary.R
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.myfirstdiary.ui.navigation.Screen
import com.example.myfirstdiary.ui.theme.Poppins
import com.example.myfirstdiary.utils.MultiDevicePreview

@Composable
fun WelcomeScreen(windowSize: WindowHeightSizeClass,
                  paddingValues: PaddingValues,
                  navController: NavController) {
    val isSmall = windowSize == WindowHeightSizeClass.Compact
    val iconSize = if (isSmall) 80.dp else 120.dp
    val titleFontSize = if (isSmall) 20.sp else 26.sp
    val descFontSize = if (isSmall) 14.sp else 16.sp

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(paddingValues)
            .padding(horizontal = 24.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                painter = painterResource(id = R.drawable.dairyicon),
                contentDescription = null,
                tint = Color.Unspecified,
                modifier = Modifier.size(iconSize)
            )
            Spacer(modifier = Modifier.height(20.dp))

            val annotatedText = buildAnnotatedString {
                withStyle(SpanStyle(color = Color(0xFF333333),
                    fontWeight = FontWeight.Bold, fontSize = titleFontSize, fontFamily = Poppins)) {
                    append(stringResource(R.string.Welcome_to))
                }
                append(" ")
                withStyle(SpanStyle(color = Color(0xFFFF8800),
                    fontWeight = FontWeight.Bold, fontSize = titleFontSize, fontFamily = Poppins)) {
                    append(stringResource(R.string.app_name))
                }
            }
            Text(text = annotatedText, textAlign = TextAlign.Center)
            Text(
                text = stringResource(R.string.write_notes_save_ideas_and_keep_memories_safe_all_in_one_place),
                color = Color(0xFF666666),
                fontSize = descFontSize,
                fontFamily = Poppins,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 12.dp)
            )
        }

        Button(
            onClick = {
//                navController.navigate(Screen.Diary.route){
//                popUpTo(Screen.WelcomeScreen.route){
//                    inclusive = true
//            } }
                throw RuntimeException("Test Crash") // Force a crash
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(28.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF8800))
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.let_s_write),
                    fontFamily = Poppins,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center
                )
                Icon(
                    imageVector = Icons.Default.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.scale(
                        scaleX = if (LocalLayoutDirection.current == LayoutDirection.Rtl) -1f else 1f,
                        scaleY = 1f
                    )
                    )

            }
        }
    }
}

@MultiDevicePreview
@Composable
fun Abc() {
    WelcomeScreen(WindowHeightSizeClass.Compact,PaddingValues(),
        navController = NavController(LocalContext.current))
}

