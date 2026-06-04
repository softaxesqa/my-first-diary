package com.example.myfirstdiary.utils

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myfirstdiary.R
import com.example.myfirstdiary.ui.theme.Poppins

@Composable
fun NoteHeader(
    heading: String,
    timeStamp: Long,
    isPinned: Boolean,
    onPinClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFFFE082))
            .padding(horizontal = 8.dp, vertical = 6.dp), // Thori padding adjust ki height ke liye
        verticalAlignment = Alignment.CenterVertically, // Pin icon ko Date aur Heading ke darmiyan rakhega
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        // Date aur Heading ka Column (Left Side)
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.Center
        ) {
            // 1. Creation Date (Ab Upar Aa Gayi)
            Text(
                text = DateUtils.formatMillisToDate(timeStamp), // Uppercase for premium look
                fontFamily = Poppins,
                fontSize = 8.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 0.5.sp,
                color = Color.DarkGray.copy(alpha = 0.6f)
            )

            // 2. Heading (Niche aur Mazeed Badi/Moti)
            Text(
                text = heading,
                fontFamily = Poppins,
                fontWeight = FontWeight.ExtraBold, // Sab se mota font
                fontSize = 20.sp, // Bada size
                color = Color.Black,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        // 3. Pin Icon (Right Side - Vertically Centered in Row)
        IconButton(
            onClick = onPinClick,
            modifier = Modifier.size(32.dp)
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_pin),
                contentDescription = stringResource(R.string.pin_note),
                modifier = Modifier.size(20.dp),
                tint = if (isPinned) Color(0xFF1976D2) else Color.Gray.copy(alpha = 0.5f)
            )
        }
    }
}